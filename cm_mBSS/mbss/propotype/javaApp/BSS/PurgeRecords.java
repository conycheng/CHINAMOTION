/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import symantec.itools.db.pro.*;
import symjava.sql.*;
import java.util.Date;

import FUMs;
import BillingSubsystem;

///BillingSubsystem Class must exit
/// 1.  addReport(Object obj,String msg);
/// 2.  dispProgress(int cur,int max);

///FUMs Class must exist
/// 1.  Request request();
/// 2.  RelationView request(String sql);
/// 3.  String getSystemTime();
/// 4.  boolean getBoolean(RelationView rv,String field);
/// 5.  void setBoolean(RelationView rv,String field,boolean state);
/// 6.  void setString(RelationView rv,String field,String str);

public class PurgeRecords implements BssOpSafe
{
    protected boolean bRequestCancel = false;
    protected boolean bLockTable = false;
    protected boolean bSuccess;
    
    protected BillingSubsystem site;
    protected int op;
    protected String opr_name;
    
    public PurgeRecords(BillingSubsystem site,int op)
    {
        this.site = site;
        this.op = op;
        bSuccess = true;
        opr_name = Password.opr_name;
    }
    
    protected String getDeadline()
    {
        int record_keep_days = 0;
        String sql = "SELECT record_keep_days FROM informix.tblsettings";
        try{
            RelationView rv = FUMs.request(sql);
            if(rv != null && rv.first()){
                if(!rv.isNull("record_keep_days")){
                    record_keep_days = rv.getInt("record_keep_days");
                }
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
            site.addReport(this,"failed to get setting of record_keep_days ("+e.getMessage()+")");
        }
        
        return FUMs.dayOffset((new java.util.Date()),-record_keep_days);
    }

    protected void updateRelation(int invoice_id)
    {
        Request rv = null;
        String sql;
        
        try{
            rv = FUMs.request();
            sql = "UPDATE informix.tblaccbillinginfo SET cur_invoice_id = NULL ";
            sql += "WHERE cur_invoice_id = " + invoice_id ;
            rv.setSQL(sql);
            rv.executeRequest();
            sql = "UPDATE informix.tblaccbillinginfo SET last_invoice_id = NULL ";
            sql += "WHERE last_invoice_id = " + invoice_id ;
            rv.setSQL(sql);
            rv.executeRequest();
            sql = "UPDATE informix.tblbillingrecord SET invoice_id = NULL ";
            sql += "WHERE invoice_id = " + invoice_id ;
            rv.setSQL(sql);
            rv.executeRequest();
       }
        catch(SQLException e){
            System.out.println(e);
        }
    }
    
    public synchronized void run()
    {
        site.addReport(this,"started by "+opr_name);
        
    try{ // for lockTable
        ///lockTable(true);
        
        int count = 0;
        String deadline = getDeadline();
        String sql = "";
        RelationView rv = null;
        
        switch(op){
            /* Deleted by Deng Lin 1998-07-24 14:00
            case 0: ///purge tblAccountUsage
                sql = "SELECT COUNT(*) op_count FROM informix.tblaccountusage WHERE end_time < '"+deadline+"'";
                break;
            */
            //( Added by Deng Lin 1998-07-24 14:00
            case 0: ///purge tblFee
                sql = "SELECT COUNT(*) op_count FROM informix.tblFee WHERE record_date < '"+deadline+"'";
                break;
            //)
            
            case 1: ///purge tblBillingRecord
                sql = "SELECT COUNT(*) op_count FROM informix.tblbillingrecord WHERE record_date < '"+deadline+"'";
                break;
            case 2: ///purge tblInvoiceTrack
                sql = "SELECT COUNT(*) op_count FROM informix.tblinvoicetrack WHERE due_date < '"+deadline+"'";
                break;
        }

        try{
            rv = FUMs.request(sql);
            if(rv != null && rv.first()){
                count = rv.getInt("op_count");
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
        }
        
        if(count == 0){
            site.addReport(this,"no record processed");
            site.addReport(this,"stopped");
            return;
        }
        
        switch(op){
            /* Deleted by Deng Lin 1998-07-24 14:00
            case 0: ///purge tblAccountUsage
                sql = "SELECT user_id,session_id FROM informix.tblaccountusage WHERE end_time < '"+deadline+"' ";
                break;
            */
            //( Added by Deng Lin 1998-07-24 14:00
            case 0: ///purge tblFee
                sql = "SELECT fee_id FROM informix.tblFee WHERE record_date < '"+deadline+"' ";
                break;
            //) 
            
            case 1: ///purge tblBillingRecord
                sql = "SELECT record_id FROM informix.tblbillingrecord WHERE record_date < '"+deadline+"' ";
                break;
            case 2: ///purge tblInvoiceTrack
                sql = "SELECT invoice_id,invoice_date FROM informix.tblinvoicetrack WHERE due_date < '"+deadline+"' ";
                sql += "ORDER BY invoice_date DESC ";                
                break;
        }
        
        try{
            rv = FUMs.request(sql);
        }
        catch(SQLException e){
            site.addReport(this,"failed to get resultset ("+e.getMessage()+")");
            site.addReport(this,"stopped");
            return;
        }
        
        int i = 0;
        
        if(rv != null){
            i = 1;
            site.dispProgress(i,count);
            try{
                if(!bRequestCancel && rv.first()){
                    if (op==2) updateRelation(rv.getInt("invoice_id"));
                    rv.deleteRecord();
                }
            }
            catch(SQLException e){
                site.addReport(this,"record failed to delete ("+e.getMessage()+")");
                bSuccess = false;
            }
            
            for(i = 2 ; !bRequestCancel ; i++){
                site.dispProgress(i,count);
                try{
                    if(rv.next()){
                        if (op==2) updateRelation(rv.getInt("invoice_id"));
                        rv.deleteRecord();
                    }
                    else break;
                }
                catch(SQLException e){
                    site.addReport(this,"record failed to delete ("+e.getMessage()+")");
                    bSuccess = false;
                }
            }
            
            try{rv.saveMultiView();}
            catch(SQLException e){
                site.addReport(this,"commit delete records error ("+e.getMessage()+")");
                bSuccess = false;
            }
            try {rv.closeMultiView();} catch (SQLException e) {}
            if(!bRequestCancel){
                site.addReport(this,"processed "+i+" records "+(bSuccess?"successfully":"with errors"));
            }
        }
        else{
            site.addReport(this,"unknown internal error");
        }
    
    } // for lockTable
    finally{
        ///lockTable(false);
    }
        
        if(bRequestCancel){
            site.addReport(this,"canceled");
        }
        else{
            site.addReport(this,"stopped");
        }
    }
    
    // the following methods implements BssOpSafe
    public void lockTable(boolean bLock)
    {
        String tbl;
        switch(op){
            /* Deleted by Deng Lin 1998-07-24 14:00
            case 0:
                tbl = "informix.tblaccountusage";
                break;
            */
            //( Added by Deng Lin 1998-07-24 14:00
            case 0:
                tbl = "informix.tblFee";
                break;
            //)

            case 1:
                tbl = "informix.tblbillingrecord";
                break;
            case 2:
                tbl = "informix.tblinvoicetrack";
                break;
            default:
                return;
        }

        FUMs.lockTable(tbl,bLock);
    }
    
    public void requestCancel()
    {
        bRequestCancel = true;
    }
}
