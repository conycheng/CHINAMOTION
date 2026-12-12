/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
///////////////////////////////////////////////////////////////////////
/// Class FUMs must exist
/// 1. RelationView request(String sql);
/// 2. void setBoolean(RelationView rv,String field,boolean value);
/// 3. void lockTable(String table,boolean bLock);

import symantec.itools.db.pro.*;
import symjava.sql.*;
import java.util.Date;

import FUMs;
import BillingSubsystem;

/**
Name:       Consolidation
Description:
Date:       1997-8-1
Author:
Note:
Modify log: Deng Lin 1998-05-07 11:00
*/
public class Consolidation implements BssOpSafe
{
    /* Deleted by Deng Lin 1998-05-07 11:00
    protected final String MAX_YEAR = "1999";
    */
    //( Added by Deng Lin 1998-05-07 11:00
    // 最大年份(最好为9999年)
    protected final String MAX_YEAR = "2030";
    //)
    protected boolean bRequestCancel = false;
    protected boolean bLockTable = false;
    protected boolean bSuccess = true;
    protected boolean pstatus;

    protected BillingSubsystem site = null;
    protected boolean immediate = false;
    protected boolean gen_inv = false;
    protected String opr_name;
    protected String inv_date;
    protected String proc_acc = null;
    //protected int bill_type,billing_offset,payment_due;

    protected void report(String msg) {
        if (site!=null)
            site.addReport(this, msg);
        else
            new ErrorMessageBox(ECS.ecs, msg).show();
    }

    protected String getNextStatement(String stat)
    {
        java.util.Date d = FUMs.parseServicedate(stat);
        //java.util.Date d = FUMs.parseDate(stat);
        if(FUMs.bill_type == 0){ // anniversary: billing after days of the next month
            //billing_offset += FUMs.getDaysInMonth(1900+d.getYear(),(d.getMonth()+1)%12+1);
            return FUMs.AdvAMonth(d);
        }
        else{ // monthly: billing in the 1st day of next month
            /* Deleted by Deng Lin 1998-09-16 17:00
            java.util.Date dd = new java.util.Date(d.getYear(), d.getMonth() + 1, 1);
            */
            //( Added by Deng Lin 1998-09-16 17:00
            java.util.Date dd;
            if( d.getDate() >= FUMs.start_cnt_date)
              dd = new java.util.Date(d.getYear(), d.getMonth() + 1, FUMs.start_cnt_date);
            else
              dd = new java.util.Date(d.getYear(), d.getMonth(), FUMs.start_cnt_date);
            //)
            
            // java.util.Date auto increase year if needed
            return FUMs.dateToString(dd);
        }
    }

    protected void updateInvoice(int id,double balance)
    {
        Request rq = null;
        String sql;

        try{
            sql = "UPDATE informix.tblinvoicetrack ";
            sql += "SET outstanding = " + FUMs.doubleToString((double)balance,2);
            sql += " WHERE invoice_id = " + id + " ";

            rq = FUMs.request();
            System.out.println(sql);
            rq.setSQL(sql);
        	rq.setOptimisticConcurrency("All");
            rq.executeRequest();
        }
        catch(SQLException e){
            report("Can't update invoice: " + e.getMessage());
            bSuccess = false;
        }
    }

