/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
package com.cm.mms;

public class ATTR_CODE
{
	public static final byte Attr_VSP_ID = 1;                //String
	public static final byte Attr_SMG_ID = 2;                //String
	public static final byte Attr_Src_Terminal_Id = 3;       //String
	public static final byte Attr_Dest_Terminal_Id = 5;      //String
	public static final byte Attr_Service_Id  = 6;           //String
	public static final byte Attr_Fee_User_Type = 7;         //Octet
	public static final byte Attr_Fee_Type  = 8;             //String
	public static final byte Attr_Fee_Code  = 9;             //String
	public static final byte Attr_Fee_Terminal_Id = 10;      //String
	public static final byte Attr_Priority  = 11;            //Octet
	public static final byte Attr_Data_Type  = 12;           //Octet
	public static final byte Attr_Data_Encode  = 13;         //Octet
	public static final byte Attr_Registered_delivery = 14;  //Octet
	public static final byte Attr_Message_State = 15;        //Integer
	public static final byte Attr_Valid_Time  = 16;          //Time
	public static final byte Attr_Schedule_Time = 17;        //Time
	public static final byte Attr_Done_Time  = 18;           //Time
	public static final byte Attr_Submit_Time  = 19;         //Time
	public static final byte Attr_Content   = 20;            //Octets
	public static final byte Attr_Error_Code = 21;           //Integer
	public static final byte Attr_Reply_Message = 22;        //String
	public static final byte Attr_Mobile_Vendor  = 23;       //Octet
	public static final byte Attr_GW_Message_Id = 24;         //Integer
	public static final byte Attr_Mobile_Model  = 26;         //Octet
	public static final byte Attr_MOT_Flag = 27;               //Octet for SGIP.
	public static final byte Attr_Fixed_Message_Style = 28;   //Octet for fixed
	public static final byte Attr_Fixed_Subscribe_Type = 29;  //Octet for fixed
	public static final byte Attr_Fixed_Request_Method = 30;   //Octet for fixed
	public static final byte Attr_Fixed_Area_Code = 31;        //Octet for fixed
   public static final byte Attr_Fixed_Operation_Code = 32;   //Integer for fixed
   public static final byte Attr_Fixed_Top_Fee = 33;           //String for fixed
   public static final byte Attr_Display_Flag = 34;            //Octet 在手机上直接显示短信
   public static final byte Attr_TP_PID =35;                                     //Octet Ring/Photo
   public static final byte Attr_TP_UDHI = 36;                             //Octet Ring/Photo
   public static final byte Attr_MMS_Id = 40;      //String for MMS

	public static String getAttributeName(byte code)
	{
		int codeValue = (int)(new Byte(code).intValue());
		switch(codeValue){
			case  Attr_VSP_ID:
				return "Attr_VSP_ID";
			case  Attr_SMG_ID:
				return "Attr_SMG_ID";
			case  Attr_Src_Terminal_Id:
				return "Attr_Src_Terminal_Id";
			case  Attr_Dest_Terminal_Id:
				return "Attr_Dest_Terminal_Id";
			case  Attr_Service_Id:
				return "Attr_Service_Id";
			case  Attr_Fee_User_Type:
				return "Attr_Fee_User_Type";
			case  Attr_Fee_Type:
				return "Attr_Fee_Type";
			case  Attr_Fee_Code:
				return "Attr_Fee_Code";
			case  Attr_Fee_Terminal_Id:
				return "Attr_Fee_Terminal_Id";
			case  Attr_Priority:
				return "Attr_Priority";
			case  Attr_Data_Type:
				return "Attr_Data_Type";
			case  Attr_Data_Encode:
				return "Attr_Data_Encode:";
			case  Attr_Registered_delivery:
				return "Attr_Registered_delivery:";
			case  Attr_Message_State:
				return "Attr_Message_State";
			case  Attr_Valid_Time:
				return "Attr_Valid_Time";
			case  Attr_Schedule_Time:
				return "Attr_Schedule_Time";
			case  Attr_Done_Time:
				return "Attr_Done_Time";
			case  Attr_Submit_Time:
				return "Attr_Submit_Time";
			case  Attr_Content:
				return "Attr_Content";
			case  Attr_Error_Code:
				return "Attr_Error_Code";
			case  Attr_Reply_Message:
				return "Attr_Reply_Message";
			case  Attr_Mobile_Vendor:
				return "Attr_Mobile_Vendor";
			case  Attr_GW_Message_Id:
				return "Attr_GW_Message_Id";
			case  Attr_Mobile_Model:
				return "Attr_Mobile_Model";
			case  Attr_MOT_Flag:
				return "Attr_MOT_Flag";
			case  Attr_Display_Flag:
				return "Attr_Display_Flag";
			case Attr_MMS_Id:
				return "Attr_MMS_Id";
			default:
				return "NOT THIS ATTR_NAME";
		}
	}
}
