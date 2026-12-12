/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
///////////////////////////////////////////////////////////////////////
/// Class FUMs must exist
/// 1. RelationView request(String sql);
/// 2. String getSystemTime();
/// 3. void setBoolean(RelationView rv,String field,boolean value);

import symantec.itools.db.pro.*;
import symjava.sql.*;
import java.util.Date;

import FUMs;
import BillingSubsystem;

public class ApplyRecurrentCharges implements BssOpSafe
{
    protected boolean bRequestCancel = false;
    protected boolean bLockTable = false;
    protected boolean bSuccess = true;

    protected BillingSubsystem site;
    protected String opr_name;

    protected String getOperator()
    {
        return "auto";
    }

    protected float DateDiff(String d1, String d2) {
        java.util.Date dd1, dd2;
        dd1 = FUMs.parseDate(d1); dd2 = FUMs.parseDate(d2);
        if (dd1.after(dd2)) {   //dd1 > dd2
            /* Deleted by Deng Lin 1998-05-07 11:00
            return (dd2.getTime() - dd1.getTime())/FUMs.MILLIS_OF_DAY;
            */
            //( Added by Deng Lin 1998-05-07 11:00
            // 相差天数
            return (dd1.getTime() - dd2.getTime()) / FUMs.MILLIS_OF_DAY;
            //)
        }
        else {
            /* Deleted by Deng Lin 1998-05-07 11:00
            return (dd1.getTime() - dd2.getTime())/FUMs.MILLIS_OF_DAY;
            */
            //( Added by Deng Lin 1998-05-07 11:00
            // 相差天数
            return (dd2.getTime() - dd1.getTime()) / FUMs.MILLIS_OF_DAY;
            //)
        }
    }
    
    //Gets a date and number of months to increment, return total number of days within the period
    protected float checkNumDays(String start_date, int numofmon) {
        java.util.Date d, dd;
        int yr, yr1, mon, mon1, day, day1;
        int numday = 0;
        dd = FUMs.parseDate(start_date);
        yr = dd.getYear();
        mon = dd.getMonth();
        day = dd.getDate();
        for (int i = 0; i < numofmon; i++ ) {
            d = new java.util.Date(yr, mon + i, 1);   //Get normalized date
            yr1 = d.getYear();
            mon1 = d.getMonth();
            numday += FUMs.getDaysInMonth(yr1 + 1900, mon1 + 1);
        }
        return numday;
    }
    
    // Gets a date and increments it with num of months, returns string value
    protected String incMonth(String start_date, int numofmon) {
        java.util.Date d;
        int yr, mon, day;
        d = FUMs.parseDate(start_date);
        yr = d.getYear();
        mon = d.getMonth();
        day = d.getDate();
        d = new java.util.Date(yr, mon + numofmon, 1);
        yr = d.getYear();
        mon = d.getMonth();
        int monthdays = FUMs.getDaysInMonth(yr + 1900, mon + 1);
        if (monthdays >= day) d = new java.util.Date(yr, mon, day);
        else d = new java.util.Date(yr, mon, monthdays);
        return FUMs.dateToString(d);
    }
    