    //date must follow yyyy-mm-dd HH:MM:SS.OOOOO  (if mm < 10 ahead with 0, dd < 10 ahead with 0, ...)
    protected boolean createInvoice(String billing_id,String date,double balance)
    {
        RelationView it_vw = null;
        RelationView abi_vw = null;
        Request tmp_rq = null;
        String sql;
        boolean create_new = false;
        String invoice_date,due_date;
        int cur_invoice_id = -1;
        String cur_statement, next_statement;

        sql = "SELECT * from informix.tblaccbillinginfo WHERE billing_id = '" + billing_id + "'";
        try {
            abi_vw = FUMs.request(sql);
            if (abi_vw!=null && abi_vw.first()) {
                if(abi_vw.isNull("next_statement")){
                    next_statement = "";
                }
                else {
                    java.util.Date d = abi_vw.getDate("next_statement");
                    next_statement = FUMs.pureDateToString(d);
                }
                //(the next line was deleted by cqwu 98-05-26 11:00 
                // if (next_statement == "" || FUMs.parseServicedate(next_statement).before(FUMs.parseServicedate(date))){ // create a new Invoice String if current day > 'next_statement'
                // replaced by next line  
                    if (next_statement == "" || !(FUMs.parseServicedate(next_statement).after(FUMs.parseServicedate(date)))){
                //)
                    if(!abi_vw.isNull("cur_invoice_id")){
                        cur_invoice_id = abi_vw.getInt("cur_invoice_id");
                    }

                    // calculate next_statement & invoice_date & due_date
                    if(next_statement.equals("")){
                        cur_statement = FUMs.getSystemDate();
                        next_statement = getNextStatement(cur_statement);
                    }
                    else{
                        cur_statement = next_statement;
                        next_statement = getNextStatement(next_statement);
                    }
                }
                else if (immediate) {  // Not supposed to create, but is immediate mode...
                    cur_statement = date;
                }

                if (gen_inv) {
                    sql = "SELECT * FROM informix.tblinvoicetrack ";
                    sql += "WHERE billing_id = '" + billing_id + "' AND invoice_date >= '" + next_statement + "'"; // add only to reduce resultset
                    it_vw = FUMs.request(sql);
                    if(it_vw != null){
                        if (it_vw.first()) {    //Heh! a record is found! Just leave it there unless is an immediate create.
                            if (immediate) {
                                int id = it_vw.getInt("invoice_id");
                                tmp_rq = FUMs.request();
                                sql = "UPDATE informix.tblinvoicetrack SET invoice_date = '" + date + "' WHERE invoice_id = " + new Integer(id).toString();
                                tmp_rq.setSQL(sql);
                                tmp_rq.executeRequest();
                                tmp_rq = null;  // Free the object.
                                it_vw.restartMultiView();
                            }
                            else {
                                try {if (abi_vw != null) abi_vw.closeMultiView();} catch (SQLException e) {}
                                try {if (it_vw != null) it_vw.closeMultiView();} catch (SQLException e) {}
                                site.addReport(this,"New invoice already created.");
                                return false;
                            }
                        }

                        if (!it_vw.first()) {   //OK, it isn't there, create one!
                            invoice_date = next_statement;
                            due_date = FUMs.dayOffset_a2(invoice_date,FUMs.payment_due); // payment_due is set by getSettings

                            it_vw.getNewRecord();
                            it_vw.setString("billing_id",billing_id);

                            it_vw.setString("invoice_date",MAX_YEAR + "-01-01 00:00:00.0");
                            it_vw.saveMultiView();  // First save a new record, update below
                            if (it_vw.first()) {
                                // Do 3 things: 1. update newly created invoice
                                int invoice_id;
                                if (!it_vw.isNull("invoice_id")) invoice_id = it_vw.getInt("invoice_id");
                                else invoice_id = 0;
                                try {it_vw.closeMultiView();} catch (SQLException e) {}

                                sql = "UPDATE tblInvoiceTrack SET invoice_date='" + invoice_date + "',";
                                sql += "due_date='" + due_date +"',";
                                if (cur_invoice_id >= 0) {
                                    sql += "last_invoice_id='" + cur_invoice_id + "',";
                                }
                                sql += "pre_balance='" + FUMs.doubleToString((double)balance,2) + "',";
                                sql += "outstanding='" + FUMs.doubleToString((double)balance,2) + "' ";
                                sql += "WHERE invoice_id = '" + invoice_id + "'";
                                tmp_rq = new Request(Password.ecs, Password.customer);
                                tmp_rq.setSQL(sql);
            		            tmp_rq.setOptimisticConcurrency("All");
            		            tmp_rq.executeRequest();

                                // 2. update accbillinginfo
                                sql = "Update tblaccbillinginfo set next_statement=\"" + next_statement + "\"";
                                sql += ", cur_invoice_id = \"" + String.valueOf(invoice_id) + "\"";
                                if(cur_invoice_id >= 0){
                                    sql += ", last_invoice_id = \"" + String.valueOf(cur_invoice_id) + "\"";
                                }
                                sql += " where billing_id = \"" + billing_id + "\"";
                                tmp_rq = new Request(Password.ecs, Password.customer);
                                tmp_rq.setSQL(sql);
    		                    tmp_rq.setOptimisticConcurrency("All");
        		                tmp_rq.executeRequest();

    		                    // 3. if balance is <= 0 then settle last invoice.
                		        if (balance <= 0) {
                		            sql = "Update tblinvoicetrack set settled = 't', settle_date = '" + FUMs.getSystemDate() + "' ";
        	        	            sql += "where invoice_id = '" + cur_invoice_id + "'";
        		                    tmp_rq = new Request(Password.ecs, Password.customer);
                                    tmp_rq.setSQL(sql);
                		            tmp_rq.setOptimisticConcurrency("All");
                    		        tmp_rq.executeRequest();
                    		        tmp_rq = null;
        	        	        }
                                try {if (abi_vw != null) abi_vw.closeMultiView();} catch (SQLException f) {}
                                try {if (it_vw != null) it_vw.closeMultiView();} catch (SQLException f) {}
                                return true;
                            } // If the it record just created is found.
                            else {
                                throw new SQLException("new invoice created and lost for unknown internal error");
                            }
                        } // If no it record is found.
                        else {
                            try {if (abi_vw != null) abi_vw.closeMultiView();} catch (SQLException e) {}
                            try {if (it_vw != null) it_vw.closeMultiView();} catch (SQLException e) {}
                            site.addReport(this,"New invoice already created.");
                            return false;
                        }
                    } // if it_vw not null.
                    else {
                        throw new SQLException("error creating tblInvoiceTrack multiview object.");
                    }
                } // if gen_inv
                else return false;
            }  // if abi_vw found.
            else {
                throw new SQLException("cannot find account billing info record for: " + billing_id);
            }
        } catch(SQLException e){
            try {if (abi_vw != null) abi_vw.closeMultiView();} catch (SQLException f) {}
            try {if (it_vw != null) it_vw.closeMultiView();} catch (SQLException f) {}
            site.addReport(this,"Can't create new invoice: " + e.getMessage());
            bSuccess = false;
            return false;
        }
    }

