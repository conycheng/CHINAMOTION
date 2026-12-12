/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//////////////////////////////////////////////////////////////////////////////////////
/// Class FUMs must exist
/// 1. RelationView request(String sql);

import symantec.itools.db.pro.*;
import symjava.sql.*;
import java.util.Date;

import FUMs;
import BillingSubsystem;

public class OverdueInterest implements BssOpSafe
{
    public static final int PAYMENT = 5001;
    public static final int OVERDUE_INTEREST = 6000;
    /// Object Datas & Methods
    protected boolean bRequestCancel = false;
    protected boolean bLockTable = false;
    boolean bSuccess = true;

    protected BillingSubsystem site;
    protected String opr_name;
    protected int count = 0,processed = 0;
    protected String overdueDate;

    /* Deleted by Deng Lin 1998-12-08 16:00
    protected boolean getOverdueSettings() {
        RelationView rv = null;
        String sql;
        int dateOff;

        try{
            FUMs.GetSysSettings();
            dateOff = FUMs.payment_due;
        }
        catch(SQLException e){
            site.addReport(this,"failed to get setting of overdue warn day ("+e.getMessage()+")");
        }
    }
    */

    // May be modified
    protected void reportOverdue(String billing_id,int overdue,String due)
    {
        /*String warn;
        site.addReport(this,billing_id + " overdue warning " + warn + ":" + due);
        */
    }

    //( Added by Deng Lin 1998-12-09 10:00
    protected void procABilling(String billing_id, String cur_invoice_id)
    {
        RelationView rv=null, rv1=null;
        String sql;
        float outstanding=0, total_pay=0, interest=0;
        String invoice_date, due_date;

        try{
            // whether have been calculated the interest of this cur_invoice_id?
            sql = "Select * From informix.tblFee ";
            sql += "Where billing_id='"+billing_id+"' ";
            sql += "  And reference_no='"+cur_invoice_id+"' ";
            sql += "  And record_type="+String.valueOf(OVERDUE_INTEREST);
            System.out.println(sql);
            rv = FUMs.request(sql);
            if(rv !=null && rv.first()){
                site.dispProgress(++processed,count);
                return;
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}

            sql = "SELECT outstanding, invoice_date, due_date ";
            sql += "FROM informix.tblInvoiceTrack ";
            sql += "WHERE invoice_id in ( ";
            sql += "Select it.last_invoice_id ";
            sql += "FROM informix.tblaccbillinginfo a, informix.tblInvoiceTrack it ";
            sql += "WHERE a.billing_id=it.billing_id ";
            sql += "And a.last_invoice_id=it.invoice_id ";
            sql += "And a.billing_id='"+billing_id+"') ";

            System.out.println(sql);
            rv = FUMs.request(sql);
            if(rv != null && rv.first()){
                outstanding = rv.getFloat("outstanding");
                invoice_date = rv.getString("invoice_date");
                due_date = rv.getString("due_date");

                sql = "Select SUM(record_qty) total_pay From informix.tblFee ";
                sql+= "Where billing_id='"+billing_id+"' ";
                sql+= " And record_type="+String.valueOf(PAYMENT);
                sql+= " And record_date >='"+invoice_date+"' ";
                sql+= " And record_date <'"+due_date+"' ";
                System.out.println(sql);
                rv1 = FUMs.request(sql);
                if(rv1 != null && rv1.first()){
                    total_pay = rv1.getFloat( "total_pay" );
                }
                else total_pay = 0;
                try {if (rv1!=null) rv1.closeMultiView();} catch (SQLException e) {}

                if( (outstanding-total_pay) <= 0 ) {
                    site.dispProgress(++processed,count);
                    return;
                }
                interest = -( (float)( (outstanding - total_pay)*FUMs.INTEREST ) );
		        interest = (float)FUMs.roundoff(interest, 2);
		        
		        //( insert into tblFee
		        sql = "insert into informix.tblFee(billing_id,record_type,record_date,"+
                        "record_qty, processed, reference_no) ";
                sql += "values(\""+billing_id+"\","+String.valueOf(OVERDUE_INTEREST)+",\""+due_date+"\",\"";
                sql += String.valueOf(interest)+"\",\"f\",\""+cur_invoice_id+"\")";

		        Request informix_feeRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		        informix_feeRequest.setSQL(sql);
		        informix_feeRequest.setOptimisticConcurrency("All");
		        informix_feeRequest.setInitialRecordPosition("First");
		        informix_feeRequest.executeRequest();
                //)
            }
            else {
                //site.addReport(this,"fail to get account billing info. ");
                site.dispProgress(++processed,count);
                return;
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
            site.addReport(this,"fail to get account billing info ("+e.getMessage()+")");
            site.dispProgress(++processed,count);
            return;
        }
        
        site.dispProgress(++processed,count);
    }
    //)

    protected void procAllBillings()
    {
        RelationView rv = null;
        String sql;

        //getOverdueSettings();
        //( calculate the total record numbers
        try{
            sql = "SELECT COUNT(*) op_count ";
            sql += "FROM informix.tblaccbillinginfo a, informix.tblcustomers c ";
            sql += "WHERE a.billing_id=c.account_code ";
            sql += "AND c.status_code = 'a' ";
            System.out.println(sql);
            rv = FUMs.request(sql);
            if(rv != null && rv.first()){
                count = rv.getInt("op_count");
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
            site.addReport(this,"fail to get account billing info ("+e.getMessage()+")");
            return;
        }

        if(count == 0){
            site.addReport(this,"no billing_id record processed");
            return;
        }
        //)

        try{
            sql = "SELECT billing_id, cur_invoice_id ";
            sql += "FROM informix.tblaccbillinginfo a, informix.tblcustomers c ";
            sql += "WHERE a.billing_id=c.account_code ";
            sql += "AND c.status_code = 'a' ";
            System.out.println(sql);
            rv = FUMs.request(sql);
        }
        catch(SQLException e){
            site.addReport(this,"failed to get resultset ("+e.getMessage()+")");
            return;
        }

        processed = 0;
        int i = 0;
        String billing_id, cur_invoice_id;

        try{
            if(rv != null){
                if(rv.first()){
                    billing_id = rv.getString("billing_id");
                    cur_invoice_id = rv.getString("cur_invoice_id");
                    procABilling(billing_id, cur_invoice_id);
                }

                for(i = 1 ; !bRequestCancel ; i++){
                    if(rv.next()){
                        billing_id = rv.getString("billing_id");
                        cur_invoice_id = rv.getString("cur_invoice_id");
                        procABilling(billing_id, cur_invoice_id);
                    }
                    else break;
                }
                //site.addReport(this,"processed " + i + " billing account "+(bSuccess?"successfully":"with errors"));
                site.addReport(this,"processed " + i + " billing account successfully");
            }
            else{
                site.addReport(this,"unknown internal error");
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
            site.addReport(this,"billing account failed to process ("+e.getMessage()+")");
            bSuccess = false;
        }
    }


    public OverdueInterest(BillingSubsystem site)
    {
        this.site = site;
        opr_name = Password.opr_name;
    }

    // the following methods implements BssOpSafe(interface)
    public synchronized void run()
    {
        site.addReport(this,"started by "+opr_name);
        procAllBillings();
        if(bRequestCancel){
            site.addReport(this,"canceled");
        }
        else{
            site.addReport(this,"stopped");
        }
    }

    public void lockTable(boolean bLock)
    {
    }

    public void requestCancel()
    {
        bRequestCancel = true;
    }
}