    protected void insertBillingRecord(RelationView rvCustService, String inv_date)
    {
        String sql;
        RelationView rv = null;

        try{
            int cal_interval = rvCustService.getInt("cal_interval");
            int record_type = rvCustService.getInt("charge_type");
            String billing_id = rvCustService.getString("billing_id");
            String srvc_id = rvCustService.getString("srvc_id");
            String start_date = rvCustService.getString("start_date");
            String last_charged = rvCustService.getString("last_charged");
            String prorated = rvCustService.getString("unit_prorated");
            int scu_id = rvCustService.getInt("svcunit_id");

            boolean bOneTime = (cal_interval == 0) && (last_charged == null);
            boolean bRecurrent = (cal_interval > 0);

            if (!bOneTime && !bRecurrent) return;
            if (bRecurrent && last_charged != null) {
                String today = FUMs.getSystemDate();
                if (FUMs.parseDate(incMonth(last_charged, cal_interval)).after(FUMs.parseDate(today))) return;   // Not within period
            }
            
            sql = "SELECT record_id,billing_id,customer_id,service_id,record_type,record_unit,record_date,record_opr,credit ";
            sql += "FROM informix.tblbillingrecord WHERE billing_id = '" + billing_id + "' AND record_type = '" + String.valueOf(record_type) + "' ";
//            sql += "AND service_id IS NOT NULL AND service_id = '" + srvc_id + "' ";
            sql += "AND processed = 'f' AND service_id IS NOT NULL AND service_id = '" + srvc_id + "' ";

            System.out.println(sql);
            rv = FUMs.request(sql);

            if(rv != null){
                if (!rv.first()){ ///if not exist,insert one
                    rv.getNewRecord();
                    rv.setString("billing_id",billing_id);
                    ///rv.setString("customer_id",customer);
                    rv.setString("service_id",srvc_id);
                    rv.setInt("record_type",record_type);
                    //rv.setFloat("record_unit",record_unit);
                    if (prorated == "t") {      // Is prorated! calculate unit percentage!
                        float r_unit;
                        java.util.Date dd = FUMs.parseDate(start_date);
                        if (last_charged == null) r_unit = DateDiff(inv_date, start_date)/checkNumDays(start_date, cal_interval);
                        else r_unit = 1;
                        rv.setFloat("record_unit", r_unit);
                    }
                    else {
                        rv.setFloat("record_unit", 1);
                    }
                    rv.setString("record_date",FUMs.getSystemTime());
                    rv.setString("record_opr",getOperator());
                    ///rv.setString("unit","");
                    FUMs.setBoolean(rv,"credit",false); //?
                    int loc=rv.getCurrentRecordNumber();
                    rv.saveMultiView();
                    rv.goTo(loc);
                    String id=rv.getString("record_id");
    		        Request rq = new Request(Password.ecs,Password.customer);
    		        System.out.println(""+id+","+FUMs.getSystemTime());
    		        
                    rq.setSQL("UPDATE tblBillingRecord SET record_date=\""+FUMs.getSystemTime()+"\" WHERE record_id="+id);
        		    rq.setOptimisticConcurrency("All");
                    rq.executeRequest();                
    
                   // rv.saveMultiView();
                    rq = FUMs.request();
//                    sql = "UPDATE informix.tblCustService SET init_chg = 't' ";
                    String today = FUMs.getSystemDate();
                    sql = "UPDATE informix.tblCustSvcUnit set last_charged = '" + today + "' "; 
                    sql += "WHERE svcunit_id = " + scu_id;
                    System.out.println(sql);
                    rq.setSQL(sql);
            		rq.setOptimisticConcurrency("All");
                    rq.executeRequest();
                    ///FUMs.setBoolean(rvCustService,"init_chg",true);
                    //int pos = rvCustService.getCurrentRecordNumber();
                    //rvCustService.saveMultiView();
                    //rvCustService.goTo(pos);
                }
                else{ ///if exist, add new amount into record
                    int record_id = rv.getInt("record_id");
                    float o_unit = rv.getFloat("record_unit");
                    float r_unit;
                    if (prorated == "t") {      // Is prorated! calculate unit percentage!
                        java.util.Date dd = FUMs.parseDate(start_date);
                        if (last_charged == null) r_unit = DateDiff(inv_date, start_date)/checkNumDays(start_date, cal_interval);
                        else r_unit = 1;
                    }
                    else {
                        r_unit = 1;
                    }                    
//                    rv.setFloat("record_unit", o_unit + r_unit);
//                    rv.setString("record_date",FUMs.getSystemTime());
//                    rv.setString("record_opr",getOperator());                    
//                    int loc=rv.getCurrentRecordNumber();
//                    rv.saveMultiView();
//                    rv.goTo(loc);
//                    String id=rv.getString("record_id");
                    try {if (rv != null) rv.closeMultiView();} catch (SQLException e) {}
                    
    		        Request rq = new Request(Password.ecs,Password.customer);
    		        sql = "UPDATE tblBillingRecord SET (record_unit, record_date) = ('";
    		        sql += String.valueOf(r_unit + o_unit) + "', '" + FUMs.getSystemTime() + "') WHERE record_id = " + record_id;
    		        rq.setSQL(sql);
            		rq.setOptimisticConcurrency("All");
                    rq.executeRequest();
    		        
    		        System.out.println(""+record_id+","+FUMs.getSystemTime());
    		        
//                    rq.setSQL("UPDATE tblBillingRecord SET record_date=\""+FUMs.getSystemTime()+"\" WHERE record_id="+record_id);
//        		    rq.setOptimisticConcurrency("All");
//                    rq.executeRequest();                
    
                    rq = FUMs.request();
                    String today = FUMs.getSystemDate();
                    sql = "UPDATE informix.tblCustSvcUnit set last_charged = '" + today + "' "; 
                    sql += "WHERE svcunit_id = " + scu_id;
                    System.out.println(sql);
                    rq.setSQL(sql);
            		rq.setOptimisticConcurrency("All");
                    rq.executeRequest();
                }
            }
            else{
                site.addReport(this,"unknown internal error");
                bSuccess = false;
            }
        }
        catch(SQLException e){
            site.addReport(this,"record failed to process ("+e.getMessage()+")");
            bSuccess = false;
        }
    }

