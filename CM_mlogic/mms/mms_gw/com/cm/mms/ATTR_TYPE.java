/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
package com.cm.mms;

public class ATTR_TYPE
{
	public static final int SMG_NODEF = 0;
	public static final int SMG_OCTET = 1;
	public static final int SMG_INTEGER = 2;
	public static final int SMG_SHORT = 3;
	public static final int SMG_TIME = 4;
	public static final int SMG_STRING = 5;
	public static final int SMG_OCTETS = 6;
	
	public static final int INTEGER_LEN = 4;
	public static final int OCTCT_LEN   = 1;
	public static final int SHORT_LEN   = 2;
	public static final int TIME_LEN    = 2;
	public static final int STRING_LEN  = 2;
	public static final int OCTETS_LEN  = 1;
	
	public static int getAttrType(byte code)
	{
    	if(code == ATTR_CODE.Attr_VSP_ID || 
			code == ATTR_CODE.Attr_VSP_ID ||               //String
			code == ATTR_CODE.Attr_SMG_ID ||               //String
			code == ATTR_CODE.Attr_Src_Terminal_Id ||      //String
			code == ATTR_CODE.Attr_Dest_Terminal_Id ||     //String
			code == ATTR_CODE.Attr_Service_Id ||           //String
			code == ATTR_CODE.Attr_Reply_Message ||        //String
			code == ATTR_CODE.Attr_Fee_Type ||             //String
			code == ATTR_CODE.Attr_Fee_Code ||             //String
			code == ATTR_CODE.Attr_Fee_Terminal_Id ||      //String
			code == ATTR_CODE.Attr_MMS_Id||					//String
			code == ATTR_CODE.Attr_Fixed_Top_Fee)
		{
				return SMG_STRING;
		}else if(code == ATTR_CODE.Attr_GW_Message_Id ||        //Integer    //Long indeed
			code == ATTR_CODE.Attr_Message_State ||      //Integer
			code == ATTR_CODE.Attr_Error_Code ||          //Integer  
			code == ATTR_CODE.Attr_Fixed_Operation_Code
			)
		{
			return SMG_INTEGER;				
		}else if(code == ATTR_CODE.Attr_Valid_Time ||           //Time      //("YYYYMMDDhhmmss")
			code == ATTR_CODE.Attr_Schedule_Time||        //Time
			code == ATTR_CODE.Attr_Done_Time||            //Time
			code == ATTR_CODE.Attr_Submit_Time          //Time
			)
		{
			return SMG_TIME;
		}else if(code == ATTR_CODE.Attr_Mobile_Vendor ||        //Octet       //8位字符
			code == ATTR_CODE.Attr_Fee_User_Type ||        //Octet
			code == ATTR_CODE.Attr_Priority ||             //Octet
			code == ATTR_CODE.Attr_Data_Type ||           //Octet
			code == ATTR_CODE.Attr_Data_Encode ||          //Octet
			code == ATTR_CODE.Attr_Registered_delivery ||  //Octet
			code == ATTR_CODE.Attr_Mobile_Model ||         //Octet
			code == ATTR_CODE.Attr_MOT_Flag ||             //Octet for SGIP
			code == ATTR_CODE.Attr_Display_Flag ||        //Octet
			code == ATTR_CODE.Attr_Fixed_Message_Style||   //Octet for fixed
			code == ATTR_CODE.Attr_Fixed_Subscribe_Type||  //Octet for fixed
			code == ATTR_CODE.Attr_Fixed_Request_Method||   //Octet for fixed
			code == ATTR_CODE.Attr_Fixed_Area_Code        //Octet for fixed
		)
		{
			return SMG_OCTET;			
		}else if(code == ATTR_CODE.Attr_Content)			//Octets     //不可见的n个8位字符
		{
			return SMG_OCTETS;    				
		}else{				
		    return SMG_NODEF;	
		}
	}
}
