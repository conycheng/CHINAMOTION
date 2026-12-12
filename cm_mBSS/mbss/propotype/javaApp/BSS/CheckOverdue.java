/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//////////////////////////////////////////////////////////////////////////////////////
/// Class FUMs must exist
/// 1. RelationView request(String sql);

//////////////////////////////////////////////////////////////////////////////////////
/// You can modify
/// 1. reportOverdue(String billing_id,int overdue) ==> for add e-mail or other report

import symantec.itools.db.pro.*;
import symjava.sql.*;
import java.util.Date;

import FUMs;
import BillingSubsystem;

public class CheckOverdue implements BssOpSafe
{
    /// Object Datas & Methods
    protected boolean bRequestCancel = false;
    protected boolean bLockTable = false;
    boolean bSuccess = true;

    protected BillingSubsystem site;
    protected String opr_name;
    protected int count = 0,processed = 0;
    protected String overdue1,overdue2,overdue3,od_notifier,grace;

    protected String getWarnDate(int daybefore)
    {
        return FUMs.dayOffset((new java.util.Date()),-daybefore);
    }

    protected void getOverdueSettings()
    {
        RelationView rv = null;
        String sql;
        int d1 = 0,d2 = 0,d3 = 0,g1=0;

        try{
            sql = "SELECT grace_period,overdue_warn_1st,overdue_warn_2nd,overdue_warn_3rd,overdue_email FROM informix.tblsettings ";
            System.out.println(sql);
            rv = FUMs.request(sql);
            if(rv != null && rv.first()){
                if(!rv.isNull("overdue_warn_1st")){
                    d1 = rv.getInt("overdue_warn_1st");
                }
                if(!rv.isNull("overdue_warn_2nd")){
                    d2 = rv.getInt("overdue_warn_2nd");
                }
                if(!rv.isNull("overdue_warn_3rd")){
                    d3 = rv.getInt("overdue_warn_3rd");
                }
                if (!rv.isNull("overdue_email")) {
                    od_notifier = rv.getString("overdue_email").trim();
                }
                if(!rv.isNull("grace_period")){ 
                    g1=rv.getInt("grace_period");
                }
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
            site.addReport(this,"failed to get setting of overdue warn day ("+e.getMessage()+")");
        }

        ///long now = (new java.util.Date()).getTime();
        ///overdue1 = FUMs.dateToString(new Date(now-((long)d1)*MILLIS_OF_DAY));
        ///overdue2 = FUMs.dateToString(new Date(now-((long)d2)*MILLIS_OF_DAY));
        ///overdue3 = FUMs.dateToString(new Date(now-((long)d3)*MILLIS_OF_DAY));
        java.util.Date now = new java.util.Date();
        overdue1 = FUMs.dayOffset(now,-d1);
        overdue2 = FUMs.dayOffset(now,-d2);
        overdue3 = FUMs.dayOffset(now,-d3);
        grace=FUMs.dayOffset(now,-g1);
    }

    // May be modified
    protected void reportOverdue(String billing_id,int overdue,String due)
    {
        String warn;

        switch(overdue){
            case 1:
                warn = "*"; break;
            case 2:
                warn = "**"; break;
            case 3:
                warn = "***"; break;
            case 4:
                warn = "****"; break;
            default:
                warn = "";
        }

        site.addReport(this,billing_id + " overdue warning " + warn + ":" + due);
        //sendMail(billing_id,overdue);
    }

    protected void sendMail(String billing_id,int overdue){
        if (od_notifier != null) 
            (new BasicMail(od_notifier,billing_id, opr_name,overdue)).writeMail();
        else    
            site.addReport(this,"cannot find notifier for overdue accounts.");        
    }
        
    protected boolean procItem(String billing_id)
    {
        ///billing_id must be valid
        boolean bSuc = true;
        RelationView rv = null;
        String sql0,sql;
        int overdue;

        sql0 = "SELECT * FROM informix.tblinvoicetrack ";
        sql0 += "WHERE billing_id = '" + billing_id + "' ";
        sql0 += "AND (settled IS NULL OR settled <> 't') ";

        for(overdue = 1 ; overdue <= 4 ; overdue++){
            switch(overdue){
                case 1:
                    sql = sql0 + "AND due_date < '" + overdue1 + "' AND due_date >= '" + overdue2 + "' ";
                    break;
                case 2:
                    sql = sql0 + "AND due_date < '" + overdue2 + "' AND due_date >= '" + overdue3 + "' ";
                    break;
                case 3:
                    sql = sql0 + "AND due_date < '" + overdue3 + "'  AND due_date >= '"+ grace +"' ";
                    break;
                case 4:
                    sql = sql0+ "AND due_date < '"+ grace +"' ";
                    break;
                default:
                    sql = sql0;
            }

            try{
                System.out.println(sql);
                rv = FUMs.request(sql);
            }
            catch(SQLException e){
                site.addReport(this,"record failed to process ("+e.getMessage()+")");
                bSuc = false;
                continue; // overdue l oop
            }

            if(rv != null){
                try{
                    if(rv.first()){
                        reportOverdue(billing_id,overdue,FUMs.getString(rv,"due_date"));
                    }
                    else{
                        continue; // overdue loop
                    }
                }
                catch(SQLException e){
                    site.addReport(this,"record failed to process ("+e.getMessage()+")");
                    bSuc = false;
                    continue; // overdue loop
                }
                site.dispProgress(++processed,count);

                while(true){
                    try{
                        if(rv.next()){
                            reportOverdue(billing_id,overdue,FUMs.getString(rv,"due_date"));
                        }
                        else break;
                    }
                    catch(SQLException e){
                        site.addReport(this,"record failed to process ("+e.getMessage()+")");
                        bSuc = false;
                    }
                    site.dispProgress(++processed,count);
                }
                try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
            }
            else{
                site.addReport(this,"unknown internal error");
                bSuc = false;
            }
        }

        return bSuc;
    }

    protected void procBillings()
    {
        RelationView rv = null;
        String sql;

        //fill overdue1,overdue2,overdue3 for use in procItem()
        //assuming overdue1 >= overdue2 >= overdue3
        getOverdueSettings();

        // calculate the total record numbers
        try{
            sql = "SELECT COUNT(invoice_id) op_count ";
            sql += "FROM informix.tblinvoicetrack ";
            sql += "WHERE settled IS NULL OR settled <> 't' ";
            sql += "AND due_date < '" + overdue1 + "' ";
            System.out.println(sql);
            rv = FUMs.request(sql);
            if(rv != null && rv.first()){
                count = rv.getInt("op_count");
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
            site.addReport(this,"fail to get invoice track ("+e.getMessage()+")");
            return;
        }

        if(count == 0){
            site.addReport(this,"no invoice record processed");
            return;
        }

        try{
            sql = "SELECT DISTINCT billing_id ";
            sql += "FROM informix.tblinvoicetrack ";
            sql += "WHERE settled IS NULL OR settled <> 't' ";
            sql += "AND due_date < '" + overdue1 + "' ";
            System.out.println(sql);
            rv = FUMs.request(sql);
        }
        catch(SQLException e){
            site.addReport(this,"failed to get resultset ("+e.getMessage()+")");
            return;
        }

        processed = 0;
        int i = 0;
        if(rv != null){
            try{
                if(rv.first()){
                    procItem(rv.getString("billing_id"));
                }
            }
            catch(SQLException e){
                site.addReport(this,"billing account failed to process ("+e.getMessage()+")");
                bSuccess = false;
            }

            for(i = 1 ; !bRequestCancel ; i++){
                try{
                    if(rv.next()){
                        procItem(rv.getString("billing_id"));
                    }
                    else break;
                }
                catch(SQLException e){
                    site.addReport(this,"billing account failed to process ("+e.getMessage()+")");
                    bSuccess = false;
                }
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
            site.addReport(this,"processed " + i + " billing account "+(bSuccess?"successfully":"with errors"));
        }
        else{
            site.addReport(this,"unknown internal error");
        }
    }

    public synchronized void run()
    {
        site.addReport(this,"started by "+opr_name);
        procBillings();
        if(bRequestCancel){
            site.addReport(this,"canceled");
        }
        else{
            site.addReport(this,"stopped");
        }
    }

    public CheckOverdue(BillingSubsystem site)
    {
        this.site = site;
        opr_name = Password.opr_name;
    }

    // the following methods implements BssOpSafe
    public void lockTable(boolean bLock)
    {
    }

    public void requestCancel()
    {
        bRequestCancel = true;
    }
}
