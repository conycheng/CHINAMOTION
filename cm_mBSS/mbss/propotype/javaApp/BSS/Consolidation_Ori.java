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

public class Consolidation implements BssOpSafe
{
    protected final String MAX_YEAR = "1999";
    protected boolean bRequestCancel = false;
    protected boolean bLockTable = false;
    protected boolean bSuccess = true;

    protected BillingSubsystem site;
    protected String opr_name;
    protected int bill_type,billing_offset,payment_due;

    protected void getSettings()
    {
        RelationView rv = null;
        String sql;

        try{
            sql = "SELECT billing_type,billing_offset,payment_due FROM informix.tblSettings ";
            rv = FUMs.request(sql);
            if(rv != null && rv.first()){
                bill_type = rv.getInt("billing_type");
                billing_offset = rv.getInt("billing_offset");
                payment_due = rv.getInt("payment_due");
            }
            else{
                site.addReport(this,"Can't get settings for unknown internal error");
                bSuccess = false;
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
            site.addReport(this,"Can't get settings: " + e.getMessage());
            bSuccess = false;
        }
    }

    protected String getNextStatement(String stat)
    {
        java.util.Date d = FUMs.parseServicedate(stat);
        //java.util.Date d = FUMs.parseDate(stat);
        if(bill_type == 0){ // anniversary: billing after days of the next month
//            billing_offset += FUMs.getDaysInMonth(1900+d.getYear(),(d.getMonth()+1)%12+1);
            return FUMs.AdvAMonth(d);
        }
        else{ // monthly: billing in the 1st day of next month
            d.setMonth(d.getMonth()+1); // java.util.Date auto increase year if needed
            d.setDate(1);
            return FUMs.dateToString(d);
        }
    }

    protected void updateInvoice(int id,float balance)
    {
        Request rq = null;
        String sql;

        try{
            sql = "UPDATE informix.tblinvoicetrack ";
            sql += "SET outstanding = '" + FUMs.toDecimal(balance,2) + "'";
            sql += " WHERE invoice_id = " + id + " ";

            rq = FUMs.request();
            System.out.println(sql);
            rq.setSQL(sql);
        	rq.setOptimisticConcurrency("All");
            rq.executeRequest();
        }
        catch(SQLException e){
            site.addReport(this,"Can't update invoice: " + e.getMessage());
            bSuccess = false;
        }
    }

    //date must follow yyyy-mm-dd HH:MM:SS.OOOOO  (if mm < 10 ahead with 0, dd < 10 ahead with 0, ...)
    protected boolean createInvoice(RelationView abi_vw,String billing_id,String date,float balance)
    {
        RelationView it_vw = null;
        String sql;
        boolean create_new = false;

        try{
            String next_statement;
            if(abi_vw.isNull("next_statement")){
                //? how to do if next_statement is null
                ///next_statement = FUMs.getSystemTime();
                next_statement = "";
            }
            else{
                java.util.Date d = abi_vw.getDate("next_statement");
                next_statement = FUMs.pureDateToString(d);
//                next_statement = abi_vw.getString("next_statement");
            }

//            if(next_statement.compareTo(date) < 0){ // create a new Invoice String
            if (next_statement == "" || FUMs.parseServicedate(next_statement).before(FUMs.parseServicedate(date))){ // create a new Invoice String if current day > 'next_statement'
                String invoice_date,due_date;
                int cur_invoice_id = -1;

                if(!abi_vw.isNull("cur_invoice_id")){
                    cur_invoice_id = abi_vw.getInt("cur_invoice_id");
                }

                // calculate next_statement & invoice_date & due_date
                String cur_statement;
                if(next_statement.equals("")){
                    cur_statement = FUMs.getSystemDate();
                    next_statement = getNextStatement(cur_statement);
                }
                else{
                    cur_statement = next_statement;
                    next_statement = getNextStatement(next_statement);
                }
                sql = "SELECT * FROM informix.tblinvoicetrack ";
                sql += "WHERE billing_id = '" + billing_id + "' AND invoice_date >= '" + next_statement + "'"; // add only to reduce resultset
                it_vw = FUMs.request(sql);
                if(it_vw != null){
                    if (!it_vw.first()) {   //Sorry, it isn't there!

                        invoice_date = next_statement;
                        due_date = FUMs.dayOffset(invoice_date,payment_due); // payment_due is set by getSettings

                        it_vw.getNewRecord();
                        it_vw.setString("billing_id",billing_id);

                        it_vw.setString("invoice_date",MAX_YEAR + "-01-01 00:00:00.0");
                        it_vw.saveMultiView();  // First save a new record, update below
                        if (it_vw!=null) {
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
                                sql += "pre_balance='" + FUMs.toDecimal(balance,2) + "',";
                                sql += "outstanding='" + FUMs.toDecimal(balance,2) + "' ";
                                sql += "WHERE invoice_id = '" + invoice_id + "'";
                                Request tmp_rq = new Request(Password.ecs, Password.customer);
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
                		        }
                                return true;
                            }
                        }
                        else {
                            site.addReport(this,"Can't create new invoice for unknown internal error");
                            bSuccess = false;
                        }
                    }
                    try {it_vw.closeMultiView();} catch (SQLException e) {}
                }
                else{
                    site.addReport(this,"Can't create new invoice for unknown internal error");
                    bSuccess = false;
                }
                return false;
            }
            else return false;
        }
        catch(SQLException e){
            site.addReport(this,"Can't create new invoice: " + e.getMessage());
            bSuccess = false;
            return false;
        }
    }

    protected void checkActiveBilling()
    {
        RelationView abi_vw = null, ct_vw=null;
        String sql;
        int pos;

        try{
            String today = FUMs.getSystemDate();
            sql = "SELECT billing_id,last_invoice_id,cur_invoice_id,next_statement,balance ";
            sql += "FROM informix.tblaccbillinginfo ";
            sql += "WHERE next_statement < '" + today + "'";

            System.out.println(sql);
            abi_vw = FUMs.request(sql);
            if(abi_vw != null){
                if (abi_vw.first()) {
                    String b_code = abi_vw.getString("billing_id");
                    ct_vw = FUMs.request("Select status_code from informix.tblcustomers where account_code = '" + b_code + "'");
                    if (ct_vw != null && ct_vw.first() && !ct_vw.isNull("status_code") && ct_vw.getString("status_code")!="d") {
                        if (!bRequestCancel){
                            pos = abi_vw.getCurrentRecordNumber();
                            if (createInvoice(abi_vw,abi_vw.getString("billing_id"),today,abi_vw.getFloat("balance"))) {
                                abi_vw.restartMultiView();
                                abi_vw.goTo(pos);
                            }
                        }
                    }
                    try {if (ct_vw!=null) ct_vw.closeMultiView();} catch (SQLException e) {}
                    while(!bRequestCancel && abi_vw.next()){
                        b_code = abi_vw.getString("billing_id");
                        ct_vw = FUMs.request("Select status_code from informix.tblcustomers where account_code = '" + b_code + "'");
                        if (ct_vw != null && ct_vw.first() && !ct_vw.isNull("status_code") && ct_vw.getString("status_code")!="d") {
                            pos = abi_vw.getCurrentRecordNumber();
                            if (createInvoice(abi_vw,abi_vw.getString("billing_id"),today,abi_vw.getFloat("balance"))) {
                                abi_vw.restartMultiView();
                                abi_vw.goTo(pos);
                            }
                        }
                        try {if (ct_vw!=null) ct_vw.closeMultiView();} catch (SQLException e) {}
                    }
                }
                try {abi_vw.closeMultiView();} catch (SQLException e) {}
            }
            else{
                site.addReport(this,"fail to get no-activity account info");
                bSuccess = false;
            }
        }
        catch(SQLException e){
            site.addReport(this,"error getting no-activity account: " + e.getMessage());
            bSuccess = false;
        }
    }

    void settleInvoice(String b_code, float new_balance, int inv_id) {
        symantec.itools.db.pro.Request bi_req, it_req;
        symantec.itools.db.pro.RelationView it_rvw;

        try {
            boolean cont = true;
		    Date d=new Date();
    		String sd=d.getYear()+"-"+(d.getMonth()+1)+"-"+d.getDate()+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0";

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
            site.addReport(this, "error while settling past invoices: " + e.getMessage());
        }
    }

	void ApplyCredit(String b_code, float f_payment, float f_old_balance, int cur_inv_id) {
        float f_new_balance= -(f_payment-f_old_balance);
		try{    // update new balance into billing info
		    symantec.itools.db.pro.Request abi_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    abi_rq.setSQL("update informix.tblAccBillingInfo set balance="+f_new_balance+" WHERE billing_id = \""+b_code+"\"");
		    abi_rq.setOptimisticConcurrency("All");
		    //abi_rq.setInitialRecordPosition("First");
		    abi_rq.executeRequest();

                // settle old invoices.
		    if (f_new_balance >= 0) settleInvoice(b_code, f_new_balance, cur_inv_id);
		}
		catch(symjava.sql.SQLException e){
            site.addReport(this,"err: cannot find account info record for " + b_code);
        }
	}

    protected void computeBalance(RelationView br_vw) {
        RelationView abi_vw, svc_vw = null;
        String sql;

        boolean credit;
        String billing_id="?";
        String srvc_id;
        int cur_invoice_id;
        int record_type;
        int record_id;
        float record_unit;
        float amount = 0;
        float pamount = 0;
        float cal_amount;
        String record_date;
        float balance = 0;
        String acc_stat = "a";

        String today = FUMs.getSystemDate();

        try{
            credit = FUMs.getBoolean(br_vw,"credit");
            billing_id = br_vw.getString("billing_id");
            srvc_id = FUMs.getString(br_vw,"service_id");
            record_type = br_vw.getInt("record_type");
            record_id = br_vw.getInt("record_id");
            record_unit = br_vw.getFloat("record_unit");
            record_date = br_vw.getString("record_date");

            //Get AccBillingInfo
            sql = "SELECT abi.billing_id,abi.last_invoice_id,abi.cur_invoice_id,abi.next_statement,abi.balance,ct.status_code ";
            sql += "FROM informix.tblaccbillinginfo as abi, informix.tblcustomers as ct ";
            sql += "WHERE abi.billing_id = '" + billing_id + "' and abi.billing_id = ct.account_code";

//            sql = "SELECT billing_id,last_invoice_id,cur_invoice_id,next_statement,balance ";
//            sql += "FROM informix.tblaccbillinginfo ";
//            sql += "WHERE billing_id = '" + billing_id + "'";

            //System.out.println(sql);
            abi_vw = FUMs.request(sql);
            if (abi_vw != null){
                if (abi_vw.first()){ // update old
                    if (!abi_vw.isNull("balance")){ // else use default
                        try {
                            balance = abi_vw.getFloat("balance");
                        }
                        catch(SQLException e) {
                            balance = 0;
                        }
                    }
//                    if (!abi_vw.isNull("status_code")) acc_stat = abi_vw.getString("status_code");
                    acc_stat = "a";
                }
                else{ //Error!
                    site.addReport(this,"err: cannot find account info record for " + billing_id);
                }
//                createInvoice(abi_vw,billing_id,record_date,balance);
                if (createInvoice(abi_vw,billing_id,today,balance)) {
                    abi_vw.restartMultiView();
                    abi_vw.first();
                }
                cur_invoice_id = abi_vw.getInt("cur_invoice_id");
                try {abi_vw.closeMultiView();} catch (SQLException e) {}
            }
            else{ //Error!
                site.addReport(this,"cannot find account info record for " + billing_id);
                return;
            }

                //if record_date later than tblAccBillingInfo.next_statement create a new Invoice
        }
        catch(SQLException e){
            site.addReport(this,"error finding account info for " + billing_id + "[" +e.getMessage()+"]");
            bSuccess = false;
            return;
        }

        if (credit) {
            try {
                ApplyCredit(billing_id, amount, balance, cur_invoice_id);
                //Mark record processed.
                br_vw.setInt("invoice_id", cur_invoice_id);
                FUMs.setBoolean(br_vw,"processed",true);
                //set processed_date
                int pos = br_vw.getCurrentRecordNumber();
                br_vw.saveMultiView();
                br_vw.goTo(pos);
            }
            catch (SQLException e){
                site.addReport(this,"error processing record for id: " + billing_id + ", msg[" + e + "]");
            }
        }
        else {
            try {
                sql = "SELECT cs.srvc_id, price_waived, s.unit_prorated, s.unit_block,s.block_round_up,unit_price,discount_type,discount_rate ";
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
                float unit_block = 1;
                float unit_price;
                int discount_type = 0;
                float discount_rate = 0;
                float subbalance = 0;
                if(svc_vw != null && svc_vw.first()){
                    do {
                        price_waived = FUMs.getBoolean(svc_vw,"price_waived");

                        if (!svc_vw.isNull("unit_prorated")) { // else use default
                            unit_prorated = FUMs.getBoolean(svc_vw, "unit_prorated");
                        }
                        if (!svc_vw.isNull("unit_block")) { // else use default
                            unit_block = svc_vw.getFloat("unit_block");
                        }
                        if (!svc_vw.isNull("block_round_up")) {
                            blk_rnd_up = FUMs.getBoolean(svc_vw, "block_round_up");
                        }
                        if (!svc_vw.isNull("discount_type")) { // else use default
                            discount_type = svc_vw.getInt("discount_type");
                        }
                        if (!svc_vw.isNull("discount_rate")) { // else use default
                            discount_rate = svc_vw.getFloat("discount_rate");
                        }
                        if ((srvc_id==null) || (srvc_id=="")) srvc_id = svc_vw.getString("srvc_id");
                        if (!svc_vw.isNull("unit_price")) { // else use default
                            unit_price = svc_vw.getFloat("unit_price");
                        }
                        else {
                            site.addReport(this,"unit_price not defined for service " + srvc_id);
                            return;
                        }
            //calculate amount
                        double tt = java.lang.Math.IEEEremainder((double)record_unit, (double)unit_block);
                        if (!unit_prorated && tt != 0) { ///if(record_unit % unit_block != 0)
                            if (blk_rnd_up)
                                cal_amount = unit_block*(1+((int)record_unit)/((int)unit_block));
                            else
                                cal_amount = unit_block*(((int)record_unit)/((int)unit_block));
                        }
                        else {
                            cal_amount = record_unit;
                        }

                        cal_amount *= unit_price; // use amount as currency
                        amount += cal_amount;

                        if(!price_waived){
                            if(discount_type == 0){ // Fixed discount
                                if (cal_amount > discount_rate){
                                    pamount = cal_amount - discount_rate;
                                    balance += cal_amount-discount_rate;
                                }
                            }
                            else{ // Percentage discount
                                pamount = cal_amount*(1-discount_rate);
                                balance += cal_amount*(1-discount_rate);
                            }
                        }
                    } while (svc_vw.next());

//                    abi_vw.setString("balance",FUMs.toDecimal(balance,2));
//                    int pos = abi_vw.getCurrentRecordNumber();
//                    abi_vw.saveMultiView();
//                    abi_vw.goTo(pos);
                    try {svc_vw.closeMultiView();} catch (SQLException e) {}
                    Request tmp_rq = new Request(Password.ecs,Password.customer);

                    sql = "UPDATE informix.tblaccbillinginfo set balance = " + FUMs.toDecimal(balance, 2);
                    sql += " WHERE billing_id = '" + billing_id + "'";

                    tmp_rq.setSQL(sql);
        		    tmp_rq.setOptimisticConcurrency("All");
                    tmp_rq.executeRequest();

                    //update tblInvoiceTrack.outstanding to balance
                    updateInvoice(cur_invoice_id,balance);

//                    br_vw.setString("amount",String.valueOf(amount));
//                    br_vw.setInt("invoice_id",cur_invoice_id);
//                    FUMs.setBoolean(br_vw,"processed",true);
                    //set processed_date
//                    int pos = br_vw.getCurrentRecordNumber();
//                    br_vw.saveMultiView();
//                    br_vw.goTo(pos);
                    sql = "UPDATE informix.tblBillingRecord set amount="+String.valueOf(amount);
                    sql += ", proc_amount=" + String.valueOf(pamount);
                    sql += ", invoice_id=\"" + String.valueOf(cur_invoice_id) + "\", processed=\"t\"";
                    if (record_date == null) sql += ", record_date=\"" + today + "\"";
                    sql += " where record_id = \"" + String.valueOf(record_id) + "\"";
                    tmp_rq.setSQL(sql);
        		    tmp_rq.setOptimisticConcurrency("All");
                    tmp_rq.executeRequest();
                }
                else{
                    site.addReport(this,"error finding service type " + String.valueOf(record_type) + " for account " + billing_id);
                }
            }
            catch (SQLException e){
                site.addReport(this,"error processing record for id: " + billing_id + ", msg[" + e + "]");
            }
        } // if br is credit
    }

    protected void procRecords()
    {
        int count = 0;
        RelationView rv = null;
        String sql;
        int i=0;

        //get bill_type & billing_offset & payment_due settings
        getSettings();

        //Count total number of tblCustService
        try{
            sql = "SELECT COUNT(*) AS count FROM informix.tblbillingrecord ";
            sql += "WHERE processed IS NULL OR processed <> 't' ";

            System.out.println(sql);
            rv = FUMs.request(sql);
            if(rv != null && rv.first()){
                count = rv.getInt("count");
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
            System.out.println("Consolidation Error: " + e);
        }

        if(count > 0){
        //Create Retrieve on tblBillingRecord
            try{
                sql = "SELECT record_id,billing_id,customer_id,service_id,record_type,record_unit,record_date,amount,credit,processed,invoice_id ";
                ///sql = "SELECT record_id,billing_id,customer_id,record_type,record_unit,record_date,amount,credit,processed,processed_date,invoice_id ";
                sql += "FROM informix.tblbillingrecord ";
                sql += "WHERE processed IS NULL OR processed <> 't' ";

                System.out.println(sql);
                rv = FUMs.request(sql);
            }
            catch(SQLException e){
                System.out.println("Consolidation Error: " + e);
                rv = null;
            }

            if(rv == null){
                site.addReport(this,"no record processed");
                return;
            }

//            int i = 0;
            bSuccess = true;
        //Process the first Record
            try{
                if(rv.first()){
                    computeBalance(rv);
                }
            ///else{
            /// it's imposible because count > 0
            ///}
            }
            catch(SQLException e){
                site.addReport(this,"error fetching billing record ["+e.getMessage()+"]");
                bSuccess = false;
            }
            site.dispProgress(++i,count);

        //Process following Records
            while(!bRequestCancel){
                try{
                    if(rv.next()){
                        computeBalance(rv);
                    }
                    else{
                        break;
                    }
                }
                catch(SQLException e){
                    site.addReport(this,"error fetching billing record ["+e.getMessage()+"]");
                    bSuccess = false;
                }
                site.dispProgress(++i,count);
            }
            try {rv.closeMultiView();} catch(SQLException e) {}
        }

        if(!bRequestCancel){
            //check for billing accounts with no activities
            checkActiveBilling();
        }

        site.addReport(this,"processed " + i + " records "+(bSuccess?"successfully":"with errors"));
    }

    public synchronized void run()
    {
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
        }
        finally{
            ///lockTable(false);
        }
    }

    public Consolidation(BillingSubsystem site)
    {
        this.site = site;
        opr_name = Password.opr_name;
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
