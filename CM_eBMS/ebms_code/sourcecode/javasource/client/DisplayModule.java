/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;
/**
 * Function：			 
 * Parameter:			无
 * Origina Author:	李富雄
 * Origina Date:		2001/3/24
 * Update Author:	刘文锋
 * Update Date:		2001/4/2
 * Return Value：	无
 * Remark：			无
 **/

import client.cm.ebms.cmc.share.*;
import client.cm.*;

import java.util.*;
import java.net.*;
import java.io.*;
import java.lang.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.JspWriter;

public class DisplayModule extends CMCFraObj implements Serializable{
//public class DisplayModule {
 	private boolean		b_valid = false;
 	private int				i_CurrentFirstLineRowNo=0;
 	private int				i_ColumnCount=0;
 	private int				i_RecordCount=0;
 	private int				i_MaxShowLineCount = 500;
 	private int				i_MAXCOLUMNCOUNT = 30;
 	private int				i_TableWidth = 520;
 	private int				i_SUCCESS = 0;
 	private int				i_FAILURE = -1;
 	private int				i_NOTDONE = -100;
 	private int				i_CHECKED = 1;
 	private int				i_UNCHECKED = 0;
 	private int           i_SHOWCHECK = 1;
 	private int           i_AUTOWIDTH = 1;
	private	Vector Vector_check  = new Vector();
	public	Vector header = new Vector();
 	public	Hashtable	records;
 	//Support Chinese "text/html;charset=gb2312"
 	//Replace PrintWriter with JspWriter 2001.5.10 by lwf
 	private JspWriter pw;

 	public DisplayModule() {};
 	
 	///////////////////////////////////////////////////////////////
 	// 带参数的构造方法
 	///////////////////////////////////////////////////////////////
 	public DisplayModule (Vector Vector_header, Hashtable records)
 	{
 		setRecords(records);
 		setHeader(Vector_header);
 	}	
	//add 2001.5.10 by lwf
 	public DisplayModule (Vector Vector_header, Hashtable records, JspWriter PW_out)
 	{
 		setRecords(records);
 		setHeader(Vector_header);
 		setJspWriter(PW_out);
 	}	
 	
 	///////////////////////////////////////////////////////////////
 	// 设置 JspWriter out 
 	///////////////////////////////////////////////////////////////
	public void setJspWriter(JspWriter PW_out) { this.pw = PW_out; }

 	///////////////////////////////////////////////////////////////
 	// 设置 header
 	///////////////////////////////////////////////////////////////
	public void setHeader(Vector header) { this.header = header; }
 	
 	///////////////////////////////////////////////////////////////////////
 	// 从外部得到Hashtable（数据源），并且设置有效标志b_valid
 	///////////////////////////////////////////////////////////////////////
 	public int setRecords(Hashtable ht_rec)
 	{
 		int i_ReturnValue =	i_NOTDONE;

 		if (ht_rec.isEmpty())
 		{
 			this.b_valid = false;
 			i_ReturnValue = i_FAILURE;
 		} 
 		
 		if (!ht_rec.isEmpty())
 		{
			this.records = new Hashtable();
			this.records = ht_rec;
			this.setColumnCount( this.records.size() ); 
			this.setRowCount( ((Vector)this.records.get(new Integer(0))).size() );
			
			this.setFirstLineRowNo(0);
			
 			for (int i=0;i<this.getRowCount();i++)
 			{
 				this.Vector_check.add(new Integer(i_UNCHECKED));
 			}	
 			
 			this.b_valid = true;
 			i_ReturnValue = i_SUCCESS;
 		}
 		
 		return 	i_ReturnValue;
 	}
 	
 	///////////////////////////////////////////////////////////////
 	// 析构方法
 	///////////////////////////////////////////////////////////////
 	
 	///////////////////////////////////////////////////////////////
 	// 取每页的显示记录数
 	///////////////////////////////////////////////////////////////
 	public int getShowCount() { return i_MaxShowLineCount; } 	
 	
 	///////////////////////////////////////////////////////////////
 	// 设置每页的显示记录数
 	///////////////////////////////////////////////////////////////
 	public void setShowCount(int count) { i_MaxShowLineCount=count; } 	 	
 	
 	///////////////////////////////////////////////////////////////
 	// 取页的显示CHECK否
 	///////////////////////////////////////////////////////////////
 	public int getShowCheck() { return i_SHOWCHECK; } 	
 	
 	///////////////////////////////////////////////////////////////
 	// 设置页的显示CHECK否
 	///////////////////////////////////////////////////////////////
 	public void setShowCheck(int ai_check) {  i_SHOWCHECK=ai_check; } 	 	
 	