    protected void checkActiveBilling(String b_code)
    {
        RelationView abi_vw = null;
        String sql;
        int pos;

        try{
            String today = FUMs.getSystemDate();
            sql = "SELECT billing_id,last_invoice_id,cur_invoice_id,next_statement,balance ";
            sql += "FROM informix.tblaccbillinginfo ";
            //(the next line was deleted by cqwu 98-05-26 11:00
            //sql += "WHERE billing_id = '" + b_code + "' AND next_statement < '" + today + "'";
            //replaced by next line
            sql += "WHERE billing_id = '" + b_code + "' AND next_statement <= '" + today + "'";
            //)
            System.out.println(sql);
            abi_vw = FUMs.request(sql);
            if(abi_vw != null && abi_vw.first()) {
                pos = abi_vw.getCurrentRecordNumber();
                float balance = abi_vw.getFloat("balance");
                try {if (abi_vw!=null) abi_vw.closeMultiView();} catch (SQLException e) {};
                createInvoice(b_code, today, balance);
            }
            else {
                report("cannot finding billing information for account " + b_code);
                bSuccess = false;
            }
        }
        catch(SQLException e){
            report("error getting no-activity account for " + b_code + ": " + e.getMessage());
            bSuccess = false;
        }
    }

    void settleInvoice(String b_code, double new_balance, int inv_id) {
        symantec.itools.db.pro.Request bi_req, it_req;
        symantec.itools.db.pro.RelationView it_rvw;

        try {
            boolean cont = true;
		    Date d=new Date();
		    /* Deleted by Deng Lin 1998-11-03 10:00
		    // Y2K Error
    		String sd=d.getYear()+"-"+(d.getMonth()+1)+"-"+d.getDate()+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0";
    		*/
    		//( Added by Deng Lin 1998-11-03 10:00
    		String sd=(d.getYear()+1900)+"-"+(d.getMonth()+1)+"-"+d.getDate()+" "+
                      d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0";
    		//)

            bi_req = new symantec.itools.db.pro.Request(Password.ecs, Password.customer);
            it_req = new symantec.itools.db.pro.Request(Password.ecs, Password.customer);
            do {
                it_req.setSQL("select last_invoice_id, settled from informix.tblInvoiceTrack where invoice_id = "+String.valueOf(inv_id) + " and settled = \"f\"");
                it_req.setInitialRecordPosition("First");
                it_rvw = new symantec.itools.db.pro.RelationView(it_req);
                it_rvw.setName("it_rvw");
                if (it_rvw.first()) {
                    bi_req.setSQL("update informix.tblInvoiceTrack set settled = \"t\", settle_date = \""+sd+"\" where invoice_id="+String.valueOf(inv_id));
        		    bi_req.setOptimisticConcurrency("All");
                    bi_req.executeRequest();
                    inv_id = it_rvw.getInt("last_invoice_id");
                }
                else {
                    cont = false;
                }
                try {if (it_rvw!=null) it_rvw.closeMultiView();} catch (SQLException e) {}
            } while (cont);
        }
        catch (symjava.sql.SQLException e) {
            report("Error while settling invoice: " + e.getMessage());
        }
    }

