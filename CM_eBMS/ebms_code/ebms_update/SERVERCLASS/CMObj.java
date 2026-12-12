/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm;
import java.lang.*;
import java.util.*;
import java.io.*;
import java.sql.ResultSet;
import javax.naming.*;
public class CMObj extends Object{

  
  
  
  /**操作成功*/
  public final int CM_OK			= 0;
  /**操作取消*/
  public final int CM_CANCEL		= -1;
  /**性别：男*/
  public final int CM_MALE			= 1;
  /**入库单生效标志*/
  public final int CM_Valid		= 0;
  /**入库单未生效标志*/
  public final int CM_InValid		= 1;  
  /**操作失败*/
  public final int CM_ERROR 		= -1;
  /**ID号为空*/
  public final int CM_IDEMPTY		= -2;
  /**数据没有找到*/
  public final int CM_DATANOTFOUND	= -3;
  /**查询错误*/
  public final int CM_SELECTERROR	= -4;
  /**入库对比数量错误*/
  public final int CM_QtyError	= -5;
  /**系统错误*/
  public final int CM_SYSERROR 		= -2;
  /**数据库错误*/
  public final int CM_DBERROR		= -3;
  /**操作成功*/
  public final int CM_SUCCESSFUL	= 0;
  /**操作不成功*/
  public final int CM_UNSUCCESSFUL	= -1;
  /**删除标志*/
  public final int CM_DELETED		= 1;
  /**非删除标志*/
  public final int CM_UNDELETED		= 0;
  /**成功标志*/
  public final int CM_YES			= 0;
  /**失败标志*/
  public final int CM_NO			= -1;
  /**正确标志*/
  public final int CM_TRUE			= 0;
  /**错误标志*/
  public final int CM_FALSE			= -1;
  /**数据库插入失败标志*/
  public final int CM_INSERTERROR = -6;
  /**数据库修改成功除标志*/
  public final int CM_UPDATEERROR = -7;
  /**适合所有情况*/
  public final int CM_FITALL=1;
  
  
  
  
  /**调试信息显示开关*/
  public static boolean DEBUG=false;
 
 
 
 
  /**端口号*/
  public static String ST_PortNumber = "t3://localhost:7001";
  /**连接池定义*/
  public static String ST_Poolname = "ebmsPool";
  
  public static String ST_Ctx="weblogic.jndi.WLInitialContextFactory";
  
  
  
  
  /**系统错误信息列表*/
  protected static Hashtable SYS_MSG = new Hashtable();
  
 
 
  /**数据连接对象*/
  protected static javax.sql.DataSource dataSource = null;
  
// Added by LiFuxiong on NOV 29, 2001  
  protected static javax.sql.DataSource whDataSource = null;
  


  /**字段名称*/
  protected static Vector SYS_FIELD = new Vector();
  
  
  
  
  /**
   *  用户信息
   */
  protected static Hashtable USER_INFO = new Hashtable();
  
  
  
  
  /**  系统参数*/
  protected static Hashtable SYS_PARA = new Hashtable();
  
 
 
 
  // Add at 2001.4.15 for ZhangGuiHua.
  protected static String REMOTE_IP = "__SET_AT_DEPLOY_IP__";
  protected static String LOCAL_IP = "__SET_AT_DEPLOY_IP__";
  
  
  
  
  
  
 /**
  
    描述: to print the message when Debug,(调试程序时的调试信息显示）<br> 
    @param         String
    @return        Void
    @author        Qinjunjun<br>
    @since         20001-3-30 16:00<br>
   **/
   private static FileWriter back_log ;
   static {
         try {
         java.text.SimpleDateFormat dateform = new java.text.SimpleDateFormat("yyyy-MM-dd");
         String log_day = dateform.format(new java.util.Date());
            back_log=new FileWriter("./logs/back" + log_day + ".log");
         }catch (Exception e) {e.printStackTrace();}
   }
	public static void CM_Log(String s){
		if (DEBUG){
		   try {
		      back_log.write(s+"\n");
		      back_log.flush();
		   }catch (Exception e) {e.printStackTrace();}
			//System.out.println(s);
		}
	}
	
