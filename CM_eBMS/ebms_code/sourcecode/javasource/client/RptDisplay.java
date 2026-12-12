/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;
/**
 * Function：			
 * Parameter:				无
 * Origina Author:	李富雄
 * Origina Date:		2001/3/23
 * Update Author:		李富雄
 * Update Date:			2002/3/23
 * Return Value：		无
 * Remark：					无
 **/

import client.cm.ebms.cmc.share.*;
import client.cm.*;

import java.util.*;
import java.net.*;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

//public class RptDisplay extends CMCFraObj implements Serializable{

public class RptDisplay  implements Serializable{ 
 	private final int	SUCCESS	= 0;
 	private final int	FAILURE	= -1;
 	private final int	NOTDONE	= -100;

 	private int			i_TableWidth	= 700;
 	private String	s_TableAlign	= "center";					
 	
 	private int	i_CurrentFirstLineRowNo	= 0;
 	private int	i_ColumnCount						= 0;
 	private int	i_RecordCount						= 0;
 	private int	i_RowPerPage						= 5000;
 	private int	i_MAXCOLUMNCOUNT				= 30;
 	
 	private HttpServletRequest	request;
 	private HttpServletResponse	response;
	public	Vector header;
 	public	Hashtable	records;

 	public RptDisplay() {};
 	
 	///////////////////////////////////////////////////////////////
 	// 带参数的构造方法
 	///////////////////////////////////////////////////////////////
// 	public RptDisplay (Vector Vector_header, Hashtable records)
// 	{
// 		setRecords(records);
// 		setHeader(Vector_header);
// 	}	

 	///////////////////////////////////////////////////////////////
 	// 带参数的构造方法
 	///////////////////////////////////////////////////////////////
	public RptDisplay (HttpServletRequest request1, HttpServletResponse response1)
	{
		this.init(request1, response1);
	}

	private void init(HttpServletRequest request1, HttpServletResponse response1)
	{
		this.request	= request1;
		this.response	= response1;
		
		this.header = new Vector();
		this.records = new Hashtable();
	}
	
	public void AddColHeader(String asCaption)
	{
		this.AddColHeader(asCaption, 0);
	}	
	
	public void AddColHeader(String asCaption, int aiWidth)
	{
		RptHeader th_header = new RptHeader();
		th_header.setCaption(asCaption);
		th_header.setWidth(aiWidth);
		
		this.header.add(th_header);
	}
	
 	///////////////////////////////////////////////////////////////
 	// 设置 header
 	///////////////////////////////////////////////////////////////
	//public void setHeader(Vector header) { this.header = header; }
 	
 	///////////////////////////////////////////////////////////////////////
 	// 从外部得到Hashtable（数据源），并且设置有效标志b_valid
 	///////////////////////////////////////////////////////////////////////
 	public int setRecords(Hashtable ht_rec)
 	{
 		int i_ReturnValue = this.FAILURE;
 		
 		if (ht_rec.isEmpty())
 		{
 			i_ReturnValue = this.FAILURE;
 		} 
 		
 		if (!ht_rec.isEmpty())
 		{
			this.records = ht_rec;
			this.setColumnCount( ((Vector)this.records.get(new Integer(0))).size() );
System.out.println("this.setColumnCount="+((Vector)this.records.get(new Integer(0))).size());			
			this.setRowCount(this.records.size());
System.out.println("this.setRowCount="+this.records.size());			
			this.setFirstLineRowNo(0);
			
 			i_ReturnValue = this.SUCCESS;
 		}
 		
 		return 	i_ReturnValue;
 	}

 	///////////////////////////////////////////////////////////////
 	// 取每页的显示记录数
 	///////////////////////////////////////////////////////////////
 	public int getRowPerPage() { return i_RowPerPage; } 	
 	
 	///////////////////////////////////////////////////////////////
 	// 设置每页的显示记录数
 	///////////////////////////////////////////////////////////////
 	public void setRowPerPage(int count) { i_RowPerPage=count; } 	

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
 	// 取列表宽度
 	///////////////////////////////////////////////////////////////
 	public int getTableWidth() { return this.i_TableWidth; }
 	
 	///////////////////////////////////////////////////////////////
 	// 设列表宽度
 	///////////////////////////////////////////////////////////////
 	public void setTableWidth(int ai_width) 
 	{ 
 		if (ai_width < 0) this.i_TableWidth = 0;
 		this.i_TableWidth = ai_width;
 	}	
 	
 	///////////////////////////////////////////////////////////////
 	// 取列表的Align
 	///////////////////////////////////////////////////////////////
 	public String getTableAlign() { return this.s_TableAlign; }
 	
 	///////////////////////////////////////////////////////////////
 	// 取列表的Align (left, center, right)
 	///////////////////////////////////////////////////////////////
 	public void setTableAlign(String sAlign) 
 	{
 		this.s_TableAlign = sAlign;
 		this.s_TableAlign = this.s_TableAlign.toLowerCase();
 		if ( !this.s_TableAlign.equals("left") 
 			&& !this.s_TableAlign.equals("center") 
 			&& !this.s_TableAlign.equals("right")
 				)
 		{
 			this.s_TableAlign = "center";
 		}		
 	}

 	///////////////////////////////////////////////////////////////
 	// 第一帖
 	///////////////////////////////////////////////////////////////
 	public int FirstSection()
 	{
 		int i_ReturnValue =	this.SUCCESS;

			this.setFirstLineRowNo(0);
			this.show(0, this.getShowRowCount(0));
 	
 		return 	i_ReturnValue;
 	}
 	 	
