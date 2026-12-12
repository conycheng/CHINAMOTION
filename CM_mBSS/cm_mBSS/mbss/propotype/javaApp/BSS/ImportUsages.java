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

public class ImportUsages implements BssOpSafe
{
    //( Added by Deng Lin 1998-12-08 14:00
    public static final int MIN_PAYMENT = 5000;
    public static final int FEE_ADJUST = 5101;
    //)
    
    protected boolean bRequestCancel = false;
    protected boolean bLockTable = false;
    protected boolean bSuccess = true;

    /// Object Datas & Methods
    protected String customer,billing;
    protected BillingSubsystem site;
    protected String opr_name;
    protected String errMsg;

    public ImportUsages(BillingSubsystem site)
    {
        this.site = site;
        opr_name = Password.opr_name;
    }

    protected String getOperator()
    {
        return "auto";
    }


    //( Added by Deng Lin 1998-07-21 9:00
    protected int procItem(RelationView rvUsage) throws SQLException
    {
        int result = -1;
        String invDate="",billingID="";
        int recordType;
        float recordQty;
        String notes;
        RelationView rv=null, rv_temp=null;

        try{
            errMsg = "";

            //recordQty = rvUsage.getInt("record_qty");
            recordQty = rvUsage.getFloat("record_qty");
            billingID = rvUsage.getString("billing_id");
            invDate   = rvUsage.getString("next_statement");
            recordType = rvUsage.getInt("record_type");
            //notes = rvUsage.getString("reference_no");

            String sql = "SELECT *";
            sql += " FROM informix.tblbillingrecord";
            sql += " WHERE billing_id='"+billingID+"' AND record_type="+recordType+
                   " AND processed = 'f'";

            rv = FUMs.request(sql);
            System.out.println("request");
            if(rv != null){
                if(rv.first()){ //update old
                    System.out.println("Update");
                    float record_unit = rv.getFloat("record_unit")+(float)recordQty;
                    int record_id = rv.getInt("record_id");
                    Request tmp_rq = FUMs.request();
                    sql= "UPDATE informix.tblbillingrecord set record_unit='"+String.valueOf(record_unit)+"'";
                    sql+= " WHERE record_id="+record_id;
                    tmp_rq.setSQL(sql);
                    tmp_rq.executeRequest();
                    result = 0;
                }
                else { //insert new
                    System.out.println("New Record");
                    rv.getNewRecord();
                    rv.setString("billing_id",billingID);
                    rv.setInt("record_type",recordType);
                    //rv.setFloat("record_unit",recordQty);
                    rv.setString("record_opr",getOperator());
                    
                    //( Added by Deng Lin 1998-12-08 14:00
                    if( recordType>=MIN_PAYMENT ) {
                        //rv.setFloat("record_unit",recordQty);
                        //rv.setFloat("amount", recordQty);
                        //rv.setFloat("proc_amount", recordQty);
                        FUMs.setBoolean(rv,"credit",true); //payment

                        if( recordType==FEE_ADJUST ){ // Added by Dlin  1999-02-02
                            sql ="Select reference_no from informix.tblFee ";
                            sql+=" WHERE billing_id='"+billingID+"' AND record_type="+FEE_ADJUST; 
                            sql+=" AND processed ='f' AND record_date<'"+invDate+"'";
                            rv_temp = FUMs.request(sql);
                            if( rv_temp !=null && rv_temp.first() ) {
                                notes = rv_temp.getString("reference_no");
                                if( notes!=null) 
                                    rv.setString("notes", notes);
                            }
                        }
                        sql = "UPDATE tblBillingRecord SET (record_unit, record_date, amount, proc_amount)=";
                        //sql+= "("+String.valueOf(recordQty)+",\""+FUMs.getSystemTime()+"\",";
                        //sql+= String.valueOf(recordQty)+","+String.valueOf(recordQty)+") ";
                        sql+= "("+FUMs.toDecimal(recordQty,2)+",\""+FUMs.getSystemTime()+"\",";
                        sql+= FUMs.toDecimal(recordQty,2)+","+FUMs.toDecimal(recordQty,2)+") ";
                    }
                    else {
                        rv.setFloat("record_unit",recordQty);
                        FUMs.setBoolean(rv,"credit",false); //
                        sql = "UPDATE tblBillingRecord SET record_date=\""+FUMs.getSystemTime()+"\" ";
                    }
                    //)
                    
                    int loc=rv.getCurrentRecordNumber();
                    rv.saveMultiView();
                    rv.goTo(loc);
                    String id=rv.getString("record_id");
    		        Request rq = new Request(Password.ecs,Password.customer);
    		        System.out.println(""+id+","+FUMs.getSystemTime());

                    sql+= " WHERE record_id="+id;
                    rq.setSQL(sql);
                    rq.executeRequest();
                    result = 1;
                }
                Request tmp_rq = FUMs.request();
                sql  = "UPDATE informix.tblFee set processed='t'";
                sql += " WHERE billing_id='"+billingID+"' AND record_type='"+recordType+ 
                       "' AND processed ='f' AND record_date<'"+invDate+"'";

                tmp_rq.setSQL(sql);
                tmp_rq.executeRequest();
                try {rv.closeMultiView();} catch (SQLException e) {}
            }
        }
        catch(SQLException e){
            errMsg = e.getMessage();
            System.out.println(e.getMessage());
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException f) {}
            result = -1;
        }
        catch(Exception e){
            errMsg = e.getMessage();
            System.out.println(e.getMessage());
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException f) {}
            result = -1;
        }
        finally{
        }

        return result;
    }
    //)

    //( Added by Deng Lin 1998-07-21 9:00
    protected void procRecords()
    {
        int count = 0;
        String sql2="";
        RelationView rv=null, rv1=null;

        String sql = "SELECT COUNT(distinct billing_id) op_count FROM ";
        sql=sql+"informix.tblFee WHERE (processed IS NULL OR processed <> 't')";

        System.out.println(sql);

        try{
            rv1 = FUMs.request(sql);
            if(rv1 != null && rv1.first()){
                count = rv1.getInt("op_count");
            }
        }
        catch(SQLException e){
            site.addReport(this,e.getMessage());
            return;
        }

        if(count == 0){
            site.addReport(this,"no record processed");
            return;
        }

        //( Added by Dlin 1999-02-02 15:00
        sql  = "SELECT SUM(record_qty) as record_qty,tf.billing_id,"; 
        sql += " tf.record_type, tf.processed, inf.next_statement";
        sql += " FROM informix.tblFee tf,tblaccbillinginfo inf";
        sql += " WHERE (tf.processed IS NULL OR tf.processed <> 't')";
        sql += " AND tf.record_date < inf.next_statement";
        sql += " AND tf.billing_id=inf.billing_id";
        sql += " GROUP BY tf.billing_id, tf.record_type, tf.processed, inf.next_statement"; 
        //)

        /* Deleted by Dlin 1999-02-02 15:00
        sql  = "SELECT tf.record_qty,tf.billing_id,"; 
        sql += " tf.record_type, tf.processed, tf.reference_no, inf.next_statement";
        sql += " FROM informix.tblFee tf,tblaccbillinginfo inf";
        sql += " WHERE (tf.processed IS NULL OR tf.processed <> 't')";
        sql += " AND tf.record_date < inf.next_statement";
        sql += " AND tf.billing_id=inf.billing_id";
        */

        //System.out.println(sql);

        try{
            rv = FUMs.request(sql);
        }
        catch(SQLException e){
            site.addReport(this,"get resultset failed ("+e.getMessage()+")");
            return;
        }

        int i = 0,result;

        if(rv != null){
            i = 1;
            site.dispProgress(i,count);
            try{
                if(!bRequestCancel && rv.first()){
                    result = procItem(rv);
                    if(result == -1){
                        site.addReport(this,"process record failed ("+errMsg+")");
                        bSuccess = false;
                    }
                }
            }
            catch(SQLException e){
                site.addReport(this,"process record failed ("+e.getMessage()+")");
                bSuccess = false;
            }

            for(i = 2 ; !bRequestCancel ; i++){
                site.dispProgress(i,count);
                try{
                    if(rv.next()){
                        result = procItem(rv);
                        if(result == -1){
                            site.addReport(this,"process record failed ("+errMsg+")");
                            bSuccess = false;
                        }
                    }
                    else break;
                }
                catch(SQLException e){
                    site.addReport(this,"process record failed ("+e.getMessage()+")");
                    bSuccess = false;
                }
            }
            try {if (rv != null) rv.closeMultiView();} catch(SQLException e){}
            site.addReport(this,"processed "+(i-1)+" records "+(bSuccess?"successfully":"with errors"));
        }
        else{
            site.addReport(this,"open relationview failed");
        }
    }
    //) 
    
    public synchronized void run()
    {
        //// lock tblAccountUsage when in this method
        try{ // for finally
            site.addReport(this,"started by "+opr_name);
            ///lockTable(true);
            procRecords();
            if(bRequestCancel){
                site.addReport(this,"canceled");
            }
            else{
                site.addReport(this,"stopped");
            }
        } // try
        finally{
            ///lockTable(false);
        }
    }

    // the following methods implements BssOpSafe
    public void lockTable(boolean bLock)
    {
        FUMs.lockTable("informix.tblaccountusage",bLock);
    }

    public void requestCancel()
    {
        bRequestCancel = true;
    }
}

