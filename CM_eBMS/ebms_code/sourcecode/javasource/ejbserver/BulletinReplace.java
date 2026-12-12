/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm.ebms.cmc.share;

/**
 * Function：      	公共字符串处理
 * Parameter:       无
 * Origina Author:  章桂华
 * Origina Date:    2002/1/5
 * Update Author:   章桂华
 * Update Date:     2002/7/23
 * Return Value：   无
 * Remark：					无
 **/

import server.cm.*;
import server.cm.ebms.cmc.*;
import java.io.Serializable;
import java.util.*;

public final class BulletinReplace extends CMCProObj implements Serializable{

	public static String BulletinRepPos(String strContent){
		int i=0,count1=0;
		String[] strSplit1={
							"&",
							"<",
							">",
							"\r\n",
							" ",
							"''",
							"\""
							};
	
		String[] strRepSplit1={
							"&amp;",
							"&lt;",
							"&gt;",
							"<br>",
							"&nbsp;",
							"&apos;",
							"&quot;"
							};
	
	  String strDisplayContent = strContent;
		StringSplit StringSplit_Tmp1 = new StringSplit();
		for (count1=0;count1<strSplit1.length;count1++){
			StringSplit_Tmp1.ResetString(strDisplayContent,strRepSplit1[count1]);
			String[] strArray1 = StringSplit_Tmp1.toArray();
			strDisplayContent = "";
			for (i=0;i<strArray1.length;i++) strDisplayContent+=strArray1[i]+strSplit1[count1];
			if (strArray1.length>0) strDisplayContent=strDisplayContent.substring(0,strDisplayContent.length()-strSplit1[count1].length());
			//System.out.println("strArray1.length is:"+strArray1.length+" strDisplayContent is:"+strDisplayContent);
			}
		return strDisplayContent;
		}

	public static String BulletinRepRev(String strContent){
		int i=0,count1=0;
		String[] strSplit1={
							"\"",
							"''",
							" ",
							"\r\n",
							">",
							"<",
							"&"
							};
	
		String[] strRepSplit1={
							"&quot;",
							"&apos;",
							"&nbsp;",
							"<br>",
							"&gt;",
							"&lt;",
							"&amp;",
							};
	
	  String strDisplayContent = strContent;
		StringSplit StringSplit_Tmp1 = new StringSplit();
		for (count1=0;count1<strRepSplit1.length;count1++){
			StringSplit_Tmp1.ResetString(strDisplayContent,strSplit1[count1]);
			String[] strArray1 = StringSplit_Tmp1.toArray();
			strDisplayContent = "";
			for (i=0;i<strArray1.length;i++) strDisplayContent+=strArray1[i]+strRepSplit1[count1];
			if (strArray1.length>0) strDisplayContent=strDisplayContent.substring(0,strDisplayContent.length()-strRepSplit1[count1].length());
			}
		return strDisplayContent;
		}
	}