/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.util.Hashtable;
import java.util.*;

public class DServicePlan
{
    public String plan_id;  //char [10]
    public String plan_descr; // char [30]
    public String start_date; //datetime
    public String stop_date;  //datetime
    public String discount_rate;
    public int discount_type;  //0-fixed discount. 1-percentage discount
    public String notes;
    boolean PutOk=false;

 symantec.itools.db.pro.RelationView informix_tblServicePlan = null;

 protected void openView()
    {
      querytblServicePlan("");
    }


 protected boolean querytblServicePlan(String Plan_id)
    {
		boolean retv = false;
		try{
		    String sql = "SELECT * FROM informix.tblServicePlan ";

		    if(!Plan_id.equals("")){
		        sql += "Where plan_id = '"+Plan_id+"'";
		    }
		    symantec.itools.db.pro.Request informix_tblServicePlanRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblServicePlanRequest.setSQL(sql);
		    informix_tblServicePlanRequest.setOptimisticConcurrency("All");
		    informix_tblServicePlanRequest.setInitialRecordPosition("First");
		    try {if (informix_tblServicePlan != null) informix_tblServicePlan.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_tblServicePlan = new symantec.itools.db.pro.RelationView(informix_tblServicePlanRequest);
		    informix_tblServicePlan.setName("informix_tblServicePlan");
		    if(informix_tblServicePlan.first()){
		        retv = true;
            }
		}
		catch(symjava.sql.SQLException e){
		    System.out.println(e.getMessage());
		}

		return retv;
    }

  public void trim(){
        if (plan_id!=null){
            plan_id=plan_id.trim();
            if(plan_id.length()==0){
                plan_id=null;
            }
        }
        else{
            plan_id=null;
        }
        if (plan_descr!=null) {
            plan_descr=plan_descr.trim();
            if(plan_descr.length()==0){
                plan_descr=null;
            }
        }
        else{
            plan_descr=null;
        }
        if (start_date!=null ) {
            start_date=start_date.trim();
            if(start_date.length()==0){
                start_date=null;
            }
        }
        else{
            start_date=null;
        }
        if (stop_date!=null) {
            stop_date=stop_date.trim();
            if(stop_date.length()==0){
                stop_date=null;
            }
        }
        else{
            stop_date=null;
        }
        if (discount_rate!=null) {
            discount_rate=discount_rate.trim();
            if(discount_rate.length()==0){
                discount_rate=null;
            }
        }
        else{
            discount_rate=null;
        }
        if (notes!=null) {
            notes=notes.trim();
            if(notes.length()==0){
                notes=null;
            }
        }
        else{
            notes=null;
        }
    }

    protected void setString(String field,String str) throws symjava.sql.SQLException
    {
        if(str != null && str.length() > 0){
            informix_tblServicePlan.setString(field,str);
        }
        else{
            informix_tblServicePlan.setNull(field,1);
        }
    }

    protected void setFloat(String field,String fnum) throws symjava.sql.SQLException
    {
        if(fnum != null && fnum.length() > 0 && Float.valueOf(fnum).floatValue()>0){
            informix_tblServicePlan.setFloat(field,(Float.valueOf(fnum)).floatValue());
        }
        else{
            informix_tblServicePlan.setNull(field,8);
        }
    }
/*
 protected void settblServicePlan() throws symjava.sql.SQLException
    {
        setString("plan_id",plan_id);
        setString("plan_descr",plan_descr);
       // setString("start_date","19"+start_date+".0");
       // setString("stop_date","19"+stop_date+".0");
        setFloat("discount_rate",discount_rate);
        informix_tblServicePlan.setInt("discount_type",discount_type);
        //setString("notes",notes);
    }
*/
  protected boolean update()
    {
        try{
            System.out.println("Update Table Services");
            trim();
            if(plan_id.equals("")){
                System.out.println("plan_id is NULL");
                return false;
            }
            if(!querytblServicePlan(plan_id)){
                return insert();
            }

            //setString("plan_id",plan_id);
            if(plan_descr==null){
                informix_tblServicePlan.setNull("plan_descr",1);    
            }
            else{
                setString("plan_descr",plan_descr);
            }
            if(discount_rate==null){
                informix_tblServicePlan.setNull("discount_rate",6);
            }
            else{
                //(deleted by cqwu 98-05-21 10:00
                //setFloat("discount_rate",discount_rate);
                //this option will be done later.
                //)
                }
            informix_tblServicePlan.setInt("discount_type",discount_type);
            //setString("notes",notes);
            int loc = informix_tblServicePlan.getCurrentRecordNumber();
            informix_tblServicePlan.saveMultiView();
            informix_tblServicePlan.goTo(loc);
		    symantec.itools.db.pro.Request informix_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
            String sql=null;
            if(start_date==null){
                sql="(NULL";
            }
            else{
                sql="(\""+start_date+"\"";
            }
            if(stop_date==null){
               //(added by cqwu in next line 98-05-21 10:00 :",Float.valueOf(discount_rate).floatValue()"
                sql+=",NULL,"+Float.valueOf(discount_rate).floatValue()+")";
            }
            else{
                //(added by cqwu in next line 98-05-21 10:00 :",Float.valueOf(discount_rate).floatValue()"
                sql+=",\""+stop_date+"\","+Float.valueOf(discount_rate).floatValue()+")";
            }
    		//(added by cqwu in next line 98-05-21 10:00 :",discount_rate"
            informix_rq.setSQL("update informix.tblservicePlan set (start_date,stop_date,discount_rate)="+sql+" WHERE plan_id=\""+plan_id+"\"");
		    informix_rq.executeRequest();
         }
        catch(symjava.sql.SQLException e){
         System.out.println("Services: "+e.getMessage());
         return false;
        }
        return true;
    }

  protected boolean insert()
    {
        try{
            System.out.println("Insert into Table ServicePlan");
            trim();
            if(plan_id==null){
                System.out.println("plan_id is NULL");
                return false;
            }
            if(querytblServicePlan(plan_id)){
                return update();
                
            }
            if(!informix_tblServicePlan.getNewRecord()){
                System.out.println("can't create new record");
                return false;
            }

            setString("plan_id",plan_id);
            if(plan_descr==null){
                informix_tblServicePlan.setNull("plan_descr",1);    
            }
            else{
                setString("plan_descr",plan_descr);
            }
            if(discount_rate==null){
                informix_tblServicePlan.setNull("discount_rate",6);
            }
            else{
                //(deleted by cqwu 98-05-21 10:00 
                //setFloat("discount_rate",discount_rate);
                //)
            }
            informix_tblServicePlan.setInt("discount_type",discount_type);
            //setString("notes",notes);
            int loc = informix_tblServicePlan.getCurrentRecordNumber();
            informix_tblServicePlan.saveMultiView();
            informix_tblServicePlan.goTo(loc);
		    symantec.itools.db.pro.Request informix_rq = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);

            String sql=null;
            if(start_date==null){
                sql="(NULL";
            }
            else{
                sql="(\""+start_date+"\"";
            }
            if(stop_date==null){
                //(added by cqwu in next line 98-05-21 10:00 :",Float.valueOf(discount_rate).floatValue()"
                sql+=",NULL,"+Float.valueOf(discount_rate).floatValue()+")";
            }
            else{
                //(added by cqwu in next line 98-05-21 10:00 :",Float.valueOf(discount_rate).floatValue()"
                sql+=",\""+stop_date+"\","+Float.valueOf(discount_rate).floatValue()+")";
            }
    		//(added by cqwu in next line 98-05-21 10:00 :",discount_rate"
            informix_rq.setSQL("update informix.tblservicePlan set (start_date,stop_date,discount_rate)="+sql+" WHERE plan_id=\""+plan_id+"\"");
		    informix_rq.executeRequest();
            
        }
        catch(symjava.sql.SQLException e){
            System.out.println("ServicePlan: "+e.getMessage());
            return false;
        }
        return true;
    }

 public boolean fetchData(String Plan_id)
    {
	    boolean result=false;
	    System.out.println("fetch from Table ServicePlan");
	    try{
	        if(!Plan_id.equals("")){
	            if(!querytblServicePlan(Plan_id)) return result;
	        }
            plan_id = informix_tblServicePlan.getString("plan_id");
            plan_descr = informix_tblServicePlan.getString("plan_descr");
            start_date = informix_tblServicePlan.getString("start_date");
            if(start_date!=null){
                start_date=start_date.substring(2,19);
            }
            stop_date = informix_tblServicePlan.getString("stop_date");
            if(stop_date!=null){
                stop_date=stop_date.substring(2,19);
            }
            discount_rate = String.valueOf(informix_tblServicePlan.getFloat("discount_rate"));
            discount_type = informix_tblServicePlan.getInt("discount_type");
            //if(!informix_tblServicePlan.isNull("notes")){
            //    notes = informix_tblServicePlan.getString("notes");
            //}
            //else notes = "";
            result=true;
		}
		catch(symjava.sql.SQLException e){
		    System.out.println("Table Services Fetch Error:"+e.getMessage());
		}
	return result;
    }


}