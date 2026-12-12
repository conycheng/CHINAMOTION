/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
// public void fetchData(String plan_id)
// Read Data from tblServicePlan
//   protected void putData() throws symjava.sql.SQLException
// Write Data to tblServicePlan

import java.util.Hashtable;
import java.util.*;

public class DServicePlanComp
{
    public String plan_id;
    public String srvc_id;
    public String units;
    public int units1;
    public int max_units;
    public String descr;

 symantec.itools.db.pro.RelationView informix_tblServicePlanComp = null;

 protected boolean queryService(String Plan_id)
    {
		boolean retv = false;
		try{
		    String sql = "SELECT * FROM informix.tblServicePlanComp ";
		    if(!Plan_id.equals("")){
		        sql += "Where plan_id = '"+Plan_id+"'";
		    }
		    symantec.itools.db.pro.Request informix_tblServicePlanCompRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblServicePlanCompRequest.setSQL(sql);
		    informix_tblServicePlanCompRequest.setOptimisticConcurrency("All");
		    informix_tblServicePlanCompRequest.setInitialRecordPosition("First");
		    try {if (informix_tblServicePlanComp!=null) informix_tblServicePlanComp.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_tblServicePlanComp = new symantec.itools.db.pro.RelationView(informix_tblServicePlanCompRequest);
		    informix_tblServicePlanComp.setName("informix_tblServicePlanComp");
		    if(informix_tblServicePlanComp.first()){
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
        }
        else plan_id="";
        if (descr!=null) {
            descr=descr.trim();
        }
        else descr="";
        if (srvc_id!=null ) {
            srvc_id=srvc_id.trim();
        }
        else srvc_id="";
    }

    protected void setString(String field,String str) throws symjava.sql.SQLException
    {
        if(str != null && str.length() > 0){
            informix_tblServicePlanComp.setString(field,str);
        }
        else{
            informix_tblServicePlanComp.setNull(field,1);
        }
    }

 protected boolean putData()
    {
        try {
           if(!queryService(plan_id))
             if(!informix_tblServicePlanComp.getNewRecord())
              {   System.out.println("can't create new record");
                  return false;
              }
           int Uindex;
           Uindex=units.indexOf(units,'/');
           units1=Integer.parseInt(units.substring(0,Uindex));
           max_units=Integer.parseInt(units.substring(Uindex,units.length()-1));
           setString("plan_id",plan_id);
           setString("srvc_id",srvc_id);
           informix_tblServicePlanComp.setInt("units",units1);
           informix_tblServicePlanComp.setInt("max_units",max_units);
           informix_tblServicePlanComp.saveMultiView();
          int loc = informix_tblServicePlanComp.getCurrentRecordNumber();
          informix_tblServicePlanComp.goTo(loc);
          return true;
        }
          catch(symjava.sql.SQLException e){
          System.out.println("ServicePlan: "+e.getMessage());
          return false;
             }
    }
}