	void ApplyCredit(String b_code, double f_payment, double f_old_balance, int cur_inv_id) {
        String sql;
        double f_new_balance= -(f_payment-f_old_balance);
        
		try{    // update new balance into billing info
		    symantec.itools.db.pro.Request abi_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    //sql="Update informix.tblAccBillingInfo set balance="+f_new_balance;
            System.out.println( b_code+"(new): "+FUMs.doubleToString((double)f_new_balance, 5) );
		    sql="Update informix.tblAccBillingInfo set balance="+FUMs.doubleToString((double)f_new_balance,2);
		    sql+=" WHERE billing_id = \""+b_code+"\"";
		    abi_rq.setSQL(sql);
		    abi_rq.setOptimisticConcurrency("All");
		    //abi_rq.setInitialRecordPosition("First");
		    abi_rq.executeRequest();
		    
            // settle old invoices.
            /* Deleted by Deng Lin 1998-05-07 11:00
		    if (f_new_balance >= 0) settleInvoice(b_code, f_new_balance, cur_inv_id);
		    */
		    //( Added by Deng Lin 1998-05-07 11:00
		    //Settle条件错误
		    if (f_new_balance <= 0) settleInvoice(b_code, f_new_balance, cur_inv_id);
		    //)
		}
		catch(symjava.sql.SQLException e){
            report("err: cannot find account info record for " + b_code);
        }
	}