	public CMObj(){}	




		
	 /**
    
    描述         : accounding to Error Code to gain the Error Message .(通过错误代码得到相应的错误信息）<br> 
    @param          : String;(输入的错误代码)<br>
    @return           : String;(返回相应的错误代码)<br>
    @author          : Hauquan.Chueng<br>
    Last Update Date : 20001-3-30 16:00<br>
   **/	
	public String CM_getSysMsg(String ST_Input){
		/*String ST_MsgMap [] = {
			"F1","Connect Error",
			"E1","系统错误",
			"E2","系统错误",
			"E3","数据库错误",
			"E4","编号不能为空",
			"E5","编号重复",
			"E7","Delete Error",
			"E8","Not Find Object",
			"E9","商品编号为空",
			"E10","编号长度不对"
			};
		for(int i = 0;i < 5; i+=2)
			if(ST_MsgMap[i] == ST_Input)
				return ST_MsgMap[i+1];
		*/
		Enumeration key_Enu = this.SYS_MSG.keys();
		while(key_Enu.hasMoreElements()){
		   String key = (String)key_Enu.nextElement();
		   if(key.equalsIgnoreCase(ST_Input))
		   {
		      return (String)SYS_MSG.get(key);
		   }
		   
		}
		String detail_new = dynamicMsg(ST_Input);
		   if(!detail_new.equals("-11")){
		      return detail_new;
		   }
		return "没有此错误信息";
	}
	
	
	
	
	
	
	/**
    
    描述　　         : 动态取出错信息
    @param        : String,(信息编号)<br>
    @return           : String,(出错信息)<br>
    @author           : Huaquan<br>
    
    @since  : 20001-3-30 16:00<br>
   **/
	private String dynamicMsg(String msg_id ) {
	     CMData dbObj = new CMData();

        try {
           if(dbObj.DBConnect()==CM_OK){
               String sql = " select " ;
               sql += " MSG_ID,MSG_DETAIL " ;
               
               sql += " from SYS_MSG ";
               sql += " where MSG_ID = '" + msg_id + "'";
               ResultSet res = dbObj.DBSelect(sql);
               if(res.next()){
                  String msg_detail = res.getString("MSG_DETAIL");
                  if(msg_detail==null)msg_detail = "";
                  SYS_MSG.put(msg_id,msg_detail);
                  return msg_detail;
               }
               res.close();
               
            dbObj.DBClose();
        }
     }catch(Exception e){}
     return "-11";
	}
	
	
	
	
	
