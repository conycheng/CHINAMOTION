/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import symantec.itools.db.pro.*;
import symjava.sql.*;
import java.util.Vector;

public class DServices
{
    public String  srvc_id;            // char[10]
    public String  descr;              // char[30]
    public int     var_charge_type;    // integer
    ///public boolean recurrent;       //
    public int     cal_interval;       // <0-by usage, 0-one time, >1-recurrent
    public boolean price_waived;       //
    public String  unit_price;         // currency(decimal)
    public String  unit_block;         // float
    public boolean round_up;           // String "t" or "f"
    public boolean unit_prorated;
    public String  base_rate;          // float
    public int     base_type;          // 0-unit, 1-price
    public int     base_usage;         // 0-take higher 1-take base++
    public String  ceiling;            // float 0-no ceiling
    public int     ceiling_type;       // 0-unit, 1-price
    ///public int     cal_interval;
    public String  note;

    symantec.itools.db.pro.RelationView informix_tblServices = null;

    public String[] ChargeTypeTxt;
    public int[] ChargeTypeInt;

    public DServices()
    {
        queryChargeType();
        init();
    }

    protected void init()
    {
        srvc_id = "";
        descr = "";
        var_charge_type = -1;
        ///recurrent = false;
        cal_interval = 0;
        price_waived = false;
        unit_price = ""; //?
        unit_block = "";
        unit_prorated = false;
        base_rate = "";
        base_type = 0;
        base_usage = 0;
        ceiling = "";
        ceiling_type = 0;
        cal_interval = 0; //?
        note = "";
    }

    protected void openView()
    {
        queryService("");
    }