    protected double computeBalance(RelationView br_vw) {
        RelationView abi_vw, svc_vw = null;
        String sql;

        boolean credit;
        String billing_id="?";
        String srvc_id;
        int cur_invoice_id = -1;
        //( Added by Deng Lin 1998-05-07 11:00
        int last_invoice_id = -1; 
        Request tmp_rq;
        //)
        int record_type;
        int record_id;
        double record_unit;
        double amount = 0;
	    double pamount = 0;
        double cal_amount;
        String record_date;
        double balance = 0;
        String acc_stat = "a";
        int pos;

        String today = FUMs.getSystemDate();
        pstatus = true;

        try{
            credit = FUMs.getBoolean(br_vw,"credit");
            billing_id = br_vw.getString("billing_id");
            srvc_id = FUMs.getString(br_vw,"service_id");
            record_type = br_vw.getInt("record_type");
            record_id = br_vw.getInt("record_id");
            record_unit = br_vw.getDouble("record_unit");
            record_date = br_vw.getString("record_date");

            //Get AccBillingInfo
            sql = "SELECT abi.billing_id,abi.last_invoice_id,abi.cur_invoice_id,abi.next_statement,abi.balance,ct.status_code ";
            sql += "FROM informix.tblaccbillinginfo as abi, informix.tblcustomers as ct ";
            sql += "WHERE abi.billing_id = '" + billing_id + "' and abi.billing_id = ct.account_code";

            //System.out.println(sql);
            abi_vw = FUMs.request(sql);
            if (abi_vw != null){
                if (abi_vw.first()){ // update old
                    if (!abi_vw.isNull("balance")){ // else use default
                        try {
                            balance = abi_vw.getDouble("balance");
                        } catch(SQLException e) {
                            balance = 0;
                        }
                    }
                    if (!abi_vw.isNull("cur_invoice_id")) {
                        try {
                            cur_invoice_id = abi_vw.getInt("cur_invoice_id");
                            //( Added by Deng Lin 1998-05-07 11:00
                            last_invoice_id = abi_vw.getInt("last_invoice_id");
                            //)
                        } catch (SQLException e) {
                            report("err: cannot find current invoice record for " + billing_id);
                            try {abi_vw.closeMultiView();} catch (SQLException f) {}
                            pstatus = bSuccess = false;
                            return 0;
                        }
                    }
                    acc_stat = "a";
                }
                else{ //Error!
                    report("err: cannot find account info record for " + billing_id);
                    try {abi_vw.closeMultiView();} catch (SQLException e) {}
                    pstatus = bSuccess = false;
                    return 0;
                }
                try {abi_vw.closeMultiView();} catch (SQLException e) {}

                if (credit) {
                    try {
                        //( Added by Deng Lin 1998-05-07 11:00
                        // 取amount初始值
                        amount = br_vw.getDouble("amount");
                        //)
                        
            		    //( Added by Deng Lin 1998-05-7 11:00
		                //修改发票余额
                        updateInvoice( cur_invoice_id, balance-amount );
            		    //)

                        /* Deleted by Deng Lin 1998-05-07 11:00
                        ApplyCredit(billing_id, amount, balance, cur_invoice_id);
                        */
                        //( Added by Deng Lin 1998-05-07 11:00
                        //当前发票不settle
                        ApplyCredit(billing_id, amount, balance, last_invoice_id);
                        balance = balance-amount;
                        //)

                        /* Deleted by Deng Lin 1998-12-14 10:00
                        //Mark record processed.
                        br_vw.setInt("invoice_id", cur_invoice_id);
                        FUMs.setBoolean(br_vw,"processed",true);
                        //set processed_date
                        pos = br_vw.getCurrentRecordNumber();
                        br_vw.saveMultiView();
                        br_vw.goTo(pos);
                        */

                        //( Added by Deng Lin 1998-12-14 10:00
                        tmp_rq = new Request(Password.ecs,Password.customer);
                        sql = "UPDATE informix.tblBillingRecord set invoice_id=";
                        sql += String.valueOf(cur_invoice_id)+", processed=\"t\"";
                        sql += " Where record_id="+String.valueOf(record_id);
                        tmp_rq.setSQL(sql);
                		tmp_rq.setOptimisticConcurrency("All");
                        tmp_rq.executeRequest();
                        //)
                    }
                    catch (SQLException e){
                        report("error processing record for id: " + billing_id + ", msg[" + e + "]");
                        bSuccess = false;
                    }
                }
                else {
                    try {
                        sql = "SELECT cs.srvc_id, price_waived, s.unit_prorated, s.unit_block,s.block_round_up,cal_interval,unit_price,discount_type,discount_rate ";
                        sql += "FROM informix.tblcustservice cs,informix.tblservices s ";
                        sql += "WHERE cs.billing_id = '" + billing_id + "' AND cs.charge_type = " + record_type + " AND cs.srvc_id = s.srvc_id ";
                        if(srvc_id != null && !srvc_id.equals("")){
                            sql += "AND cs.srvc_id = '" + srvc_id + "' ";
                        }

                        System.out.println(sql);
                        svc_vw = FUMs.request(sql);

                        boolean price_waived = false;
                        boolean unit_prorated = true;
                        boolean blk_rnd_up = false;
                        double unit_block = 1;
                        double unit_price;
                        int discount_type = 0;
                        double discount_rate = 0;
                        double subbalance = 0;
                        if(svc_vw != null && svc_vw.first()){
                            do {
                                price_waived = FUMs.getBoolean(svc_vw,"price_waived");

                                if (!svc_vw.isNull("unit_prorated")) { // else use default
                                    unit_prorated = FUMs.getBoolean(svc_vw, "unit_prorated");
                                }
                                if (!svc_vw.isNull("unit_block")) { // else use default
                                    unit_block = svc_vw.getDouble("unit_block");
                                }
                                if (!svc_vw.isNull("block_round_up")) {
                                    blk_rnd_up = FUMs.getBoolean(svc_vw, "block_round_up");
                                }
                                if (!svc_vw.isNull("discount_type")) { // else use default
                                    discount_type = svc_vw.getInt("discount_type");
                                }
                                if (!svc_vw.isNull("discount_rate")) { // else use default
                                    discount_rate = svc_vw.getDouble("discount_rate");
                                }
                                if ((srvc_id==null) || (srvc_id=="")) srvc_id = svc_vw.getString("srvc_id");
                                if (!svc_vw.isNull("unit_price")) { // else use default
                                    unit_price = svc_vw.getDouble("unit_price");
                                }
                                else {
                                    report("unit_price not defined for service " + srvc_id);
                                    pstatus = bSuccess = false;
                                    return 0;
                                }
                                int cal_interval = svc_vw.getInt("cal_interval");
                                //if (!gen_inv && cal_interval < 0) { // Don't consolidate recurrent service until the invoice date!
                                if (!gen_inv && cal_interval > 0) { // Don't consolidate recurrent service until the invoice date!
                                    try {svc_vw.closeMultiView();} catch (SQLException e) {}
                                    return balance;
                                }
                                //calculate amount
                                double tt = java.lang.Math.IEEEremainder((double)record_unit, (double)unit_block);
                                if (!unit_prorated && tt != 0) { ///if(record_unit % unit_block != 0)
                                    /* Deleted by Deng Lin 1998-05-07 11:00
                                    if (blk_rnd_up)
                                        cal_amount = unit_block*(1+(float)java.lang.Math.floor(record_unit/unit_block));
                                    else
                                        cal_amount = unit_block*((float)java.lang.Math.floor(record_unit/unit_block));
                                    */
                                    //( Added by Deng Lin 1998-05-07 11:00
                                    if (blk_rnd_up)
                                        cal_amount = (1+(float)java.lang.Math.floor(record_unit/unit_block));
                                    else
                                        cal_amount = ((float)java.lang.Math.floor(record_unit/unit_block));
                                    //)
                                }
                                else {
                                    /* Deleted by Deng Lin 1998-05-07 11:00
                                    cal_amount = record_unit;
                                    */
                                    //( Added by Deng Lin 1998-05-07 11:00
                                    cal_amount = record_unit/unit_block;
                                    //)
                                }

                                cal_amount *= unit_price; // use amount as currency
                                amount += cal_amount;

                                if(!price_waived){
                                    if(discount_type == 0){ // Fixed discount
                                        if (cal_amount > discount_rate){
                                            /* Deleted by Deng Lin 1998-05-07 11:00
                                            pamount = cal_amount - discount_rate;
                                            */
                                            //( Added by Deng Lin 1998-05-07 11:00
                                            // 原程序没有累加
                                            //deleted by cqwu 98-05-21 10:00 immediate no discount
                                            /*
                                            pamount += cal_amount - discount_rate;
                                            balance += cal_amount-discount_rate;
                                            */
                                            //replace by 
                                            if(immediate)
                                            {
                                                pamount += cal_amount; 
                                                balance += cal_amount;
                                            }
                                            else
                                            {
                                                pamount += cal_amount - discount_rate;
                                                balance += cal_amount-discount_rate;
                                            }
                                            //)
                                        }
                                    }
                                    else{ // Percentage discount
                                        /* Deleted by Deng Lin 1998-05-07 11:00
                                        pamount = cal_amount*(1-discount_rate);
                                        */
                                        //( Added by Deng Lin 1998-05-07 11:00
                                        // 原程序没有累加
                                        pamount += cal_amount*(1-discount_rate);
                                        //)
                                        balance += cal_amount*(1-discount_rate);
                                    }
                                }
                            } while (svc_vw.next());

                            try {svc_vw.closeMultiView();} catch (SQLException e) {}
                            tmp_rq = new Request(Password.ecs,Password.customer);

                            /* Deleted by Deng Lin 1998-07-31 10:00
                            // no converting
                            sql = "UPDATE informix.tblaccbillinginfo set balance = " + FUMs.doubleToString((double)balance, 2);
                            */
                            //( Added by Deng Lin 1998-07-31 10:00
                            //sql = "UPDATE informix.tblaccbillinginfo set balance ="+String.valueOf(balance);
                            System.out.println( billing_id+": "+FUMs.doubleToString((double)balance, 5) );
                            sql = "UPDATE informix.tblaccbillinginfo set balance ="+FUMs.doubleToString((double)balance, 2);
                            sql += " WHERE billing_id = '" + billing_id + "'";
                            //)
                            
                            tmp_rq.setSQL(sql);
        		            tmp_rq.setOptimisticConcurrency("All");
                            tmp_rq.executeRequest();

                            //update tblInvoiceTrack.outstanding to balance
                            updateInvoice(cur_invoice_id,balance);

                            //( Modified by Deng Lin 1998-12-11 14:00 
                            /*sql = "UPDATE informix.tblBillingRecord set amount="+String.valueOf(FUMs.roundoff(amount, 2));
                            sql += ", proc_amount=" + String.valueOf(FUMs.roundoff(pamount, 2));
                            */
                            sql = "UPDATE informix.tblBillingRecord set amount="+FUMs.doubleToString((double)amount, 2);
                            sql += ", proc_amount=" + FUMs.doubleToString((double)pamount, 2);
                            sql += ", invoice_id=\"" + String.valueOf(cur_invoice_id) + "\", processed=\"t\"";
                            if (record_date == null) sql += ", record_date=\"" + today + "\"";
                            sql += " where record_id = \"" + String.valueOf(record_id) + "\"";
                            tmp_rq.setSQL(sql);
                		    tmp_rq.setOptimisticConcurrency("All");
                            tmp_rq.executeRequest();
                            //)
                        }
                        else{
                            report("error finding service type " + String.valueOf(record_type) + " for account " + billing_id);
                            pstatus = bSuccess = false;
                            return 0;
                        }
                    }
                    catch (SQLException e){
                        report("error processing record for id: " + billing_id + ", msg[" + e + "]");
                        pstatus = bSuccess = false;
                        return 0;
                    }
                } // if br is credit
            }
            else{ //Error!
                report("cannot find account info record for " + billing_id);
                pstatus = bSuccess = false;
                return 0;
            }
        }
        catch(SQLException e){
            report("error finding account info for " + billing_id + "[" +e.getMessage()+"]");
            pstatus = bSuccess = false;
            return 0;
        }
        return balance;
    }