	/**
	   描述：   根据参数名取得相应的参数值
      @param   String para_name -- 传入想要取值的参数名称
      @return　String -- 返回该参数的值
      @author　Huaquan.Chueng
      
      history : 
         1.Created by Huaquan.chueng
   */	
	public String getSys_Para(String ST_Input){
		
		Enumeration key_Enu = this.SYS_PARA.keys();
		while(key_Enu.hasMoreElements()){
		   String key = (String)key_Enu.nextElement();
		   if(key.equalsIgnoreCase(ST_Input))
		   {
		      return (String)SYS_PARA.get(key);
		   }
		}
		return "";
	}
	
	
	
	
	
	
 /**
    
    描述　　         : accounding to Function and  ColumnNo to gain ColumnName.( 通过模块名称和字段编号得到字段名称)<br> 
    @param        : String,(模块名称，字段编号)<br>
    @return           : String,(字段名称)<br>
    @author           : Qinjunjun<br>
    
    @since  : 20001-3-30 16:00<br>
   **/
	public String CM_getColumnName(String ST_FunctionName,
			String ST_ColumnCount){
		
	/*String[][] ST_ColumnMap = {{"EMPLOYEE","1","PERS_USERNAME"},
				{"EMPLOYEE","2","PERS_NAME"},
				{"EMPLOYEE","3","PERS_CODE"},
				{"EMPLOYEE","4","PERS_DEPART"},
				{"INDEPOTBILL","1","TRAN_DATE"},
				{"INDEPOTBILL","2","SUPPLY"},
				{"INDEPOTBILL","3","TRAN_SITE"},
				{"INDEPOTBILL","4","PERS_NAME"},
				{"EXCHANGE","1","TRAN_DATE"},
				{"EXCHANGE","2","TRANSITEIN"},
				{"EXCHANGE","3","TRANSITEOUT"},
				{"EXCHANGE","4","PERS_NAME"},
				{"SENDBACK","1","TRAN_DATE"},
				{"SENDBACK","2","SUPPLY"},
				{"SENDBACK","3","TRANSITE"},
				{"SENDBACK","4","PERS_NAME"},
				{"INCRDECR","1","TRAN_DATE"},
				{"INCRDECR","2","MODEL_CODE"},
				{"INCRDECR","3","TRANSITE"},
				{"INCRDECR","4","PERS_NAME"},
				{"TRANSSITE","1","STOR_ID"},
				{"TRANSSITE","2","STOR_NAME"},
				{"TRANSSITE","3","STOR_ATTR"},
				{"TRANSSITE","4","PERS_USERNAME"},
				{"SUPPLY","1","SUPPLY_ID"},
				{"SUPPLY","2","SUPPLY_NAME"},
				{"SUPPLY","3","SUPPLY_HUMAN"},
				{"SUPPLY","4","SUPPLY_TELE"},
				{"ANGENCY","1","AGENCY_SN"},     
				{"ANGENCY","2","AGENCY_NAME"},   
				{"ANGENCY","3","AGENCY_LINKMAN"},  
				{"ANGENCY","4","AGENCY_TELE"},
				{"PERSONALCUSTOMER","1","CUST_ID"},
				{"PERSONALCUSTOMER","2","CUST_NAME"},
				{"PERSONALCUSTOMER","3","CUST_TELE"},
				{"CUSTOMER","1","CUST_ID"},
				{"CUSTOMER","2","CUST_NAME"},
				{"STOCK_REC","1","STOC_NO"},
				{"STOCK_REC","2","SUPPLY_ID"},
				{"SALE_PLAN","1","SALE_PLAN_SN"},
				{"SALE_PLAN","2","SALE_PLAN_UNITPRICE"},
				{"CustAdviceBill","1","CUST_APPEAL_SN"},
				{"CustAdviceBill","2","CUST_APPEAL_NAME"}
				};
				*/
		String S="";
		
		for(int i = 0;i < SYS_FIELD.size(); i++){
			//CM_Log("========================a"+i);
			String []temp = (String[])SYS_FIELD.get(i);
			if(temp[0].equals(ST_FunctionName))
			{
				if(temp[1].equals(ST_ColumnCount))
				{
				 	S=temp[2];
				 	//CM_Log("map condition is:"+temp[2]);
				   return S;
				}
			}
			
		}
		String new_field = dynamicColName(ST_FunctionName,ST_ColumnCount);
			if(new_field == null) new_field = "";
			if(!new_field.equals("")){
			    return new_field;
			}
		return S;	
   }
   
   
   
   
   /**
    
    描述　　         : 动态取得字段名
    @param        : String,(模块名称，字段编号)<br>
    @return           : String,(字段名称)<br>
    @author           : Huaquan<br>
    
    @since  : 20001-3-30 16:00<br>
   **/
   private String dynamicColName(String ST_FunctionName,
			String ST_ColumnCount){
      CMData dbObj = new CMData();
     try{
         if(dbObj.DBConnect()==CM_OK){
            String sql = " select " ;
            sql += " FIELD_NAME " ;
            sql += " from MODULE_FIELD";
            sql += " where MODULE_NAME='" + ST_FunctionName + "'";
            sql += "  and FIELD_NO = " + ST_ColumnCount ;
            ResultSet res = dbObj.DBSelect(sql);
         
            if(res.next()){
            
               String [] temp = new String[3];
               String module_name = ST_FunctionName ;
               if(module_name==null)module_name= "";
               String field_no = ST_ColumnCount;
            
               String field_name = res.getString("FIELD_NAME");
               if(field_name==null)field_name="";
               temp[0] = module_name;
               temp[1] = field_no;
               temp[2] = field_name;
            
               SYS_FIELD.add(temp);
               res.close();
               return field_name;
            }
            
            

         }
     }catch(Exception e){}finally {
         dbObj.DBClose();
     }
     return "";
    }




		
	 /**
    
    描述:            to Trim the String(对字符串进行去空格操作）<br> 
    @param           String,(需要处理的字符串)<br>
    @return          String,(去掉空格以后的字符串)<br>
    @author          Qinjunjun<br>
    @since           20001-3-30 16:00<br>
   **/
	public static String CM_TrimStr(String strTrim){
        strTrim = (strTrim != null) ? strTrim.trim() : "" ;
        return strTrim;
  	}
  
	
	



	
	 /**
    
    描述：           to convert the String to SQL statement format(把字符串转换为符合SQL语句的格式)<br> 
    @param           String,(需要处理的字符串)<br>
    @param           String,(处理后符合SQL语言的字符串格式)<br>
    @author          Qinjunjun<br>
    @since           20001-3-30 16:00<br>
   **/
	public String CM_setSQLString(String ST_Input){
  	if(ST_Input == null)
  		return "NULL";
  	else
  		return "'" + ST_Input + "'";
  	} 
  
  
  
  
  
  
  /**
    Name             : CM_setSQLStringDate;<br>
    Function         : to convert the String to SQL statement format(把字符串转换为符合SQL语句的格式)<br> 
    Parameter        : String,(需要处理的字符串)<br>
    Return           : String,(处理后符合SQL语言日期格式的字符串)<br>
    Author           : Qinjunjun<br>
    Last Update Date : 20001-3-30 16:00<br>
   **/
   	public String CM_setSQLStringDate(String ST_Input){
  	if(ST_Input == null)
  		return "NULL";
  	else
  		return "TO_DATE('" + ST_Input + "','YYYY-MM-DD')";
  	} 
  
   	
   	
   	
   	