 	///////////////////////////////////////////////////////////////
 	// 取页的显示AUTOWIDTH否
 	///////////////////////////////////////////////////////////////
 	public int getAutoWidth() { return  i_AUTOWIDTH; } 	
 	
 	///////////////////////////////////////////////////////////////
 	// 设置页的显示AUTOWIDTH否
 	///////////////////////////////////////////////////////////////
 	public void setAutoWidth(int ai_auto) {   i_AUTOWIDTH=ai_auto; } 	  	

 	///////////////////////////////////////////////////////////////
 	// 取当前显示第一行的行号
 	///////////////////////////////////////////////////////////////
 	public int getFirstLineRowNo()	{	return this.i_CurrentFirstLineRowNo; } 	 	
 	
 	
 	///////////////////////////////////////////////////////////////
 	// 设当前显示第一行的行号
 	///////////////////////////////////////////////////////////////
 	private void setFirstLineRowNo(int ai_num)
 	{
		if (ai_num<0) this.i_CurrentFirstLineRowNo=0;
		else this.i_CurrentFirstLineRowNo = ai_num;
 	}	

 	///////////////////////////////////////////////////////////////
 	// 取列数
 	///////////////////////////////////////////////////////////////
 	public int getColumnCount()	{	return this.i_ColumnCount; } 	
 	
 	///////////////////////////////////////////////////////////////
 	// 设列数
 	///////////////////////////////////////////////////////////////
 	private void setColumnCount(int ai_ColumnCount)
 	{
		if (ai_ColumnCount<0) this.i_ColumnCount=0;
		else this.i_ColumnCount=ai_ColumnCount;
 	}	
 	
 	///////////////////////////////////////////////////////////////
 	// 取记录数
 	///////////////////////////////////////////////////////////////
 	public int getRowCount()	{	return this.i_RecordCount; } 	
 	
 	///////////////////////////////////////////////////////////////
 	// 设记录列数
 	///////////////////////////////////////////////////////////////
 	private void setRowCount(int ai_RecordCount)
 	{
		if (ai_RecordCount<0) this.i_RecordCount=0;
		else this.i_RecordCount = ai_RecordCount;
 	}	
 	 	
 	///////////////////////////////////////////////////////////////
 	// 取记录数
 	///////////////////////////////////////////////////////////////
 	public int getTableWidth()	{	return this.i_TableWidth; } 	
 	
 	///////////////////////////////////////////////////////////////
 	// 设记录列数
 	///////////////////////////////////////////////////////////////
 	private void setTableWidth(int ai_TableWidth)
 	{
		if (ai_TableWidth<20) this.i_TableWidth=20;
		else this.i_TableWidth = ai_TableWidth;
 	}
 	 	
 	///////////////////////////////////////////////////////////////
 	// 判断HashTable是否有效
 	///////////////////////////////////////////////////////////////
 	public boolean isValid()
 	{
 		return this.b_valid;
 	}
 	
 	///////////////////////////////////////////////////////////////
 	// 设标志
 	///////////////////////////////////////////////////////////////
 	public void setCheck(int iLineNo, int check)
 	{
 		int iRecNo = (iLineNo<0)? 0 : iLineNo;
 		iRecNo = this.getFirstLineRowNo() + iRecNo - 1 ;
 		iRecNo = (iRecNo>this.getRowCount())? this.getRowCount() : iRecNo;
 		int iCheck = check % 2; 	
 	
 		Vector_check.insertElementAt(new Integer(iCheck), iRecNo);
 		Vector_check.removeElementAt(iRecNo+1); 		
// 		Vector_check.remove(iRecNo+1); 		
 	}	
 	
 	///////////////////////////////////////////////////////////////
 	// 取标志
 	///////////////////////////////////////////////////////////////
 	public int getCheck(int iLineNo)
 	{
 		int iRecNo = (iLineNo<0)? 0 : iLineNo;
 		iRecNo = this.getFirstLineRowNo() + iRecNo - 1 ;
 		iRecNo = (iRecNo>this.getRowCount())? this.getRowCount() : iRecNo;
		return ((Integer)Vector_check.elementAt(iRecNo)).intValue();
 	}	

 	///////////////////////////////////////////////////////////////
 	// 设当前页面标志
 	///////////////////////////////////////////////////////////////
 	public void setCheckAll(int check)
 	{
		int iRecNo = this.getFirstLineRowNo();
		int iShowCount = this.getShowRowCount(iRecNo);
 		int iCheck = check % 2; 		
		
		for (int i=1;i<=iShowCount;i++)
		{
			this.setCheck(i, iCheck);
		}	 		
 	}	
 	