    public String getCond(){
        String tempStr="";
        switch( site.getRBState() ) {
            case 1:
              break;
            case 2:
              tempStr = " And business_type='4' ";
              break;
            case 3:
              tempStr = " And (business_type<>'4' Or business_type is Null) ";
              break;
            default:
              break;
        }

        return tempStr;
    }

    protected void procRecords()
    {
        int count = 0;
        RelationView rv_tmp = null,bi_vw=null;
        String sql;
        int i=0;
        double balance=0;

        //get bill_type & billing_offset & payment_due settings
        FUMs.GetSysSettings();
        inv_date = FUMs.pureDateToString(new java.util.Date());
        gen_inv = false;
        if (immediate) {    // interactive immediate mode
            //(added by cqwu 98-05-21 10:00
            gen_inv=true; 
            sql = "SELECT c.account_code, b.next_statement FROM informix.tblcustomers c, informix.tblaccbillinginfo b ";
            sql += "WHERE c.record_class = 'b' AND c.status_code = 'a' AND c.account_code = b.billing_id AND c.account_code = '" + proc_acc + "'";
            try {
                
                RelationView rv_a = FUMs.request(sql);
                if (rv_a!=null && rv_a.first()) {
                    sql = "SELECT record_id,billing_id,customer_id,service_id,record_type,record_unit,record_date,amount,credit,processed,invoice_id ";
                    sql += "FROM informix.tblbillingrecord ";
                    sql += "WHERE (processed IS NULL OR processed <> 't') ";
                    //(deleted by cqwu 98-05-21 10:00
                    //sql += "AND billing_id = " + proc_acc;
                    //replace by next line
                    sql += "AND billing_id = '" + proc_acc+"'";
                    //)end of edition
                    System.out.println(sql);
                    try {
                        rv_tmp = FUMs.request(sql);
                    } catch(SQLException e){
                        System.out.println("Consolidation Error: " + e);
                        rv_tmp = null;
                    }
                }
                //(added by cqwu 98-05-21 10:00
                else  
                {
                    report("Billing_id["+proc_acc+"] not found !");
                    return;
                }
                //)

                if (rv_tmp != null){
                    bSuccess = true;
                    try{
                        if (rv_tmp.first())
                        do {
                            //(deleted by cqwu 98-05-21 10:00
                            //computeBalance(rv_tmp);
                            //replace by next line
                            balance=computeBalance(rv_tmp);
                            //)end of edition
                        } while (rv_tmp.next() && !bRequestCancel && pstatus);
                        //(added by cqwu 98-05-21 10:00
                        else
                        {
                            sql = "SELECT balance FROM informix.tblaccbillinginfo ";
                            sql += "WHERE billing_id = '" + proc_acc + "'";
                            //System.out.println(sql);
                            bi_vw = FUMs.request(sql);
                            if (bi_vw != null){
                                if (bi_vw.first()){ 
                                    balance=bi_vw.getFloat("balance");
                                }
                                try {bi_vw.closeMultiView();} catch(SQLException e) {}     
                            }
                        }
                        //)end of edition
                        //deleted by cqwu 98-05-21 10:00
                        // if (pstatus && !bRequestCancel) gen_inv = true;
                        //replace by next line
                        if (!pstatus || bRequestCancel) gen_inv = false;
                        //end 
                    } catch(SQLException e) {
                        report("error fetching billing record ["+e.getMessage()+"]");
                        bSuccess = false;
                    }
                    //(deleted by cqwu 98-05-21 10:00
                    //  if (gen_inv) createInvoice(proc_acc, inv_date, balance);
                }
                try {rv_tmp.closeMultiView();} catch(SQLException e) {}
            } catch(SQLException e) {
                report("error fetching billing record ["+e.getMessage()+"]");
                bSuccess = false;
            }
            i++;
        }

        else {  // batch processing
            //Count total number of billable accounts
            sql = "SELECT COUNT(*) AS count FROM informix.tblcustomers ";
            sql += "WHERE record_class = 'b' AND status_code = 'a'";
            //( Added by Deng Lin 1999-03-24 10:00
            sql += getCond();
            //)
            try {
                rv_tmp = FUMs.request(sql);
                if (rv_tmp!=null && rv_tmp.first()) count = rv_tmp.getInt("count");
            } catch (SQLException e) {
                report("Consoliation Error: " + e);
            }
            if (rv_tmp!=null) {try {rv_tmp.closeMultiView();} catch (SQLException e) {}}

            if(count > 0){
                //Create Retrieve on tblBillingRecord
                sql = "SELECT c.account_code, b.next_statement FROM informix.tblcustomers c, informix.tblaccbillinginfo b ";
                sql += "WHERE c.record_class = 'b' AND c.status_code = 'a' AND c.account_code = b.billing_id";
                //( Added by Deng Lin 1999-03-24 10:00
                sql += getCond();
                //)
                try {
                    RelationView rv_a = FUMs.request(sql.trim());
                    java.util.Vector acc_list = new java.util.Vector();
                    java.util.Vector next_list = new java.util.Vector();
                    if (rv_a!=null && rv_a.first()) {
                        String acc, next;
                        do {
                            acc = rv_a.getString("account_code");
                            if (rv_a.isNull("next_statement"))
                                next = "";
                            else {
                                java.util.Date d = rv_a.getDate("next_statement");
                                next = FUMs.pureDateToString(d);
                            }
                            acc_list.addElement(acc);
                            next_list.addElement(next);
                        } while (rv_a.next());
                    }
                    try { if (rv_a!=null) rv_a.closeMultiView();} catch (SQLException e) {}
                    
                    for (i=0; i<acc_list.size(); i++) {
                        String next_statement = (String) next_list.elementAt(i);
                        //the next line was deleted by cqwu 98-05-26 11:00
                        //if (next_statement == "" || FUMs.parseServicedate(next_statement).before(FUMs.parseServicedate(inv_date)))
                        //replaced by next line
                        if (next_statement == "" ||!( FUMs.parseServicedate(next_statement).after(FUMs.parseServicedate(inv_date))))
                        //)   
                            gen_inv = true;
                        else
                            gen_inv = false;
                        proc_acc = (String) acc_list.elementAt(i);
                        sql = "SELECT record_id,billing_id,customer_id,service_id,record_type,record_unit,record_date,amount,credit,processed,invoice_id ";
                        sql += "FROM informix.tblbillingrecord ";
                        sql += "WHERE (processed IS NULL OR processed <> 't') ";
                        // the next line was deleted by cqwu 98-05-26 11:00
                        // sql += "AND record_date < '" + inv_date + "' "; // process only record before today.
                        sql += "AND billing_id = '" + proc_acc + "'";

                        System.out.println(sql);
                        try {
                            rv_tmp = FUMs.request(sql);
                        } catch(SQLException e){
                            System.out.println("Consolidation Error: " + e);
                            rv_tmp = null;
                        }

                        if (rv_tmp != null) {
                            bSuccess = true;
                            //Process the first Record
                            try{
                                if (rv_tmp.first()) {
                                    do {
                                        balance = computeBalance(rv_tmp);
                                    } while (!bRequestCancel && rv_tmp.next() && pstatus);
                                    if (!bRequestCancel && pstatus && gen_inv) createInvoice(proc_acc, inv_date, balance);
                                }
                                else {
                                    //check for billing accounts with no activities
                                    if (gen_inv) checkActiveBilling(proc_acc);
                                }
                            } catch(SQLException e) {
                                report("error fetching billing record ["+e.getMessage()+"]");
                                bSuccess = false;
                            }
                            try {rv_tmp.closeMultiView();} catch(SQLException e) {}
                        }
                        else {
                            report("fail to create billing record multiview object for account: " + proc_acc);
                            bSuccess = false;
                        }
                        site.dispProgress(i + 1,count);
                        if (bRequestCancel) break;
                    }
                } catch(SQLException e) {
                    report("error fetching billing record ["+e.getMessage()+"]");
                    bSuccess = false;
                }
            }   //if count > 0
        }   // else batch processing
        report("processed " + i + " records "+(bSuccess?"successfully":"with errors"));
    }

    public synchronized void run()
    {
        try{ // for finally
            report("started by "+opr_name);
            ///lockTable(true);
            procRecords();

            if(bRequestCancel){
                report("canceled");
            }
            else{
                report("stopped");
            }
        }
        finally{
            ///lockTable(false);
        }
    }

    public Consolidation() {
        opr_name = Password.opr_name;
    }

    public Consolidation(BillingSubsystem site)
    {
        this();
        this.site = site;
    }
   
    //(Added by cqwu 98-05-21 10:00
    public Consolidation(BillingSubsystem site,String bacc) {
        this();
        this.site=site;
        immediate = true;
        proc_acc = bacc;
    }
    //)

    public Consolidation(String bacc) {
        this();
        immediate = true;
        proc_acc = bacc;
    }

    // the following methods implements BssOpSafe
    public void lockTable(boolean bLock)
    {
        FUMs.lockTable("informix.tblbillingrecord",bLock);
    }

    public void requestCancel()
    {
        bRequestCancel = true;
    }
}
