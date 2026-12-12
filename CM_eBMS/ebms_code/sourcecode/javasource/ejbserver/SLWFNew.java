/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm.ebms.cmc.share;
/**
 * Function：      	
 * Parameter:       无
 * Origina Author:  刘文锋
 * Origina Date:    2001/5/21
 * Update Author:   刘文锋
 * Update Date:     2001/5/21
 * Return Value：   无
 * Remark：					无
 **/

import server.cm.ebms.cmc.share.*;
import server.cm.*;


import java.util.*;
import java.net.*;
import java.io.*;
import java.io.Serializable;

public class SLWFNew  extends CMCProObj implements Serializable{
	public SLWFNew(){   }
	//null str to long
	public static Long nS2L(String ST_str){
		  String ST_tmp = new String("0");
		  Long   v_return;
		  if (ST_str==null) { ST_tmp = new String("0"); }
	    else {	  
					if (ST_str.equals("")) {  ST_tmp = new String("0"); }
					else {
		  						ST_tmp = ST_str;			
		  		}				
		  }						
			v_return = new Long(ST_tmp);
			return v_return;
	}	

	public static Float nS2F(String ST_str){
		  String ST_tmp = new String("0.0");
		  Float   v_return;
		  if (ST_str==null) { ST_tmp = new String("0.0"); }
	    else {	  
					if (ST_str.equals("")) {  ST_tmp = new String("0.0"); }
					else {
		  						ST_tmp = ST_str;			
		  		}				
		  }						
			v_return = new Float(ST_tmp);
			return v_return;
	}	
	
	public static Integer nS2I(String ST_str){
		  String ST_tmp = new String("0");
		  Integer   v_return;
		  if (ST_str==null) { ST_tmp = new String("0"); }
	    else {	  
					if (ST_str.equals("")) {  ST_tmp = new String("0"); }
					else {
		  						ST_tmp = ST_str;			
		  		}				
		  }						
		  v_return = new Integer(ST_tmp);
			return v_return;
	}		
	
	public static String nSpace(String ST_str){
		  String ST_tmp = new String(" ");
		  String   v_return;
		  if (ST_str==null) { ST_tmp = new String(" "); }
	    else {	  
					if (ST_str.equals("")) {  ST_tmp = new String(" "); }
					else {
		  						ST_tmp = ST_str;			
		  		}				
		  }						
			v_return = ST_tmp;
			return v_return;
	}			
	
	public static String nS2S(String ST_str){
		  String ST_tmp = new String("");
		  String v_return;
		  if (ST_str==null) { ST_tmp = new String(""); }
	    else {	  
		  						ST_tmp = ST_str;			
		  }						
			v_return = ST_tmp;
			return v_return;
	}				
}	