 	public void SaveCheck(HttpServletResponse response, String sCheck)
{
 		if (sCheck==null || sCheck.length()<3)  return;

// 		if (sCheck==null )  return;
 		
 		String ST_StringSplit = "||";
 		StringSplit StringSplit_str = new StringSplit(sCheck, ST_StringSplit); 		
 		String[] strArray = StringSplit_str.toArray();
		String ST_Check = "";
		
		ST_Check = ( sCheck.endsWith(ST_StringSplit) )? sCheck.substring(0, sCheck.length()-2) : sCheck ;		
		
//		if (ST_)
		try 
		{
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			
		pw.println(ST_Check+"           ");
		pw.println("Vector_check.size()="+Vector_check.size());
		
		int i_FirstLine = this.getFirstLineRowNo();
		int i_CheckRowNo, i_selected;
		int i_ShowCount = this.getShowCount();
 		
//		for (int j=0;j<strArray.length;j++)
//		{
//			pw.println( (Integer.valueOf(strArray[j])).intValue() + " " );
//		}	
 			
	pw.println("i_ShowCount=" + i_ShowCount + "    ");

 		for (int i=0;i<i_ShowCount;i++)
 		{
	pw.println("strArray.length=" + strArray.length + "    ");

 			for (int j=0;j<strArray.length-1;j++)
 			{
				i_CheckRowNo = (Integer.valueOf(strArray[j])).intValue();
//	pw.println(i_CheckRowNo + " ");
				
				
				if (i==i_CheckRowNo) 
				{	
					this.setCheck(i+1, i_CHECKED);
					break;
				}
 				else 
 				{
					this.setCheck(i+1, i_UNCHECKED);
 					continue;
 				}
 				
	 		}	 		
	 	}	

		
/**
 			for (int j=0;j<strArray.length;j++)
 			{
				i_CheckRowNo = (Integer.valueOf(strArray[j])).intValue();
				this.setCheck(i_CheckRowNo+1, i_CHECKED);
	 		}
*/
 		}	
		catch (Exception e) 	{}

 	}	

	public void SaveCheck(String sCheck)	
 	{
 		if (sCheck==null || sCheck.length()<3)  return;

 		String ST_StringSplit = "||";
 		StringSplit StringSplit_str = new StringSplit(sCheck, ST_StringSplit); 		
 		String[] strArray = StringSplit_str.toArray();
		String ST_Check = "";
		
		ST_Check = ( sCheck.endsWith(ST_StringSplit) )? sCheck.substring(0, sCheck.length()-2) : sCheck ;		
		
		int i_FirstLine = this.getFirstLineRowNo();
		int i_CheckRowNo, i_selected;
		int i_ShowCount = this.getShowCount();
 		
 		for (int i=0;i<i_ShowCount;i++)
 		{
 			for (int j=0;j<strArray.length-1;j++)
 			{
				i_CheckRowNo = (Integer.valueOf(strArray[j])).intValue();
				
				if (i==i_CheckRowNo) 
				{	
					this.setCheck(i+1, i_CHECKED);
					break;
				}
 				else 
 				{
					this.setCheck(i+1, i_UNCHECKED);
 					continue;
 				} 				
	 		}	 		
	 	}	
 	}	
 	
 	///////////////////////////////////////////////////////////////
 	// 下一帖
 	///////////////////////////////////////////////////////////////
 	public int NextSection(HttpServletResponse response) 
 	{
 		int i_ReturnValue =	i_NOTDONE;
		
 		if (!this.isValid())  i_ReturnValue =	i_FAILURE;
 		
 		if (this.isValid())
 		{
 			int li_FirstLine = this.getFirstLineRowNo() +  i_MaxShowLineCount;
 			if (li_FirstLine>=this.getRowCount())  li_FirstLine = this.getFirstLineRowNo();

			this.setFirstLineRowNo(li_FirstLine);
			this.show(response, li_FirstLine, this.getShowRowCount(li_FirstLine) );		
 		}
 		
 		return 	i_ReturnValue;
 	}
 	
 	///////////////////////////////////////////////////////////////
 	// 上一帖
 	///////////////////////////////////////////////////////////////
 	public int PriorSection(HttpServletResponse response) 
 	{
 		int i_ReturnValue =	i_NOTDONE;

 		if (!this.isValid())  i_ReturnValue =	i_FAILURE;
 		
 		if (this.isValid())
 		{
 			int li_FirstLine = this.getFirstLineRowNo() -  i_MaxShowLineCount;
 			if (li_FirstLine<0)  li_FirstLine = 0;
 					
			this.setFirstLineRowNo(li_FirstLine);
			this.show(response, li_FirstLine, this.getShowRowCount(li_FirstLine) );		
 		}
 	
 		return 	i_ReturnValue;
 	}
 	