    protected boolean queryChargeType()
    {
		boolean retv = false;
		try{
		    String sql = "SELECT * FROM informix.tblbillingrectype ";
		    symantec.itools.db.pro.Request informix_tblServicesRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblServicesRequest.setSQL(sql);
		    informix_tblServicesRequest.setOptimisticConcurrency("All");
		    informix_tblServicesRequest.setInitialRecordPosition("First");
		    informix_tblServices = new symantec.itools.db.pro.RelationView(informix_tblServicesRequest);
		    informix_tblServices.setName("informix_tblServices");
		    Vector chargeTxtArray = new Vector();
		    Vector chargeIntArray = new Vector();
		    if(informix_tblServices.first()){
		        String str = FUMs.getString(informix_tblServices,"record_descr");
		        int type = informix_tblServices.getInt("record_type");
		        if(str == null || str.trim().equals("")) str = "Type"+String.valueOf(type);
		        chargeTxtArray.addElement(str);
		        chargeIntArray.addElement(new Integer(type));
		        retv = true;
		        while(informix_tblServices.next()){
		            str = FUMs.getString(informix_tblServices,"record_descr");
		            type = informix_tblServices.getInt("record_type");
		            if(str == null || str.trim().equals("")) str = "Type"+String.valueOf(type);
		            chargeTxtArray.addElement(str);
		            chargeIntArray.addElement(new Integer(type));
		        }
            }
            int size = chargeIntArray.size();
            if(size > 0){
                ChargeTypeInt = new int[size];
                ChargeTypeTxt = new String[size];
                chargeTxtArray.copyInto(ChargeTypeTxt);
                for(int i = 0 ; i < size ; i++){
                    ChargeTypeInt[i] = ((Integer)(chargeIntArray.elementAt(i))).intValue();
                }
            }
		}
		catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,e.getMessage()).show();
		}

		return retv;
    }

    protected boolean queryService(String service_id)
    {
		boolean retv = false;
		try{
		    String sql = "SELECT * FROM informix.tblservices ";
		    if(!service_id.equals("")){
		        sql += "Where srvc_id = '"+service_id+"'";
		    }
		    symantec.itools.db.pro.Request informix_tblServicesRequest = new symantec.itools.db.pro.Request(Password.ecs,Password.customer);
		    informix_tblServicesRequest.setSQL(sql);
		    informix_tblServicesRequest.setOptimisticConcurrency("All");
		    informix_tblServicesRequest.setInitialRecordPosition("First");
		    informix_tblServices = new symantec.itools.db.pro.RelationView(informix_tblServicesRequest);
		    informix_tblServices.setName("informix_tblServices");
		    if(informix_tblServices.first()){
		        retv = true;
            }
		}
		catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,e.getMessage()).show();
		}

		return retv;
    }

    protected void trim()
    {
        if(srvc_id != null){
            srvc_id = srvc_id.trim();
        }
        else srvc_id = "";

        if(descr != null){
            descr = descr.trim();
        }
        else descr = "";

        if(unit_price != null){
            unit_price = unit_price.trim();
        }
        else unit_price = "";

        if(unit_block != null){
            unit_block = unit_block.trim();
        }
        else unit_block = "";

        if(base_rate != null){
            base_rate = base_rate.trim();
        }
        else base_rate = "";

        if(ceiling != null){
            ceiling = ceiling.trim();
        }
        else ceiling = "";

        if(note != null){
            note = note.trim();
        }
        else note = "";
    }

    protected void setFloat(String field,String fnum) throws symjava.sql.SQLException
    {
        float fval = 0;
        if(fnum != null && fnum.length() > 0){
            try{
                fval = (Float.valueOf(fnum)).floatValue();
                informix_tblServices.setFloat(field,fval);
            }
            catch(NumberFormatException e){
                informix_tblServices.setNull(field,6);
            }
        }
        else{
            informix_tblServices.setNull(field,6);
        }
    }

    protected String getFloat(String field) throws symjava.sql.SQLException
    {
        String str;
        if(!informix_tblServices.isNull(field)){
            str = String.valueOf(informix_tblServices.getFloat(field));
        }
        else str = "";

        return str;
    }

    protected void setService(boolean bInsert) throws symjava.sql.SQLException
    {
        if(bInsert){
            FUMs.setString(informix_tblServices,"srvc_id",srvc_id);
            FUMs.setString(informix_tblServices,"descr",descr);
        }
        else{
            FUMs.setString(informix_tblServices,"descr","");
        }
        if(var_charge_type < 0){
            informix_tblServices.setNull("var_charge_type",4);
        }
        else{
            informix_tblServices.setInt("var_charge_type",ChargeTypeInt[var_charge_type]);
        }
        ///setBoolean("recurrent",recurrent);
        informix_tblServices.setInt("cal_interval",cal_interval);
        FUMs.setBoolean(informix_tblServices,"price_waived",price_waived);
        FUMs.setString(informix_tblServices,"unit_price",unit_price);
        setFloat("unit_block",unit_block);
        FUMs.setBoolean(informix_tblServices,"block_round_up",round_up);
        FUMs.setBoolean(informix_tblServices,"unit_prorated",unit_prorated);
        setFloat("base_rate",base_rate);
        informix_tblServices.setInt("base_type",base_type);
        informix_tblServices.setInt("base_usage",base_usage);
        setFloat("ceiling",ceiling);
        informix_tblServices.setInt("ceiling_type",ceiling_type);
        //?informix_tblServices.setInt("cal_interval",cal_interval);
        FUMs.setString(informix_tblServices,"note",note);
    }

    protected boolean update()
    {
        try{
            trim();
            if(srvc_id.equals("")){
                new ErrorMessageBox(ECS.ecs,"Service id is null").show();
                return false;
            }
            if(!queryService(srvc_id)){
                return insert();
            }

            setService(false);
            int pos = informix_tblServices.getCurrentRecordNumber();
            informix_tblServices.saveMultiView();
            informix_tblServices.goTo(pos);
            ///to overcome a unknown-reason bug
            FUMs.setString(informix_tblServices,"descr",descr);
            informix_tblServices.saveMultiView();
            informix_tblServices.goTo(pos);
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,e.getMessage()).show();
            return false;
        }
        return true;
    }

    protected boolean insert()
    {
        try{
            trim();
            if(srvc_id.equals("")){
                new ErrorMessageBox(ECS.ecs,"service id is null").show();
                return false;
            }
            if(queryService(srvc_id)){
                return update();
            }
            if(!informix_tblServices.getNewRecord()){
                new ErrorMessageBox(ECS.ecs,"Can't create new record").show();
                return false;
            }

            setService(true);

            int loc = informix_tblServices.getCurrentRecordNumber();
            informix_tblServices.saveMultiView();
            informix_tblServices.goTo(loc);
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,e.getMessage()).show();
            return false;
        }
        return true;
    }

    public boolean fetchData(String service_id)
    {
	    try{
	        ///get data from database
	        init();
	        if(!service_id.equals("")){
	            if(!queryService(service_id)) return false;
	        }

            srvc_id = FUMs.getString(informix_tblServices,"srvc_id");
            descr = FUMs.getString(informix_tblServices,"descr");
            if(ChargeTypeInt != null && !informix_tblServices.isNull("var_charge_type")){
                int type = informix_tblServices.getInt("var_charge_type");
                for(int i = 0 ; i < ChargeTypeInt.length ; i++){
                    if(type == ChargeTypeInt[i]){
                        var_charge_type = i;
                        break;
                    }
                }
            }
            ///recurrent = getBoolean("recurrent");
            cal_interval = informix_tblServices.getInt("cal_interval");
            price_waived = FUMs.getBoolean(informix_tblServices,"price_waived");
            unit_price = FUMs.getString(informix_tblServices,"unit_price"); //?
            unit_block = getFloat("unit_block");
            round_up = FUMs.getBoolean(informix_tblServices,"block_round_up");
            unit_prorated = FUMs.getBoolean(informix_tblServices,"unit_prorated");
            base_rate = getFloat("base_rate");
            base_type = informix_tblServices.getInt("base_type");
            base_usage = informix_tblServices.getInt("base_usage");
            ceiling = getFloat("ceiling");
            ceiling_type = informix_tblServices.getInt("ceiling_type");
            cal_interval = informix_tblServices.getInt("cal_interval"); //?
            note = FUMs.getString(informix_tblServices,"note");

            trim();
		}
		catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,e.getMessage()).show();
		    return false;
		}

		return true;
    }

    public boolean putData(boolean bInsert)
    {
        if(bInsert) return insert();
        else return update();
    }
    
    public boolean delData()
    {
        ///Request rq = null;
        ///String sql;
        try{
            ///sql = "DELETE FROM informix.tblservices WHERE srvc_id = '" + srvc_id + "' ";
            ///rq = FUMs.request();
            ///rq.setSQL(sql);
            ///rq.executeRequest();
            informix_tblServices.deleteRecord();
            informix_tblServices.saveMultiView();
            return true;
        }
        catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,e.getMessage()).show();
		    return false;
        }
    }
}
