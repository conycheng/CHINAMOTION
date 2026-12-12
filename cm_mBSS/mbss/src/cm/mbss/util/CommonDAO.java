/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.util;

/**
 * <p>Title: MBSS</p>
 * <p>Description: China Motion Telecom MBSS</p>
 * <p>Copyright: Copyright (c) 2002</p>
 * <p>Company: China Motion Telecom</p>
 * @author China Motion Telecom MBSS Team
 * @version 1.0
 */

import cm.util.*;
import cm.debug.*;
import cm.exception.*;
import java.sql.*;

public class CommonDAO
{

  public CommonDAO()
  {
  }

  /**
   * 得到客户兴趣的字典表
   * @return Resultobj
   * @throws CMException
   */
  public Resultobj getInteList() throws CMException
  {
    Resultobj result = new Resultobj();
    CMData dbobj = new CMData();
    String sql = "select * from intrest";
    Debugger.enter(this,"CommonDAO.getInteList()");
    Debugger.write("the sql is :'" + sql + "'");
    try
    {
      dbobj.DBConnect();
      result = dbobj.DBSelect(sql,1);
      result.setStatus(CM_Key.CM_OK);
    }
    catch(Exception e)
    {
      Debugger.write(e,e.getMessage());
      throw new CMException(-1,e.getMessage(),e);
    }
    finally
    {
      dbobj.DBClose();
    }
    Debugger.exit(this);
    return result;
  }

  /**
   * 得到城市的字典表
   * @return Resultobj
   * @throws CMException
   */
  public Resultobj getCityList() throws CMException
  {
    Resultobj result = new Resultobj();
    CMData dbobj = new CMData();
    String sql = "select city_id,city_name from city";
    Debugger.enter(this,"CommonDAO.getCityList()");
    Debugger.write("the sql is :'" + sql + "'");
    try
    {
      dbobj.DBConnect();
      result = dbobj.DBSelect(sql,1);
      result.setStatus(CM_Key.CM_OK);
    }
    catch(Exception e)
    {
      Debugger.write(e,e.getMessage());
      throw new CMException(-1,e.getMessage(),e);
    }
    finally
    {
      dbobj.DBClose();
    }
    Debugger.exit(this);
    return result;
  }

  /**
   * 得到服务的字典表
   * @return Resultobj
   * @throws CMException
   */
  public Resultobj getServiceList() throws CMException
  {
    Resultobj result = new Resultobj();
    CMData dbobj = new CMData();
    String sql = "select service_id,service_name from service";
    Debugger.enter(this,"CommonDAO.getServiceList()");
    Debugger.write("the sql is :'" + sql + "'");
    try
    {
      dbobj.DBConnect();
      result = dbobj.DBSelect(sql,1);
      result.setStatus(CM_Key.CM_OK);
    }
    catch(Exception e)
    {
      Debugger.write(e,e.getMessage());
      throw new CMException(-1,e.getMessage(),e);
    }
    finally
    {
      dbobj.DBClose();
    }
    Debugger.exit(this);
    return result;
  }

  /**
   * 得到付款方式的字典表
   * @return Resultobj
   * @throws CMException
   */
  public Resultobj getPayTypeList() throws CMException
  {
    Resultobj result = new Resultobj();
    CMData dbobj = new CMData();
    String sql = "select paytype_code,pay_name from pay_type";
    Debugger.enter(this,"CommonDAO.getPayTypeList()");
    Debugger.write("the sql is :'" + sql + "'");
    try
    {
      dbobj.DBConnect();
      result = dbobj.DBSelect(sql,1);
      result.setStatus(CM_Key.CM_OK);
    }
    catch(Exception e)
    {
      Debugger.write(e,e.getMessage());
      throw new CMException(-1,e.getMessage(),e);
    }
    finally
    {
      dbobj.DBClose();
    }
    Debugger.exit(this);
    return result;
  }

  /**
   * 得到服务包定义的字典表
   * @return Resultobj
   * @throws CMException
   */
  public Resultobj getServicePackList() throws CMException
  {
    Resultobj result = new Resultobj();
    CMData dbobj = new CMData();
    String sql = "select pack_id,pack_name,memo from service_pack";
    Debugger.enter(this,"CommonDAO.getServicePackList()");
    Debugger.write("the sql is :'" + sql + "'");
    try
    {
      dbobj.DBConnect();
      result = dbobj.DBSelect(sql,1);
      result.setStatus(CM_Key.CM_OK);
    }
    catch(Exception e)
    {
      Debugger.write(e,e.getMessage());
      throw new CMException(-1,e.getMessage(),e);
    }
    finally
    {
      dbobj.DBClose();
    }
    Debugger.exit(this);
    return result;
  }
  
  /**
   * 得到新生成的客户编号(cust_id)
   * @author: Walter
   * @time: 2002/12/24
   */
  public Resultobj getCustId() throws CMException
  {
     Resultobj result = new Resultobj();
     CMData dbobj = new CMData();
     String sql = "select 'CM'||lpad(seq_cust_id.nextval,8,0) cust_id from dual";
     Debugger.enter(this,"CommonDAO.getCustId()");
     Debugger.write("CommonDAO.getCustId(): sql is :'" + sql + "'");
     try
     {
       dbobj.DBConnect();
       result = dbobj.DBSelect(sql,1);
       result.setStatus(CM_Key.CM_OK);
     }
     catch(Exception e)
     {
       Debugger.write(e,e.getMessage());
       throw new CMException(-1,e.getMessage(),e);
     }
     finally
     {
       dbobj.DBClose();
     }
     Debugger.exit(this);
     return result;
  }
    
  
  public String getSequeByName(String name) throws CMException
  {
        CMData dbobj = new CMData();
        Debugger.enter(this, "getSequeByName " );
        //String returnStr = "";
        try {
            String sql = " select "+ name + ".nextval from dual ";
            dbobj.DBConnect();
            ResultSet res = dbobj.DBSelect(sql) ;
            if(res.next()){
                return res.getString(1);
            }else{
                throw new CMException(-1,"获取序列号失败！");
            }
            
        } catch (SQLException e) {
            Debugger.write(e," getSequeByName " ) ; 
            throw new CMException(-1,e.getMessage(),e);
        } finally {
            dbobj.DBClose();
            Debugger.exit(this) ;
        }
        //return returnStr ; 

  }
  public String getDateFromDB() throws CMException
  {
        CMData dbobj = new CMData();
        Debugger.enter(this, "getDateFromDB()" );
        //String returnStr = "";
        try {
            String sql = " select to_char(sysdate,'yyyy-mm-dd') today from dual ";
            dbobj.DBConnect();
            ResultSet res = dbobj.DBSelect(sql) ;
            if(res.next()){
                return res.getString(1);
            }else{
                throw new CMException(-1,"获取数据库日期失败！");
            }
            
        } catch (SQLException e) {
            Debugger.write(e," getDateFromDB() " ) ; 
            throw new CMException(-1,e.getMessage(),e);
        } finally {
            dbobj.DBClose();
            Debugger.exit(this) ;
        }
        //return returnStr ; 

  }
}