 	///////////////////////////////////////////////////////////////
 	// 第一帖
 	///////////////////////////////////////////////////////////////
 	public int FirstSection(HttpServletResponse response)
 	{
 		int i_ReturnValue =	i_NOTDONE;

 		if (!this.isValid())  i_ReturnValue =	i_FAILURE;
 		
 		if (this.isValid())
 		{
			this.setFirstLineRowNo(0);
			this.show(response, 0, this.getShowRowCount(0));
 		}
 	
 		return 	i_ReturnValue;
 	}
 	 	
 	///////////////////////////////////////////////////////////////
 	// 最后一帖
 	///////////////////////////////////////////////////////////////
 	public int LastSection(HttpServletResponse response) 
 	{
 		int i_ReturnValue =	i_NOTDONE;

 		if (!this.isValid())  i_ReturnValue =	i_FAILURE;
 		
 		if (this.isValid())
 		{
			int li_FirstLine = this.getRowCount()%i_MaxShowLineCount;
			if (li_FirstLine==0 ) li_FirstLine = i_MaxShowLineCount;
			li_FirstLine = this.getRowCount() - li_FirstLine;
			this.setFirstLineRowNo(li_FirstLine);
			this.show(response, li_FirstLine, this.getShowRowCount(li_FirstLine) );		
 		}
 	
 		return 	i_ReturnValue;
 	}
 	
 	///////////////////////////////////////////////////////////////
 	// 指定一个帖
 	///////////////////////////////////////////////////////////////
 	public int Section(HttpServletResponse response, int page)
 	{
 		int i_ReturnValue =	i_NOTDONE;
 	
 		if (!this.isValid())  i_ReturnValue =	i_FAILURE;
 		
 		if (this.isValid())
 		{
 			int li_FirstLine = (page-1)*i_MaxShowLineCount % this.getRowCount();
 			this.setFirstLineRowNo(li_FirstLine);
 			this.show(response, li_FirstLine, this.getShowRowCount(li_FirstLine) );	
 		}

 		return 	i_ReturnValue;
 	}
 	
 	///////////////////////////////////////////////////////////////
 	// 内部方法：截取要显示的记录，形成一个二维数组
 	///////////////////////////////////////////////////////////////
 	private int getShowRowCount(int i_CurrentRec)
 	{
		int i_ReturnRowCount;
		
		if (i_CurrentRec+i_MaxShowLineCount<this.getRowCount())   i_ReturnRowCount = i_MaxShowLineCount;
		else  i_ReturnRowCount = this.getRowCount() -  i_CurrentRec;

//		int li_col = this.getColumnCount();		
//		for (int i=0; i< i_ReturnRowCount; i++)
//		{
//			Vector Vector_row = (Vector)( this.records.get(new Integer(i+i_CurrentRec)) );
//			for (int j=0; j<li_col; j++)
//			{
//				rec[i][j] =(String)Vector_row.elementAt(j);
//			}	
//		}	
		
		return  i_ReturnRowCount;
 	}	
 	

