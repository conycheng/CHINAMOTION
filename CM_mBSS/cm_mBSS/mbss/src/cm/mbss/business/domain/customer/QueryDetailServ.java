/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
//Source file: D:\\workproject\\mBSS\\src\\cm\\mbss\\business\\domain\\customer\\QueryDetailServ.java

package cm.mbss.business.domain.customer;

import cm.ejb.controller.action.EJBActionSupport;
import cm.ejb.controller.action.*;
import cm.exception.*;
import cm.util.*;
import cm.ejb.controller.*;
import cm.web.controller.event.*;
import java.util.*;
import cm.mbss.util.*;
import cm.debug.*;
import cm.mbss.business.domain.account.*;

/**
 */
public class QueryDetailServ extends EJBActionSupport
{

   public QueryDetailServ()
   {
   }

   /**
    @roseuid 3DF82C2F03C3
    * 根据客户服务号码返回客户的客户资料
    */
/*   public Resultobj getCustomerInfo(String service_no) throws CMException
   {
        Resultobj result = new Resultobj();
    //    CustomerObj customer = new CustomerObj(service_no);
    //    customer.getDetail();
        Due due = new Due();
        String []head = new String[3];
 //       head[0]=due.cust_name;
        head[1]=due.getDebit_date().toString();
        head[2]=due.getAmount().toString();
        result.add(0, head);

        Resultobj service = new Resultobj();
        String []row_1 = {"GSM服务","2002-10-10"};
        service.add(row_1);
        String []row_2 = {"CDMA服务","2002-10-10"};
        service.add(row_2);
        service.setStatus(CM_Key.CM_OK);
        service.setRows(2);
        result.add(1,service);

        Resultobj feeDetail = new Resultobj();
 //       Vector v_detail = due.theDueDetail;
 //       int v_size = v_detail.size();
//        for(int i = 0 ; i<v_size;i++) {
            DueDetail aDetail = (DueDetail)v_detail.get(i);
            //feeDetail.put(aDetail.fee_item, aDetail.fee_amount);
            String[] row_11 = new String[2];
      //      row_11[0]=aDetail.fee_item;
      //      row_11[1]=aDetail.fee_amount.toString();
            feeDetail.add(row_11);
        }
        feeDetail.setRows(v_size);
        feeDetail.setStatus(CM_Key.CM_OK);

        result.add(2,feeDetail);
        result.setStatus(CM_Key.CM_OK);

        return result;
   }

   /**
    @roseuid 3DF82C2F03C4
    */
   public void getServicePackInfo()
   {
   }

   /**
    @roseuid 3DF82C2F03C5
    */
   public void getServiceInfo()
   {
   }

   /**
    @roseuid 3DF82C2F03C6
    */
   public void getFee()
   {
   }
}