 	///////////////////////////////////////////////////////////////
 	// 最后一帖
 	///////////////////////////////////////////////////////////////
 	public int LastSection() 
 	{
 		int i_ReturnValue =	this.SUCCESS;

			int li_FirstLine = this.getRowCount() % this.getRowPerPage();
			if (li_FirstLine==0 ) li_FirstLine = this.getRowPerPage();
			li_FirstLine = this.getRowCount() - li_FirstLine;
			this.setFirstLineRowNo(li_FirstLine);
			this.show(li_FirstLine, this.getShowRowCount(li_FirstLine) );		
 	
 		return 	i_ReturnValue;
 	}
 	
 	///////////////////////////////////////////////////////////////
 	// 下一帖
 	///////////////////////////////////////////////////////////////
 	public int NextSection() 
 	{
 		int i_ReturnValue =	this.SUCCESS;
		
 			int li_FirstLine = this.getFirstLineRowNo() + this.getRowPerPage();
 			if (li_FirstLine>=this.getRowCount())  li_FirstLine = this.getFirstLineRowNo();

			this.setFirstLineRowNo(li_FirstLine);
			this.show(li_FirstLine, this.getShowRowCount(li_FirstLine) );		
 		
 		return 	i_ReturnValue;
 	}
 	
 	///////////////////////////////////////////////////////////////
 	// 上一帖
 	///////////////////////////////////////////////////////////////
 	public int PriorSection() 
 	{
 		int i_ReturnValue =	this.SUCCESS;

 			int li_FirstLine = this.getFirstLineRowNo() - this.getRowPerPage();
 			if (li_FirstLine<0)  li_FirstLine = 0;
 					
			this.setFirstLineRowNo(li_FirstLine);
			this.show(li_FirstLine, this.getShowRowCount(li_FirstLine) );		

 		return 	i_ReturnValue;
 	}
 	
 	///////////////////////////////////////////////////////////////
 	// 指定一个帖
 	///////////////////////////////////////////////////////////////
 	public int Section(int page) 
 	{
 		int i_ReturnValue =	this.SUCCESS;
 	
 			int li_FirstLine = (page-1) * this.getRowPerPage() % this.getRowCount();
 			this.setFirstLineRowNo(li_FirstLine);
 			this.show(li_FirstLine, this.getShowRowCount(li_FirstLine) );	

 		return 	i_ReturnValue;
 	}
 	
 	///////////////////////////////////////////////////////////////
 	// 取要显示的记录数
 	///////////////////////////////////////////////////////////////
 	private int getShowRowCount(int i_CurrentRec)
 	{
		int i_ReturnRowCount;
		
		if (i_CurrentRec + this.getRowPerPage() < this.getRowCount()) 
		  i_ReturnRowCount = this.getRowPerPage();
		else  
			i_ReturnRowCount = this.getRowCount() -  i_CurrentRec;

		return  i_ReturnRowCount;
 	}	
 	

	///////////////////////////////////////////////////////////////
 	// 显示数据
 	///////////////////////////////////////////////////////////////
	private void show(int StartRecNo, int ShowLineCount)
	{
		try 
		{
			String sBackgroundColor = "#FFFFFF";
			this.response.setContentType("text/html;charset=gb2312");
			PrintWriter pw = this.response.getWriter();
			
			String sHtml = new String("");
			
			sHtml = "";
			sHtml += "<table width=" + Integer.toString(this.getTableWidth());
			sHtml += " align=" + this.getTableAlign();
			sHtml += " border=1 bordercolor=#330099 cellspacing=0 cellpadding=0>";
			sHtml += "<tr align=center>";

			// 第一列
			for (int i=0; i<header.size(); i++)
			{
				RptHeader h = new RptHeader();
				h = (RptHeader)header.elementAt(i);
				sHtml += "<td width=" + Integer.toString(h.getWidth()) + " ";
				sHtml += "bgcolor=" + sBackgroundColor + " class=pt9 align=center> " + h.getCaption() + "</td>" ;
			}				
			sHtml += "</tr>";
			pw.println(sHtml);
			
			for (int i=0; i<ShowLineCount; i++)
			{
				sHtml = "<tr>";

				// 第一列
				sHtml += "<td bgcolor=" + sBackgroundColor + " class=pt9 align=left>";
				sHtml += (String)((Vector)records.get(new Integer(i))).elementAt(StartRecNo);
				sHtml += "</td>";
				
				for (int j=1; j<this.getColumnCount(); j++)
				{	
					String sCell=(String)((Vector)records.get(new Integer(i))).elementAt(StartRecNo+j);
					if (sCell.equals("0")) sCell="&nbsp;";	// 不显示0
					sHtml += "<td bgcolor=" + sBackgroundColor + " class=pt9 align=right>";
					sHtml += sCell;
					sHtml += "</td>";
				}		
				sHtml += "</tr>";
				pw.println(sHtml);
			}			

			sHtml = "</table>";
			pw.println(sHtml);
		}	
		catch (Exception e) 	{}
		
	}	// the end of show

/*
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
 	
		RptDisplay RptDisplay_show = new RptDisplay();
		RptDisplay_show.setRecords(Hashtable_data);
	 	if (!RptDisplay_show.isValid()) System.out.println("fail");
 		else 
 		{
 			 System.out.println("ok");
 		 	 System.out.println("RecordCount=" + RptDisplay_show.getRowCount());
 		   System.out.println("CoumnCount=" + RptDisplay_show.getColumnCount());
 	  } 	
 } 	
*/

} // The end of the class named RptDisplay