    protected void procRecords()
    {
        int count = 0;
        RelationView rv = null;
        String sql;

        ///Count total number of tblCustService
        try{
            sql = "SELECT COUNT(*) AS count ";
            sql += "FROM informix.tblcustservice as cs, informix.tblcustsvcunit as csu where cs.custsvc_id = csu.custsvc_id";
            ///sql += "FROM informix.tblCustService cs,informix.tblServices s ";
            ///sql += "WHERE cs.srvc_id = s.srvc_id AND s.recurrent IS NOT NULL AND s.recurrent = 't' ";

            System.out.println(sql);
            rv = FUMs.request(sql);

            if(rv != null && rv.first()){
                count = rv.getInt("count");
            }
            try {if (rv != null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
            System.out.println("Apply Recurrent Charges Error: " + e);
        }

        if(count == 0){
            site.addReport(this,"no record processed");
            return;
        }

        ///Create Retrieve to tblCustService
        try{
            sql = "SELECT cs.billing_id,charge_type,cal_interval,cs.srvc_id as srvc_id,s.unit_prorated,csu.svcunit_id,csu.last_charged,csu.start_date,bi.next_statement ";
            sql += "FROM informix.tblcustservice cs,informix.tblservices s, informix.tblcustsvcunit csu, informix.tblaccbillinginfo bi ";
            sql += "WHERE cs.srvc_id = s.srvc_id and cs.custsvc_id = csu.custsvc_id and cs.billing_id = bi.billing_id";

            System.out.println(sql);
            rv = FUMs.request(sql);
        }
        catch(SQLException e){
            System.out.println("Apply Recurrent Charges Error: " + e);
            rv = null;
        }

        if(rv == null){
            site.addReport(this,"no record processed");
            return;
        }

        ///Retrieve first
        int i = 0;

        bSuccess = true;
        site.dispProgress(++i,count);
        String invoice_date;
        try{
            if(!bRequestCancel && rv.first()){
               invoice_date = rv.getString("next_statement");
               insertBillingRecord(rv, invoice_date);
            }
            ///else{
            /// it's imposible because count > 0
            ///}
        }
        catch(SQLException e){
            site.addReport(this,"record failed to process ("+e.getMessage()+")");
            bSuccess = false;
        }

        ///Retrieve follows
        while(!bRequestCancel){
            try{
                if(rv.next()){
                    invoice_date = rv.getString("next_statement");
                    insertBillingRecord(rv, invoice_date);
                }
                else{
                    break;
                }
            }
            catch(SQLException e){
                site.addReport(this,"record failed to process ("+e.getMessage()+")");
                bSuccess = false;
            }
            site.dispProgress(++i,count);
        }
        try {if (rv != null) rv.closeMultiView();} catch (SQLException e) {}

        site.addReport(this,"processed " + i + " records "+(bSuccess?"successfully":"with errors"));
    }
    
    public synchronized void run()
    {
        site.addReport(this,"started by "+opr_name);
        procRecords();
        if(bRequestCancel){
            site.addReport(this,"canceled");
        }
        else{
            site.addReport(this,"stopped");
        }
    }

    public ApplyRecurrentCharges(BillingSubsystem site)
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