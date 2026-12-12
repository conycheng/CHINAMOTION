/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import symantec.itools.db.pro.*;
import symjava.sql.*;
import java.awt.*;
/// class Password must exist for Session & ConnectionInfo

public class Usage_Trans
{
    /// Class Datas & Methods
    public final static int RECORD_TYPE_USAGE = 1001;
    public final static int RECORD_TYPE_TRANS = 1002;

    public static RelationView request(String sql)
    {
		RelationView rv = null;

		try{
		    Request rq = new Request(Password.ecs,Password.customer);
		    rq.setSQL(sql);
		    rq.setOptimisticConcurrency("All");
		    rq.setInitialRecordPosition("First");
		    rv = new RelationView(rq);
		    rv.setName("rv");
		}
		catch(SQLException e){
		    rv = null;
            new ErrorMessageBox(ECS.ecs,"´íÎó: " + e.getMessage()).show();
		}

		return rv;
    }

    public static Request request()
    {
		Request rq = null;
		try {
		    rq = new Request(Password.ecs,Password.customer);
		    ///rq.setSQL(sql);
		    rq.setOptimisticConcurrency("All");
		    rq.setInitialRecordPosition("First");
		}
		catch(Exception e){
		    rq = null;
            new ErrorMessageBox(ECS.ecs,"´íÎó: " + e.getMessage()).show();
		}

		return rq;
    }

    public static void setBoolean(RelationView rv,String field,boolean state) throws SQLException
    {
        String str = state?"t":"f";

        rv.setString(field,str);
    }

    public static boolean getBoolean(RelationView rv,String field) throws SQLException
    {
        boolean state = false;
        if(!rv.isNull(field)){
            String str = rv.getString(field);
            if(str != null && str.trim().equalsIgnoreCase("t")){
                state = true;
            }
        }
        return state;
    }

    public static void setString(RelationView rv,String field,String str) throws SQLException
    {
        if(str != null && str.length() > 0){
            rv.setString(field,str);
        }
        else{
            rv.setNull(field,1);
        }
    }

    public static String getSystemTime()
    {
        java.util.Date d = new java.util.Date();
        int year = d.getYear()+1900;

        /* Deleted by Deng Lin 1998-11-03 10:00
        // Y2K Error
        if(year < 100) year += 1900;
        else if(year < 20) year += 2000;
        */
        
        return year+"-"+(d.getMonth()+1)+"-"+d.getDate()+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0";
    }

    /// Object Datas & Methods
    protected String customer,billing,next_statement, today;

    protected void getCustomer_Billing(String user_id) throws SQLException
    {
        String sql = "SELECT u.account_code,h.account_b, billing_code, i.next_statement FROM informix.tblUsers u,informix.tblCustHier h, informix.tblaccbillinginfo i ";
        sql += "WHERE u.user_id = '"+user_id+"' AND h.account_a = u.account_code AND h.relationship = 'b' AND billing_code = i.billing_id";

        RelationView rv = request(sql);
        if(rv != null && rv.first()){
            if ((customer = rv.getString("account_code")) == null) customer = "";
            if ((billing = rv.getString("billing_code")) == null) billing = "";
            if ((next_statement = rv.getString("next_statement")) == null) next_statement = "";
        }
        else{
            customer = "";
            billing = "";
            next_statement = "";
        }
        try {if (rv!=null) rv.closeMultiView();} catch (symjava.sql.SQLException e) {}
    }

    protected String getOperator()
    {
        return "auto";
    }

    protected boolean procItem(RelationView rvUsage,boolean bUsage)
    {
        boolean result = false;
        try{
            String user_id = rvUsage.getString("user_id");
            int record_type = bUsage?(Usage_Trans.RECORD_TYPE_USAGE):(Usage_Trans.RECORD_TYPE_TRANS);
            float usage_time = bUsage?(float)(rvUsage.getInt("usage_time")):1;
            getCustomer_Billing(user_id);

            String sql = "SELECT * FROM informix.tblBillingRecord ";
            //sql += "WHERE user_id = '"+user_id+"' AND record_type = "+record_type;
            sql += "WHERE billing_id = '"+billing+"' AND record_type = "+record_type;
            RelationView rv = request(sql);
            if(rv != null){
                if (rv.first() && next_statement != "" && !FUMs.parseServicedate(next_statement).before(FUMs.parseServicedate(today))){
                    float record_unit = rv.getFloat("record_unit")+(float)usage_time;
                    rv.setString("customer_id",customer);
                    rv.setFloat("record_unit",record_unit);
                    ///setBoolean(rv,"processed",true);
                    ///rv.setString("processed_date",getSystemTime());
                    int loc=rv.getCurrentRecordNumber();
                    rv.saveMultiView();
                    rv.goTo(loc);
                }
                else { //insert new
                    rv.getNewRecord();
                    rv.setString("billing_id",billing);
                    rv.setString("customer_id",customer);
                    rv.setString("user_id",user_id);
                    rv.setInt("record_type",record_type);
                    rv.setFloat("record_unit",usage_time);
                    //rv.setString("record_date",getSystemTime());
                    rv.setString("record_opr",getOperator());
                    //rv.setString("unit","");
                    setBoolean(rv,"credit",false); //?
                    int loc=rv.getCurrentRecordNumber();
                    rv.saveMultiView();
                    rv.goTo(loc);
                    String id=rv.getString("record_id");
    		        Request rq = new Request(Password.ecs,Password.customer);
                    rq.setSQL("UPDATE tblBillingRecord SET record_date=\""+getSystemTime()+"\" WHERE record_id="+id);
                    rq.executeRequest();
                }
                try {rv.closeMultiView();} catch (SQLException e) {}
//                if(bUsage){
                    int row = rvUsage.getCurrentRecordNumber();
                    setBoolean(rvUsage,"processed",true);
                    rvUsage.saveMultiView();
                    rvUsage.goTo(row);
//                }

                result = true;
            }
        }
        catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"´íÎó: " + e.getMessage()).show();
        }
        return result;
    }

    protected int procRecords(boolean bUsage)
    {
        int count = 0;

        try{
            today = FUMs.getSystemDate();
            String sql = "SELECT * FROM ";
            if(bUsage) sql += "informix.tblAccountUsage WHERE processed = 'f'";
            else sql += "informix.tblTransactionLog WHERE processed = 'f'";

            RelationView rv = request(sql);
            if(rv != null && rv.first()){
                if(procItem(rv,bUsage)){
                    count++;
                }
                while(rv.next()){
                    if(procItem(rv,bUsage)){
                        count++;
                    }
                }
            }
            try {if (rv!=null) rv.closeMultiView();} catch (SQLException e) {}
        }
        catch(SQLException e){
            new ErrorMessageBox(ECS.ecs,"´íÎó: " + e.getMessage()).show();
        }

        return count;
    }

    int procUsage()
    {
        return procRecords(true);
    }

    int procTrans()
    {
        return procRecords(false);
    }

    /// for Debug Only
    public static void main(String argv[])
    {
		try {
		    Password.ecs = new symantec.itools.db.pro.Session("dbaw://[REDACTED_IP]:8888");

		    Password.customer = new symantec.itools.db.pro.ConnectionInfo("customer");
		    Password.customer.setUser("customer");
		    Password.customer.setPassword("__SET_AT_DEPLOY__");
		    Password.customer.setAutoDisconnect(true);

            Usage_Trans test = new Usage_Trans();
            test.procUsage();
            test.procTrans();

            Password.ecs.close();
        }
		catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"´íÎó: " + e.getMessage()).show();
		}
    }
}