   	/**
    Name             : CM_setSQLString;<br>
    Function         : to convert the String to SQL statement format(把字符串转换为符合SQL语句的格式)<br> 
    Parameter        : Double,(需要处理的Double类型对象)<br>
    Return           : String,(处理后符合SQL语言的字符串格式)<br>
    Author           : Qinjunjun<br>
    Last Update Date : 20001-3-30 16:00<br>
   **/
   	public String CM_setSQLString(Double ST_Input){
  	if(ST_Input == null)
  		return "NULL";
  	else
  		return ST_Input.toString();
  	} 
  
  
  
  
  
  
  /**
    Name             : CM_setSQLString;<br>
    Function         : to convert the String to SQL statement format(把字符串转换为符合SQL语句的格式)<br> 
    Parameter        : Float,(需要处理的Float类型对象)<br>
    Return           : String,(处理后符合SQL语言的字符串格式)<br>
    Author           : Qinjunjun<br>
    Last Update Date : 20001-3-30 16:00<br>
   **/
  	public String CM_setSQLString(Float ST_Input){
  	if(ST_Input == null)
  		return "NULL";
  	else
  		return ST_Input.toString();
  	} 
  
  
  
  
  
  
  /**
    Name             : CM_setSQLString;<br>
    Function         : to convert the String to SQL statement format(把字符串转换为符合SQL语句的格式)<br> 
    Parameter        : Integer,(需要处理的Integer类型对象)<br>
    Return           : String,(处理后符合SQL语言的字符串格式)<br>
    Author           : Qinjunjun<br>
    Last Update Date : 20001-3-30 16:00<br>
   **/
  	public String CM_setSQLString(Integer ST_Input){
  	if(ST_Input == null)
  		return "NULL";
  	else
  		return ST_Input.toString();
  	} 
  
  	
  	
  	
  	
  	
  	/**
    Name             : CM_setSQLString;<br>
    Function         : to convert the String to SQL statement format(把字符串转换为符合SQL语句的格式)<br> 
    Parameter        : Long,(需要处理的Long类型对象)<br>
    Return           : String,(处理后符合SQL语言的字符串格式)<br>
    Author           : Qinjunjun<br>
    Last Update Date : 20001-3-30 16:00<br>
   **/
  	public String CM_setSQLString(Long L_Input){
  	if(L_Input == null)
  		return "NULL";
  	else
  		return L_Input.toString();
  	}
   
   
   
   
   
   
  	/**
    Name             : CM_setSQLString;<br>
    Function         : to convert the String to SQL statement format(把字符串转换为符合SQL语句的格式)<br> 
    Parameter        : Boolean,(需要处理的Boolean类型对象)<br>
    Return           : String,(处理后符合SQL语言的字符串格式)<br>
    Author           : Qinjunjun<br>
    Last Update Date : 20001-3-30 16:00<br>
   **/
  	public String CM_setSQLString(Boolean B_Input){
  	if(B_Input == null)
  		return "NULL";
  	else
  		return B_Input.toString();
  	}
 
 
 
  	
  	/**
    Name             : subStringFromEnd(String ST_Input,int i_EndIndex);<br>
    Function         : 截取字符串<br> 
    Parameter        : 输入字符串,截取末尾多少位
    Author           : WangYue<br>
   **/
		public String subStringFromEnd(String ST_Input,int i_EndIndex)
		 {
		  if(ST_Input == null ) return null;
		  int i_Len = ST_Input.length();
		  if(i_Len < i_EndIndex) return ST_Input;
		  return ST_Input.substring(i_Len - i_EndIndex );
		 }




