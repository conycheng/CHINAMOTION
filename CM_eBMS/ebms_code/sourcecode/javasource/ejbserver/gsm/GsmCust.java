package cm.ebms.cmc.cmctransobj;

import java.io.*;
import cm.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.*;
import java.util.*;
import cm.ebms.cmc.cmctransobj.*;

/**
	Description: an object of translate of GSM Business.
	@author Huaquan.Chen
	@since 2001-12-01
      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.     
*/
public class GsmCust  extends CMCTransObj 
		implements java.io.Serializable
{	
		public String Cust_id    ;                //客户编号，自用一个sequence                                                                     
		public String Gsm_no     ;                //电话号码                                                                                       
		public String Serial_no      ;            //机身序列号                                                                                     
		public String Sim_id      ;               //智能卡号                                                                                       
		public String Hold_card_id  ;             //持机证号                                                                                       
		public String Idd      = "N" ;                //是否有IDD                                                                                      
		public String Roaming  = "N" ;                //是否漫游                                                                                       
		public String Password   ;                //密码                                                                                           
		public String Status    = "A" ;                //A正常，S报停，M报失，L欠费半停，F强制半停，D实时半停，
		 			   																						//Q欠费全停，Z强制全停，P实时全停,V销户停机
		public String Join_date  ;                //开通日期                                                                                       
		public String User_name  ;                //用户姓名                                                                                       
		public String User_type  ;                //用户类型：P个人，C单位，V VIP客户                                                              
		public String Cust_type   ;               //客户类型：I公务机，N普通，对应gsm_cust_type表                                                  
		public String Location_type  ;            //区域类型：L本地，R国内，F境外 H → f02 香港                                                    
		public String Open_type    = "" ;         //入网类型：P购机，W自带机                                                                       
		public String Zipcode     ;               //邮编                                                                                           
		public String Address      ;              //通信地址                                                                                       
		public String Cert_no      ;              //身份证号                                                                                       
		public String Cert_add    ;               //身份证地址                                                                                     
		
		public String Tele      ;                 //联系电话                                                                                       
		public String Contactor   ;               //联系人                                                                                         
		public String Club_card_no ;              //俱乐部卡号见club_info                                                                        
		public String Guarantor     ;             //担保人                                                                                         
		public String Grt_cert_no   ;             //担保人身份证                                                                                   
		public String Grt_address    ;            //担保人联系地址                                                                                 
		public String Grt_tele       ;            //担保人联系电话                                                                                 
		public String Autopay_bank   ;            //托收银行                                                                                       
		public String Autopay_bank_account ;      //托收银行帐户                                                                                   
		public String Autopay_com  ;              //托收付款公司                                                                                   
		
		public String Autopay_code	;	   					//托收代码                                                                            
		public String Ensure_com_id ;             //保险公司                                                                                       
		public String Ensure_date ;               //保险有效期                                                                                     
		public String Open_opr   ;                //开户操作员                                                                                     
		public String Open_site  ;                //开户营业点                                                                                     
		public String Open_date  ;                //开户日期                                                                                       
		public String Modi_opr   ;                //最近修改操作员                                                                                 
		public String Modi_date   ;               //最近修改日期                                                                                   
		public String Limit_amount ;              //话费最高限额                                                                                   
		public String Balance      ;              //帐户余额                                                                                       
		
		public String Assure_amount ;             //话费保证金(高额话费)                                                                           
		public String Unuse_amount  ;             //未付款余额                                                                                     
		public String Ext_day     ;               //停止服务宽限天数                                                                               
		public String Stop_date    ;              //停机日期                                                                                       
		public String Call_display = "N"  ;            //是否显示主叫                                                                                   
		public String Call_confine = "N";              //是否呼出限制                                                                                   
		public String Call_forward = "N" ;             //是否呼叫转移                                                                                   
		public String Call_wait  = "N"  ;              //是否呼叫等待与保持                                                                             
		public String Call_three = "N"  ;              //是否三方通话                                                                                   
		public String Call_meeting = "N";              //是否会议电话                                                                                   
		
		public String Call_cal  = "N"   ;              //是否立即计费                                                                                   
		public String Call_date = "N"    ;             //是否数据通信                                                                                   
		public String Call_shortnews = "N";            //是否短消息业务                                                                                 
		public String Call_fax  = "N"  ;               //是否传真业务                                                                                   
		public String Call_voice = "N"  ;              //是否语音信箱                                                                                   
		public String Memo      ;                 //备注                                                                                           
		public String Autopay_flag = "N";              //托收标志                                                                                       
		public String Guarant_amount  = "0" ;           //开户担保金                                                                                     
		public String Vms_flag   = "N"  ;              //是否催费'Y'催费，'N'不催                                                                     
		public String Call_wap   = "N"  ;              //是否wap功能                                                                                    
		
		public String Call_broadcast= "N" ;            //是否掌上理财功能                                                                               
		public String Agreement_no  ;             //协议书号（广州）                                                                               
		public String Account_due_date  ;         //信用卡有效日期（广州） 





}