/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.business.domain.customer;
import cm.util.*;
import java.util.*;
import cm.mbss.util.*;
import cm.debug.*;
import java.sql.*;
import cm.exception.*;

import java.math.BigDecimal;

public class GsmServiceDAO{
    public GsmServiceDAO(){}

    public Resultobj updatePasswd(String service_no,String password) throws cm.exception.CMException
    {
      Resultobj result = new Resultobj();
      CMData dbobj = new CMData();
      Debugger.enter(this, "update password" ) ;
      try {
          String sql = "update gsm_cust ";
          sql += " set password = " + Tools.CM_setSQLString(password);
          sql += " where service_no = " + Tools.CM_setSQLString(service_no);

          Debugger.write("sql : " + sql);
          dbobj.DBConnect();
          dbobj.DBExecute(sql);
          result.setStatus(CM_Key.CM_OK);

      }catch(Exception e){
          //e.printStackTrace();
          Debugger.write(e, e.getMessage());
          throw new cm.exception.CMException(-1,e.getMessage(),e);
      }finally{
          dbobj.DBClose();
          Debugger.exit(this);
      }
      return result;

    }


    public Resultobj getPasswd(String service_no) throws cm.exception.CMException
    {
      Resultobj result = new Resultobj();
      CMData dbobj = new CMData();
      Debugger.enter(this, "get password" ) ;
      try {
          String sql = "select password from gsm_cust ";
          sql += " where service_no = " + Tools.CM_setSQLString(service_no);

          Debugger.write("sql : " + sql);
          dbobj.DBConnect();
          result = dbobj.DBSelect(sql,1);
            if(result.getStatus() != CM_Key.CM_OK)
               throw new CMException(-1);
            if(result.getRows() < 2)
              {
                throw new CMException(200);
              }
            result.setStatus(CM_Key.CM_OK);

      }catch(Exception e){
          //e.printStackTrace();
          Debugger.write(e, e.getMessage());
          if(e instanceof cm.exception.CMException){
            throw (CMException)e;
          }else{
              throw new cm.exception.CMException(-1,e.getMessage(),e);
          }

      }finally{
          dbobj.DBClose();
          Debugger.exit(this);
      }
      return result;

    }


    /**
    */


}