  	/**
    Name             : subStringFromEnd(String ST_Input,int i_EndIndex);<br>
    Function         : 字符串补0<br> 
    Parameter        : 
    Author           : WangYue<br>
   **/
		public String StringFull(String ST_Input,int i_StrLen,String ST_Rechar)
		 {
		  if(ST_Input == null ) return null;
      int i_Len = i_StrLen - ST_Input.length();
      for (int i=0;i<i_Len;i++){
      	 ST_Input = ST_Rechar+ST_Input;
      }
		  return ST_Input;
		 }
 
 
 
 
 	
  /**
    Name             : CM_DatetoString;<br>
    Function         : to convert the Date to String(把日期转换为相应的字符串格式)<br> 
    Parameter        : Date,(需要处理的Date类型对象);int,(转换格式的类型标志)<br>
    Return           : String,(相应的日期格式)<br>
    Author           : Qinjunjun<br>
    Last Update Date : 20001-3-30 16:00<br>
   **/	
  	public String CM_DatetoString(Date dateValue,int flag)
	{
		dateValue= new Date(dateValue.getTime());
		String str = "", S_Date = "";
		String S_Year, S_Month, S_Day, S_Hour, S_Minute, S_Second;
		S_Date = dateValue.toGMTString();
		int epos;
		epos = S_Date.indexOf(' ');
		S_Day = S_Date.substring(0, epos);
		if(S_Day.length()<2)
		{
			S_Day = "0" + S_Day;
		}
		S_Date = S_Date.substring(epos+1, S_Date.length());
		epos = S_Date.indexOf(' ');
		S_Month = S_Date.substring(0, epos);
		S_Date = S_Date.substring(epos+1, S_Date.length());
		epos = S_Date.indexOf(' ');
		S_Year = S_Date.substring(0, epos);
		S_Date = S_Date.substring(epos+1, S_Date.length());
		epos = S_Date.indexOf(' ');
		S_Hour = S_Date.substring(0, 2);
		S_Minute	= S_Date.substring(3, 5);
		S_Second	= S_Date.substring(6, 8);
		if(S_Month.toLowerCase().equals("jan"))	 {S_Month = "01";}
		else if(S_Month.toLowerCase().equals("feb")){S_Month = "02";}
		else if(S_Month.toLowerCase().equals("mar")){S_Month = "03";}
		else if(S_Month.toLowerCase().equals("apr")){S_Month = "04";}
		else if(S_Month.toLowerCase().equals("may")){S_Month = "05";}
		else if(S_Month.toLowerCase().equals("jun")){S_Month = "06";}
		else if(S_Month.toLowerCase().equals("jul")){S_Month = "07";}
		else if(S_Month.toLowerCase().equals("aug")){S_Month = "08";}
		else if(S_Month.toLowerCase().equals("sep")){S_Month = "09";}
		else if(S_Month.toLowerCase().equals("oct")){S_Month = "10";}
		else if(S_Month.toLowerCase().equals("nov")){S_Month = "11";}
		else if(S_Month.toLowerCase().equals("dec")){S_Month = "12";}
		switch(flag)
		{
			case 0:
				str = S_Year + "-" + S_Month + "-" + S_Day + " " + S_Hour + ":" + S_Minute + ":" + S_Second;
				break;
			case 1:
				str = S_Year;
				break;
			case 2:
				str = S_Month;
				break;
			case 3:
				str = S_Day;
				break;
			case 4:
				str = S_Hour;
				break;
			case 5:
				str = S_Minute;
				break;
			case 6:
				str = S_Second;
				break;
			case 7:
				str = S_Year + S_Month + S_Day + S_Hour + S_Minute + S_Second;
				break;
			case 8:
				str = S_Year + S_Month + S_Day;
				break;
			case 9:
				str = S_Year + "-" + S_Month + "-" + S_Day;
				break;
			case 10:
				str = S_Hour + S_Minute + S_Second;
				break;
			case 11:
				str = S_Hour + ":" + S_Minute + ":" + S_Second;
				break;
			case 12:
				str = S_Year.substring(2) + "." + S_Month + "." + S_Day + "/" + S_Hour + ":" + S_Minute + ":" + S_Second;
				break;
			default:
				str = S_Year + "-" + S_Month + "-" + S_Day + " " + S_Hour + ":" + S_Minute + ":" + S_Second;
		}
		return str;

	}  




/**
  Name             : CM_OpenFile<br>
  Function         : 得到一个文件的句柄<br> 
  Parameter        : File Name <br>
  Return           : RandomAccessFile<br>
  									 Null :Error<br>
  Author           : Qinjunjun<br>
  Last Update Date : 20001-3-30 16:00<br>
**/
	
	
	public RandomAccessFile CM_OpenFile(String ST_FileName)
	{
		RandomAccessFile raf;	
		File F_file;
		F_file = new File(ST_FileName);
    if (!F_file.isFile())
    	return null; 
		try {
			
			raf = new RandomAccessFile(F_file, "r");
		}
    catch (java.io.IOException e)
    {
      System.out.println("Config`1 file read error: " + e.getMessage());
      return null;
    }
		return raf;
	}
	
	
	
	
	
	
	
	
	public String CM_getConfigString(RandomAccessFile raf,String ST_Item)
	{
		String ST_Result;
		String ST_line;
		String ST_LowerItem;
		ST_LowerItem = ST_Item.toLowerCase();
		try
    {
    	int i_EPos;
      String ST_Pname;
      raf.seek(0);

      while (raf.getFilePointer() < raf.length())
      {
      	ST_line = Trim(raf.readLine());
      	
        i_EPos = ST_line.indexOf("=");
        if (i_EPos <= 0)
        		continue;
        ST_Result = Trim(ST_line.substring((i_EPos + 1), ST_line.length())); 
        ST_Pname  = Trim(ST_line.substring(0, i_EPos)).toLowerCase();
        if (ST_Pname.equals(ST_LowerItem))
        		return ST_Result;
		 	}
    }
    catch (java.io.IOException e)
    {
     	 
       System.out.println("Ini file read error: " + e.getMessage());
       return null;
    }
    return "";
	}
	
	
	
	

  	public static String Trim(String str)
  	{
      str = (str != null) ? str.trim() : "" ;
      return str;
  	}
  
  
  
}

 