/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:\\workproject\\mBSS\\src\\cm\\mbss\\business\\domain\\customer\\GsmServiceObj.java

package cm.mbss.business.domain.customer;

import cm.util.*;
import cm.exception.*;
import cm.mbss.util.*;
/**
 */
public class GsmServiceObj extends AllServiceObj
{

   public GsmServiceObj()
   {
   }

   public String password;
   public String service_no;

   public void setPassword(String input){
     this.password = input;
   }
   public String getPassword(){
     return this.service_no;
   }

   public void setService_no(String input){
     this.service_no = input;
   }
   public String getService_no(){
     return this.service_no;
   }

   /**
    @roseuid 3DF82C2F036E
    */
   public void insert()
   {
   }

   /**
    @roseuid 3DF82C2F036F
    */
   public void update()
   {
   }

   /**
    @roseuid 3DF82C2F0370
    */
   public void delete()
   {
   }

   /**
    @roseuid 3DF82C2F0371
    */
   public void getDetail()
   {
   }

   /**
    @roseuid 3DF82C2F0372
    */
   public Resultobj changePassWord() throws CMException
   {
     Resultobj resultobj = new Resultobj();
     GsmServiceDAO daoobj = new GsmServiceDAO();
     resultobj = daoobj.updatePasswd(service_no,password);
     return resultobj;
   }


   public Resultobj getPassWord() throws CMException
   {
     Resultobj resultobj = new Resultobj();
     GsmServiceDAO daoobj = new GsmServiceDAO();
     resultobj = daoobj.getPasswd(service_no);
     return resultobj;
   }

   /**
    @roseuid 3DF82C2F0373
    */
   public void changeStatus()
   {
   }
}