	///////////////////////////////////////////////////////////////
 	// 显示数据
 	///////////////////////////////////////////////////////////////
	private void show(HttpServletResponse response, int StartRecNo, int ShowLineCount)
	{
		try 
		{
			String sCheckBox[] = {"unchecked", "checked"};
			String sBackgroundColor = "#FFFFFF";
			
			response.setContentType("text/html;charset=gb2312");
			////PrintWriter pw = response.getWriter();
			
			String sHtml = new String("");
			
			sHtml = "";
			sHtml += "<table width=" + Integer.toString(this.getTableWidth()) + " border=0 cellspacing=1 cellpadding=1 align=center bgcolor=#330099> ";
			sHtml += "<tr align=center>";
			
			if (i_SHOWCHECK == 1) {
				if ( i_AUTOWIDTH == 1) {
					sHtml += "<td width=20 bgcolor=" + sBackgroundColor + "></td>" ;
				} else {
					sHtml += "<td bgcolor=" + sBackgroundColor + "></td>" ;
				}	
			}	
			for (int i=0; i<header.size(); i++)
			{
				DisplayModuleParm h = new DisplayModuleParm();
				h = (DisplayModuleParm)header.elementAt(i);
				if ( i_AUTOWIDTH == 1) {
					sHtml += "<td  ";
				} else {
					sHtml += "<td width=" + Integer.toString(h.getWidth()) + " ";
				}		
				sHtml += "bgcolor=" + sBackgroundColor + " class=pt9> " + h.getCaption() + "</td>" ;
			}				
			sHtml += "</tr>";
			
			for (int i=0; i<ShowLineCount; i++)
			{
				sHtml += "<tr>";		

				if (i_SHOWCHECK == 1) {
					sHtml += "<td bgcolor=" + sBackgroundColor + ">";
					sHtml += "<input type=checkbox name=checkbox" + Integer.toString(i) + " value=" + Integer.toString(i);
					sHtml += " " + sCheckBox[((Integer)Vector_check.elementAt(StartRecNo+i)).intValue()%2];
					sHtml += " OnClick=sb_check() " + " >" ;
                 sHtml +=  "</td>";
            } 
            
			 for (int j=0; j<this.getColumnCount(); j++)
			{			
					sHtml += "<td bgcolor=" + sBackgroundColor + " class=pt9>";
					sHtml += (String)((Vector)records.get(new Integer(j))).elementAt(StartRecNo+i) + "</td>";
			}		                                              

				sHtml += "</tr>";
			}			

			sHtml += "</table>";			
			pw.println(sHtml);
			this.ShowHidden(response);
		}	
		catch (Exception e) 	{	System.out.println(e.toString());		}
		
	}	// the end of show


	public void ShowHead(HttpServletResponse response)
	{
		try 
		{
			response.setContentType("text/html;charset=gb2312");
			////PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function sb_firstpage(a) {  if (document.form1.sb_hidden_check!=null) { document.form1.sb_hidden_check.value = \"firstpage\"; document.form1.action = a;	document.form1.submit();} } ";
			sHtml += " function sb_lastpage(a) {  if (document.form1.sb_hidden_check!=null) { document.form1.sb_hidden_check.value = \"lastpage\"; document.form1.action = a;	document.form1.submit();} } ";
			sHtml += " function sb_priorpage(a) { if (document.form1.sb_hidden_check!=null) { document.form1.sb_hidden_check.value = \"priorpage\"; document.form1.action = a;	document.form1.submit();} } ";
			sHtml += " function sb_nextpage(a) { if (document.form1.sb_hidden_check!=null) { document.form1.sb_hidden_check.value = \"nextpage\"; document.form1.action = a;	document.form1.submit();} } ";
			if (i_SHOWCHECK == 1) {
				sHtml += " function sb_check() { var hidden_value=\'\'; if (document.form1!=null) {  for (var i=0;i<form1.elements.length;i++){ ";
				sHtml += " var e = form1.elements[i]; if (e.name.substring(0,5) == \'check\' && e.checked){ ";
				sHtml += " hidden_value = e.value + \'||\' +  hidden_value; } } ";
				sHtml += " document.form1.sb_hidden_button.value = hidden_value; } } ";
			}	
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}
		catch (Exception e) 	{     System.out.println(e.toString());    }
	}
	
	private void ShowHidden(HttpServletResponse response)
	{
		try 
		{
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";
			sHtml += " <input type=hidden name=sb_hidden_check value=\"\" class=pt9> ";
			sHtml += " <input type=hidden name=sb_hidden_button value=\"\" class=pt9> ";
			
			pw.println(sHtml);		
		}
		catch (Exception e) 	{       System.out.println(e.toString());       }
	}

 } // The end of the class named DisplayModule

/**
 ///////////////////////////////////////////////////////////////
 //main --- debug the class
 ///////////////////////////////////////////////////////////////
 public static void main(String args[])
 {
 		Hashtable Hashtable_data=new Hashtable();
 		
		Vector col = new Vector();
		for (int i=0;i<25;i++) col.add(new Integer(0));
		Hashtable_data.put(new Integer(0), col);		
		col = new Vector();
		for (int i=0;i<25;i++) col.add(Integer.toString(i));
		Hashtable_data.put(new Integer(1), col);		
		col = new Vector();
		for (int i=0;i<25;i++) col.add("工作顺利");
		Hashtable_data.put(new Integer(2), col);	
 	
		DisplayModule DisplayModule_show = new DisplayModule();
		DisplayModule_show.setRecords(Hashtable_data);
	 	if (!DisplayModule_show.isValid()) System.out.println("fail");
 		else 
 		{
 			 System.out.println("ok");
 		 	 System.out.println("RecordCount=" + DisplayModule_show.getRowCount());
 		   System.out.println("CoumnCount=" + DisplayModule_show.getColumnCount());
 	  } 	
 } 	
*/