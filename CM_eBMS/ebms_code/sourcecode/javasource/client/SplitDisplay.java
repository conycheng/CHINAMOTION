/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;
/**
 * Function：      	公共页面上添加、删除、修改、查询等按钮处理数据时的共用模块
 * Parameter:       无
 * Origina Author:  钟学明
 * Origina Date:    2001/3/19
 * Update Author:   钟学明
 * Update Date:     2002/3/19
 * Return Value：   无
 * Remark：					无
 **/
 
import client.cm.ebms.cmc.share.*;

import java.util.*;
import java.net.*;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.JspWriter;

public class SplitDisplay extends VectorOprate {
	  public Hashtable Hashtable_Display;
		public Vector Vector_TableHeader;
		public Vector Vector_LinkFileName;
		public int i_RowPerPage;
		public int i_BeginRow;
		public int i_EndRow;
		public int i_ShowButton;
		public int i_ShowChineseMsg;
		
		public boolean b_print;
		public boolean b_more;
    public boolean b_previous;
    public boolean b_CheckDisplay;
    public HttpSession mysession;
    public String ST_Press_Add;
    public String ST_Press_Delete;
    public String ST_Press_Update;
    public String ST_Press_Return;
    public String ST_Press_PageScroll;
    public Vector Vector_Position;
    public Vector Vector_JustfyInput;//要判断数据类型的输入框
//    public int i_StartFocusNext;
    
    public int intBulletin;
		private HttpServletRequest 	request;
		private HttpServletResponse response;
		private JspWriter PW_out;
    
    public boolean b_DisplayUpdateBtn;
    public boolean b_DisplayReturnBtn;
    
		public void init(HttpServletRequest request1,HttpServletResponse response1) {
			super.init(request1);
			this.request= request1;
			this.mysession=this.request.getSession();
			Integer i_State=(Integer)this.mysession.getAttribute("cm.ebms.cmc.UpdateSaveState");
			if (i_State==null) this.mysession.setAttribute("cm.ebms.cmc.UpdateSaveState",new Integer(-1));//0--新增加操作,>0---UPDATE操作的位置			
			this.response=response1;
			Hashtable Hashtable_save=(Hashtable)mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
			if ((Hashtable_save==null)||(Hashtable_save.size()<=0)){
		  	 Hashtable_save = new Hashtable();
		  }
		  else{
			  Vector Vector_temp2=(Vector)Hashtable_save.get(new Integer(0));
			  if (Vector_temp2.isEmpty())	this.Hashtable_Display=new Hashtable();
			  else this.Hashtable_Display=RowColexchange(Hashtable_save);
			}
			if (this.Hashtable_Display==null) this.Hashtable_Display=new Hashtable();
			this.Vector_TableHeader=new Vector();
			this.i_RowPerPage=1000;
			this.i_BeginRow=0;
			this.i_EndRow=0;
			this.i_ShowButton=-1;
			this.b_CheckDisplay=true;
			this.b_print=false;
			this.Vector_Position=(Vector)this.mysession.getAttribute("cm.ebms.cmc.TextPostion");
			if (this.Vector_Position==null) this.Vector_Position=new Vector();
			b_more=false;			
			b_previous=false;
			this.i_ShowChineseMsg = -1;
//			i_StartFocusNext = 1;
			this.intBulletin = 0;
			this.Vector_LinkFileName=new Vector();
			this.Vector_JustfyInput=new Vector();
			this.b_DisplayUpdateBtn = false;
			this.b_DisplayReturnBtn = false;
		}

		public SplitDisplay(HttpServletRequest request1,HttpServletResponse response1) {
			init(request1,response1);
		}

		public SplitDisplay(HttpServletRequest request1,HttpServletResponse response1,JspWriter PW_out) {
			this.PW_out = PW_out;
			init(request1,response1);
		}

/**Function	:	getSelectedRow-----设置增加按扭提交的页面
	*Parameter:	int i-----i>=0,选种的行数
	*Result:		
**/
	  public Hashtable getAllSelectRows(Vector V_Rows){
	  	int i_Counts=0;
	  	Hashtable Hashtable_Value = new Hashtable();
	  	if (V_Rows==null) return null;
	  	if (V_Rows.size() <= 0) return null;
	  	for (int i=0;i<V_Rows.size();i++){
	  		Integer I_Row=(Integer)V_Rows.elementAt(i);
	  		Vector V_Row = getSelectRow(I_Row.intValue());
	  		if (V_Row!=null) Hashtable_Value.put(new Integer(i_Counts++),V_Row);
	  		}
	  	if (Hashtable_Value.size()<=0) return null;
	  	return Hashtable_Value;
	  }


/**Function	:	getDetailsValue-----得到明细表的数据
	*Parameter:	
	*Result:		String---返回Hashtable转换后的数值,,记录之间以北&&隔开,字段之间以||隔开
**/
	public String getDetailsValue(){
		String ST_Rtn="";
		String ST_FiledSplit="||";
		String ST_RecSplit="&&";
		Hashtable Hashtable_Tmp1=(Hashtable)this.mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
		if (Hashtable_Tmp1==null) return ST_Rtn;
		Hashtable_Tmp1=RowColexchange(Hashtable_Tmp1);
		if (Hashtable_Tmp1==null) return ST_Rtn;
		if (Hashtable_Tmp1.size()<=0) return ST_Rtn;
		for (int i=0;i<Hashtable_Tmp1.size();i++){
			Integer I_Count=new Integer(i);
			Vector Vector_Tmp1=(Vector)Hashtable_Tmp1.get(I_Count);
			if (Vector_Tmp1==null) return "";
			if (Vector_Tmp1.size()<=0) return "";
			for (int j=0;j<Vector_Tmp1.size();j++)
				ST_Rtn+=(String)Vector_Tmp1.elementAt(j)+ST_FiledSplit;
			if (ST_Rtn.length()>=ST_FiledSplit.length()) ST_Rtn=ST_Rtn.substring(0,ST_Rtn.length()-ST_FiledSplit.length());
			ST_Rtn+=ST_RecSplit;
			}
		if (ST_Rtn.length()>=ST_RecSplit.length()) ST_Rtn=ST_Rtn.substring(0,ST_Rtn.length()-ST_RecSplit.length());
		return ST_Rtn;
		}

/**Function	:	SaveDetails-----保存明细表的数据
	*Parameter:	ST_Details---返回Hashtable转换后的数值,,记录之间以北&&隔开,字段之间以||隔开
	*Result:		
**/
	public void SaveDetails(String ST_Details){
		Hashtable Hashtable_Tmp1=(Hashtable)this.mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
		if (Hashtable_Tmp1==null) return ;
		Hashtable_Tmp1=RowColexchange(Hashtable_Tmp1);
		if (Hashtable_Tmp1==null) return ;		
		String ST_SelectName=(String)this.mysession.getAttribute("cm.ebms.cmc.Save.Detail.RowCol");
		StringSplit StringSplit_Tmp1=new StringSplit(ST_SelectName,"||");
		String[] ST_Value=StringSplit_Tmp1.toArray();
		Integer I_Row=Integer.valueOf(ST_Value[0]);
		int i_col=Integer.valueOf(ST_Value[1]).intValue();
		Vector Vector_Tmp1=(Vector)Hashtable_Tmp1.get(I_Row);
		Vector Vector_Tmp2=new Vector();
		int i;
		if (i_col>=Vector_Tmp1.size()) return;
		for (i=0;i<i_col;i++){
			String ST_Tmp3=(String)Vector_Tmp1.elementAt(i);
			Vector_Tmp2.add(ST_Tmp3);
			}
		Vector_Tmp2.add(ST_Details);//修改
		for (i=i_col+1;i<Vector_Tmp1.size();i++){
			String ST_Tmp3=(String)Vector_Tmp1.elementAt(i);
			Vector_Tmp2.add(ST_Tmp3);
			}
		Hashtable_Tmp1.remove(I_Row);
		Hashtable_Tmp1.put(I_Row,Vector_Tmp2);
		Hashtable_Tmp1=RowColexchange(Hashtable_Tmp1);
		this.mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_Tmp1);
		}

/**Function	:	SplitDisplay.getDelHashRst-----得到删除后的Hash表(以行为单位)
	*Parameter:	
	*Result:		Hashtable(以行为单位)
**/
		public Hashtable getDelHashRst(){
			Hashtable Hashtable_del=super.getDelHashRst();
			if (Hashtable_del==null) {
				System.out.println(" ERROR:Hashtable_del is null!");
				return null;
				}
  		Vector Vector_new1=(Vector)Hashtable_del.get(new Integer(0));
			Hashtable_del=RowColexchange(Hashtable_del);
  		Vector_new1=(Vector)Hashtable_del.get(new Integer(0));
			return Hashtable_del;
			}

  public void setBulletin(int intBulletin) {
  	this.intBulletin = intBulletin;
  	}

  public int getBulletin() {
  	return this.intBulletin;
  	}

/**Function	:	setCHNMsgPosition--------设置要显示的提示中文信息的字段的位置
	*Parameter:	i_ShowChineseMsg---位置的值(有效时是0---显示的列的最大值,无效时是<0或>=显示的列的最大值)
	*Result:		
**/
	  public void setCHNMsgPosition(int i_ShowChineseMsg){
			this.i_ShowChineseMsg = i_ShowChineseMsg;
			}

/**Function	:	setTextFocusNo--------设置初始的焦点序号
	*Parameter:	i_StartFocusNext---初始的焦点序号,>=0
	*Result:		
**/
	  public void setTextFocusNo(int i_StartFocusNext){
	//		this.i_StartFocusNext = i_StartFocusNext;
			}

/**Function	:	getTextFocusNo--------返回当前的焦点序号
	*Parameter:	
	*Result:		返回当前的焦点序号
**/
	  public int getTextFocusNo(){
	  	return 1;
			//return this.i_StartFocusNext ;
			}

/**Function	:	setTableHeader--------设置要对输入框进行判断的
	*Parameter:	Vector_JustfyInput---内容为一个Vector
	*Result:		
**/
	  public void setJustfyInput(Vector Vector_JustfyInput){
		this.Vector_JustfyInput=Vector_JustfyInput;
		}

/**Function	:	setTableHeader-----设置要显示的表头内容
	*Parameter:	Vector_Input-----表头内容为一个Vector
	*Result:		
**/
	  public void setTableHeader(Vector Vector_Input){
	  	this.Vector_TableHeader=Vector_Input;
	  }

/**Function	:	setSubHtmlLink-----设置要显示的表头内容
	*Parameter:	Vector_Input-----表头内容为一个Vector
	*Result:		
**/
		public void setSubHtmlLink(Vector Vector_LinkFileName){
	  	this.Vector_LinkFileName=Vector_LinkFileName;
	  }

/**Function	:	setShowButton-----设置增加，删除，修改，返回按扭位置
	*Parameter:	i_Input-----0为在显示内容上方显示按扭，1为在显示内容下方显示按扭，-1为不显示按扭
	*Result:		
**/	  
	  public void setShowButton(int i_Input){
	  	this.i_ShowButton=i_Input;
	  }
	  
/**Function	:	setAddPage-----设置增加按扭提交的页面
	*Parameter:	ST_Input-----页面名称(.jsp)
	*Result:		
**/		
	  public void setAddPage(String ST_Input){
	  	this.ST_Press_Add=ST_Input;
	  }

/**Function	:	setInputButton-----设置要求有TEXT输入框的位置
	*Parameter:	Vector_Position----Vector(内有Integer)
	*Result:		
**/		
	public void setInputButton(Vector Vector_Position){
		this.Vector_Position=Vector_Position;
		this.mysession.setAttribute("cm.ebms.cmc.TextPostion",this.Vector_Position);
		}
		

/**Function	:	setAddPage-----设置删除按扭提交的页面
	*Parameter:	ST_Input-----页面名称(.jsp)
	*Result:		
**/	
	  public void setDeletePage(String ST_Input){
	  	this.ST_Press_Delete=ST_Input;
	  }

/**Function	:	setPrint-----设置打印表格边框
	*Parameter:	b_print-----布尔类型
	*Result:		
**/	
	  public void setPrint(boolean b_printsetup){
	  	this.b_print=b_printsetup;
	  }

/**Function	:	setAddPage-----设置修改按扭提交的页面
	*Parameter:	ST_Input-----页面名称(.jsp)
	*Result:		
**/		  
	  public void setUpdatePage(String ST_Input){
	  	this.ST_Press_Update=ST_Input;
	  }

/**Function	:	setDisplayUpdatePage-----设置返回按扭提交的页面
	*Parameter:	b_DisplayUpdateBtn-----true--显示,false-不显示
	*Result:		
**/		  
	  public void setDisplayUpdatePage(boolean b_DisplayUpdateBtn){
	  	this.b_DisplayUpdateBtn=b_DisplayUpdateBtn;
	  }	  

/**Function	:	setAddPage-----设置返回按扭提交的页面
	*Parameter:	ST_Input-----页面名称(.jsp)
	*Result:		
**/		  
	  public void setReturnPage(String ST_Input){
	  	this.ST_Press_Return=ST_Input;
	  }	  

/**Function	:	setDisplayReturnPage-----设置返回按扭提交的页面
	*Parameter:	b_DisplayReturnBtn-----true--显示,false-不显示
	*Result:		
**/		  
	  public void setDisplayReturnPage(boolean b_DisplayReturnBtn){
	  	this.b_DisplayReturnBtn=b_DisplayReturnBtn;
	  }	  

/**Function	:	setAddPage-----设置上下页滚动按扭提交的页面
	*Parameter:	ST_Input-----页面名称(.jsp)
	*Result:		
**/	
	  public void setScrollPage(String ST_Input){
	  	this.ST_Press_PageScroll=ST_Input;
	  }	  

/**Function	:	setRowPerPage-----设置每页显示的行数，缺省为100行每页
	*Parameter:	i_Input-----整数
	*Result:		
**/		  
	  public void setRowPerPage(int i_Input){
	  	this.i_RowPerPage=i_Input;
	  }
	  
/**Function	:	setBeginRow-----设置显示的开始行数，缺省为不用设置，程序自动管理
	*Parameter:	i_Input-----整数
	*Result:		
**/	
	  public void setBeginRow(int i_Input){
	  	this.i_BeginRow=i_Input;
	  }

/**Function	:	setHashtable-----设置要显示的内容的哈希表
	*Parameter:	Hashtable_Input-----要显示的哈希表，b_RowColSelect-----true为哈希表不要进行行列转换，false要转换
	*Result:		
**/
	  public void setHashtable(Hashtable Hashtable_Input,boolean b_RowColSelect){
			if (b_RowColSelect) {
				this.Hashtable_Display=Hashtable_Input;
				Hashtable Hashtable_set=RowColexchange(Hashtable_Input);
				mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_set);
			}
			else{
				mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_Input);			  
			  this.Hashtable_Display = RowColexchange(Hashtable_Input);
			}
	  }	

/**Function	:	setHashtable-----设置要显示的内容的哈希表
	*Parameter:	Hashtable_Input-----要显示的哈希表
	*Result:		
**/	  	  
	  public void setHashtable(Hashtable Hashtable_Input){
			Hashtable Hashtable_set=RowColexchange(Hashtable_Input);
		  mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_set);	  	
			this.Hashtable_Display = Hashtable_Input;
	  }	
	  	  
/**Function	:	setHashtable-----设置要显示的内容(系统自动将二维数组转换成哈希表
	*Parameter:	ST_Input[][]-----要显示的内容，入口参数为一个二维数组
	*Result:		
**/	  
	  public void setHashtable(String[][] ST_Input) {
			String[][] ST_temp=ST_Input;
			int i_row=ST_temp.length;
			int i_col=ST_temp[0].length;
			String ST_element=new String("");
			Hashtable Hashtable_temp=new Hashtable();			
			
			for (int i=0;i<i_row;i++){
					Vector Vector_temp=new Vector();
					for (int j=0;j<i_col;j++){
						ST_element=ST_temp[i][j];
						Vector_temp.add(ST_element);
					}
					Hashtable_temp.put(new Integer(i),Vector_temp);
//					Vector_temp.clear();
			}
		  this.Hashtable_Display=Hashtable_temp;
			Hashtable Hashtable_set=RowColexchange(Hashtable_temp);
			if (getBulletin()==1) //布告栏
				mysession.setAttribute("cm.ebms.cmc.Bulletin.Hashtable_save",Hashtable_temp);
			else
			mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_set);		  
		}

/**Function	:	SplitDisplay.setShowCheckButton-----设置是否要显示check按钮!
  *Parameter:	b_isSelected----true显示Chaeck按钮,false不显示Chaeck按钮
	*Result:		
**/
	public void setShowCheckButton(boolean b_isSelected){
		this.b_CheckDisplay=b_isSelected;
		}

/**Function	:	BackupTextDatas-----调用明细之前将前面页面的修改数据自动保留
  *Parameter:	
	*Result:		
**/
	public void BackupTextDatas(){
		Hashtable Hashtable_Tmp1=(Hashtable)this.mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
		Hashtable Hashtable_Tmp2=new Hashtable();
		if (Hashtable_Tmp1==null) return;
		if (Hashtable_Tmp1.size()<=0) return;
		Hashtable_Tmp1=RowColexchange(Hashtable_Tmp1);
		Vector Vector_Tmp1=(Vector)this.mysession.getAttribute("cm.ebms.cmc.TextPostion");
		if (Vector_Tmp1==null) return;
		if (Vector_Tmp1.size()<=0) return;
		int i,j,k;
		for (i=0;i<Hashtable_Tmp1.size();i++){
			Vector Vector_Tmp2=(Vector)Hashtable_Tmp1.get(new Integer(i));
			Vector Vector_Tmp3=new Vector();
			for (k=0;k<Vector_Tmp2.size();k++){
				Integer I_Pos=new Integer(k);
				boolean b_save=false;
				for (j=0;j<Vector_Tmp1.size();j++){
					if (I_Pos.equals((Integer)Vector_Tmp1.elementAt(j))) {
						b_save=true;
						break;
						}
					}
				if (b_save) {
					String ST_Name="";
					ST_Name+=i+"||"+k;
					ST_Name=(String)charType.UnicodeToGB(this.request.getParameter(ST_Name));
					Vector_Tmp3.add(ST_Name);
					}
					else Vector_Tmp3.add((String)Vector_Tmp2.elementAt(k));				
				}
			Hashtable_Tmp2.put(new Integer(i),Vector_Tmp3);
			}
		Hashtable_Tmp2=RowColexchange(Hashtable_Tmp2);
		this.mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_Tmp2);
		}
		
/**Function	:	SplitDisplay.add-----在哈希表里加入一行
  *Parameter:	Vector_InPut-----加入的内容，放在一个Vector内，
  *Parameter:	b_condiction-----true为即使有相同内容的行也增加，false为如果存在相同内容的行不加
	*Result:		给session中的哈希表增加一行
**/
	public void add(Vector Vector_InPut,boolean b_condiction){
		Integer i_State=(Integer)this.mysession.getAttribute("cm.ebms.cmc.UpdateSaveState");//0--新增加操作,>0---UPDATE操作的位置
		int i_pos=i_State.intValue();
		if (i_pos<=0) super.add(Vector_InPut,b_condiction);
			else	update(i_pos,Vector_InPut);//
		this.mysession.setAttribute("cm.ebms.cmc.UpdateSaveState",new Integer(-1));//0--新增加操作,>0---UPDATE操作的位置
		}

/**Function	:	SplitDisplay.delete-----在哈希表中删除指定的值
	*Parameter:	Vector_InPut-----要删除的值
 	*Result:		
**/
	public void delete(Vector Vector_InPut){
		this.mysession.setAttribute("cm.ebms.cmc.UpdateSaveState",new Integer(-1));//0--新增加操作,>0---UPDATE操作的位置
		super.delete(Vector_InPut);
		}

/**Function	:	SplitDisplay.delete-----在哈希表中删除指定的行
  *Parameter:	Hastable_Input-----要删除的哈希表
	*Parameter:	input-----要删除的行,注意:从0顺序排列
 	*Result:		
**/
	public void delete(int input){
		this.mysession.setAttribute("cm.ebms.cmc.UpdateSaveState",new Integer(-1));//0--新增加操作,>0---UPDATE操作的位置
		super.delete(input);
		}

/**Function	:	SplitDisplay.delete-----在哈希表中更新指定的值的行
	*Parameter:	Vector_InPut1-----要更新的行的原值
	*Parameter:	Vector_InPut1-----要更新的行的新值
 	*Result:		
**/
	public void update(Vector Vector_InPut1,Vector Vector_Input2){
	  this.mysession.removeAttribute("cm.ebms.cmc.UpdateOldValue");
		super.update(Vector_InPut1,Vector_Input2);
		}

/**Function	:	SplitDisplay.update-----在哈希表中更新指定行的值
	*Parameter:	Vector_InPut1-----要更新的行的位置
	*Parameter:	Vector_InPut1-----要更新的行的新值
 	*Result:		
**/
	public void update(int input,Vector Vector_Input2){
	  this.mysession.removeAttribute("cm.ebms.cmc.UpdateOldValue");
		super.update(input,Vector_Input2);
		}

/**Function	:	SplitDisplay.Rollback-----取消上次操作(主要是防止对数据库提交不成功)
  *Parameter:	
 	*Result:		
**/
	public void Rollback(){
		this.mysession.setAttribute("cm.ebms.cmc.UpdateSaveState",new Integer(-1));//0--新增加操作,>0---UPDATE操作的位置
		super.Rollback();
		}

/**Function	:	RowColexchange-----系统内的哈希表从列表变成行表
	*Parameter:	Hashtable_Input-----要进行转换的哈希表
	*Result:		返回一个哈希表
**/  
	  private Hashtable RowColexchange(Hashtable Hashtable_Input){
	  	Hashtable Hashtable_temp = Hashtable_Input;
	  	Hashtable Hashtable_new = new Hashtable();
	  	Vector Vector_hash = new Vector();
	  	Integer Int_i = new Integer(0);
	  	Vector Vector_new;
	  	Vector_hash = (Vector)Hashtable_temp.get(Int_i);
	  	if (Hashtable_temp.isEmpty()||Vector_hash.isEmpty()) return Hashtable_temp;
	  	for (int i=0;i<Vector_hash.size();i++){
	  		  Int_i = new Integer(i);
	  		  Vector_new = new Vector();
	  		  for (int j=0;j<Hashtable_temp.size();j++){
	  			    String ST_temp = new String("");
	  			    ST_temp = (String)((Vector)Hashtable_temp.get(new Integer(j))).elementAt(i);
	  			    Vector_new.add(ST_temp);
	  		  }
	  		  Hashtable_new.put(Int_i,Vector_new);
	  	}
	  	return Hashtable_new;
	  } 	//end of function RowColexchange

/**Function	:	Display-----显示模块
	*Parameter:	
	*Result:		
**/  
	  public void Display() throws IOException{
	  	Hashtable Hashtable_Tmp1 = this.Hashtable_Display;
	    try{
	       HttpSession mysession=this.request.getSession();
	       if (getBulletin()==1)//布告栏
	       	 Hashtable_Tmp1 = (Hashtable)mysession.getAttribute("cm.ebms.cmc.Bulletin.Hashtable_save");
	       //System.out.println("Hashtable_Tmp1.size() is "+Hashtable_Tmp1.size());
	       String ST_action=(String)charType.UnicodeToGB(this.request.getParameter("Hidden_Button"));
	       String ST_checkno=(String)charType.UnicodeToGB(this.request.getParameter("Hidden_Check"));
	       Integer Int_BeginRow=(Integer)mysession.getAttribute("cm.ebms.cmc.BeginRow");
	       if (Int_BeginRow==null){
	       	   Int_BeginRow=new Integer(0);
	       }
	       i_BeginRow=Int_BeginRow.intValue();
         if ("first".equals(ST_action))	i_BeginRow=0;
         if ("last".equals(ST_action)){
         	  int i_RowCount=Hashtable_Tmp1.size();
         		int i_Left=i_RowCount%i_RowPerPage;
	          if (i_Left==0) i_BeginRow=i_RowCount-i_RowPerPage;
	          else i_BeginRow=i_RowCount-i_Left;    
         }
         if ("previous".equals(ST_action)){
         	  int i_RowCount=Hashtable_Tmp1.size();
         		int i_Left=i_BeginRow%i_RowPerPage;
      			if (i_Left==0) i_BeginRow=i_BeginRow-2*i_RowPerPage;
			      else i_BeginRow=i_BeginRow-(i_RowPerPage+i_Left);    
         }
         if ("delete".equals(ST_action)||"add".equals(ST_action)){
         	  int i_RowCount=Hashtable_Tmp1.size();  
         	  int i_Left=i_RowCount%i_RowPerPage;
      		  if (i_Left==0) i_BeginRow=i_RowCount-i_RowPerPage;
      		  else i_BeginRow=i_RowCount-i_Left;
         }         
         if (!("first".equals(ST_action))&&!("last".equals(ST_action))&&!("previous".equals(ST_action))&&!("next".equals(ST_action))&&!("add".equals(ST_action))&&!("delete".equals(ST_action))&&!("update".equals(ST_action))) i_BeginRow=0;
	       int i_RowCount = Hashtable_Tmp1.size();  	
	       Vector Vector_element=new Vector();  
	       String ST_element=new String("");    
	       this.response.setContentType("text/html;charset=gb2312");
	       //PrintWriter PW_out=this.response.getWriter();
	       if (i_BeginRow>i_RowCount) i_BeginRow=i_RowCount-i_RowPerPage;
	       if (i_BeginRow<0) i_BeginRow=0;

	       if (i_BeginRow+i_RowPerPage>=i_RowCount){
	    	    i_EndRow=i_RowCount;
	    	    b_more=false;
	       }
	       else{
	          i_EndRow=i_BeginRow+i_RowPerPage;
	          b_more=true;
	       }

	       if (i_BeginRow>=i_RowPerPage) {b_previous=true;this.b_previous=true;}
	       else {b_previous=false;this.b_previous=false;}
	       
	       if (this.b_print) PW_out.println("<table border=1 bordercolorlight='#0000FF' cellspacing=0 align='center'>");
	       else PW_out.println("<table border=0 cellspacing=1 cellpadding=1 align='center' bgcolor=#0000FF>");
	
	       if (i_ShowButton==0) ShowButton();
	
	       PW_out.println("<tr align='center'>");
	       if (this.b_CheckDisplay)
	       	PW_out.println("<td class='pt9' align='center' bgcolor='#FFFFFF'>标志</td>");
	       for (int i=0;i<this.Vector_TableHeader.size();i++){
    	     PW_out.println("<td class='pt9' align='center' bgcolor='#FFFFFF'>");
    	     PW_out.println((String)this.Vector_TableHeader.elementAt(i));
    	     PW_out.println("</td>");
	       	}
				Vector_element=(Vector)Hashtable_Tmp1.get(new Integer(i_BeginRow));
				if ((this.i_ShowChineseMsg>=0) && ( this.i_ShowChineseMsg < Vector_element.size())) {
    	     PW_out.println("<td class='pt9' align='center' bgcolor='#FFFFFF'>");
    	     PW_out.println("附加说明");
    	     PW_out.println("</td>");
					}
	       PW_out.println("</tr>");

	       if (this.Vector_TableHeader.isEmpty()) {
		       	if (i_ShowButton==1) ShowButton();
		       	return;
	       	}
	       if (Hashtable_Tmp1.isEmpty()) {
		       	if (i_ShowButton==1) ShowButton();
		       	return;
	       	}
	    	
		 		 for (int i=i_BeginRow;i<i_EndRow;i++){
							PW_out.println("<tr class='pt9' align='center'>"); 
							if (this.b_CheckDisplay){
								PW_out.println("<td class='pt9' align='center' bgcolor='#FFFFFF'>"); 
								PW_out.println("<input type='checkbox' name='check"+i+"' value='"+i+"' Onclick=check()>");
								PW_out.println("</td>"); 
								}
							Vector_element=(Vector)Hashtable_Tmp1.get(new Integer(i));
							//int i_startFocus = i_StartFocusNext;
							for (int j=0;j<Vector_element.size();j++){
							   ST_element=(String)Vector_element.elementAt(j);
							   String ST_Link=(String)this.Vector_LinkFileName.elementAt(j);
							   if (ST_Link==null) ST_Link="";
							   	else	ST_Link=ST_Link.trim();
							   if (ST_Link.length()<=0){
							   	Integer I_Posi=new Integer(j);
							   	boolean b_DispalyInput=false;
							   	this.Vector_Position=(Vector)this.mysession.getAttribute("cm.ebms.cmc.TextPostion");
							   	if (this.Vector_Position==null) this.Vector_Position=new Vector();
							   	for (int ppp=0;ppp<this.Vector_Position.size();ppp++){
						   			if (I_Posi.equals((Integer)this.Vector_Position.elementAt(ppp))) b_DispalyInput=true;
						   			}
							   	if (b_DispalyInput){
										PW_out.print("<td class='pt9' align='center' bgcolor='#FFFFFF'>"+"<input type='text' size=2 onfocus='next(this)'");
										if (this.Vector_JustfyInput!=null) {
											if (this.Vector_JustfyInput.size()>0) {
												if (this.Vector_JustfyInput.size()>j){
													String  ST_JustfyInput = (String)this.Vector_JustfyInput.elementAt(j);
													if (ST_JustfyInput !=null) {
														PW_out.print(" CM_EBMS_CMC_Check='" +ST_JustfyInput + "' ");
														PW_out.print(" CM_EBMS_CMC_Title='" + (String)this.Vector_TableHeader.elementAt(j) + "'");
														}
													}
												}
											}
										PW_out.print(" name= ");
										PW_out.print("'"+i+"||"+j +"' value='");
										PW_out.print(ST_element + "' class='pt9'>");
										}
									else			
							   		PW_out.println("<td class='pt9' align='center' bgcolor='#FFFFFF'>"+ST_element+"</td>");
							   	}
							   else	{
							   	//if (ST_element.length()<=0) ST_element="&nbsp;";
									PW_out.print("<td class='pt9' align='center' bgcolor='#FFFFFF'>"+"<input type='hidden' name=");
									PW_out.print("'"+i+"||"+j+ "' size='1' readonly=true value='");
									PW_out.print(ST_element + "' class='pt9'>");
									PW_out.print("<input type='button' value= '明细' name='mingxi" + i + "||" + j + "' class='pt11' "+"onClick=click_special('");
									//PW_out.print("<input type='button' value='明细' class='pt11' "+"onClick=click_special('");
									PW_out.println(ST_Link+ "','" +i+"||"+j+ "')>"+"</td>");
									if ((this.i_ShowChineseMsg>=0) && (this.i_ShowChineseMsg<Vector_element.size())) {
										String ST_MingXiValue = ""; 
										ST_MingXiValue = (String)Vector_element.elementAt(this.i_ShowChineseMsg); 
										PW_out.println("<td class='pt9' align='center' bgcolor='#FFFFFF'>"+ ST_MingXiValue +"</td>");
										}
							   	}
							}
							PW_out.println("</tr>");
				 	}
			   	PW_out.println("</table>");
			   if (this.b_CheckDisplay){
				   //PW_out.println("</br>"); 
				   PW_out.println("<div align='center'>");   
				   PW_out.println("<input type='checkbox' name='chkall' value='checkbox' Onclick='CheckAll(this.form)'>");
				   PW_out.println("全选"); 
				   PW_out.println("</div>");
				   //PW_out.println("</br>");  
				   } 
	   
			   if (i_ShowButton==1) ShowButton();
	       mysession.setAttribute("cm.ebms.cmc.BeginRow",new Integer(i_EndRow));	   
//			   return i_EndRow;

	   }
	   catch (Exception e){
	    	System.out.println(e.toString());
	    	return;
	   }
	 }  //end of function Display()

/**Function	:	setModifyRecord-----修改一条记录之前一定要先执行显示它的记录,然后在按下存储按钮时才执行UPDATE操作,此处完成显示前的赋值 
	*Parameter:	
	*Result:		
**/  
	 public void setModifyRecord(){
			String 	ST_Check_Id = (String)charType.UnicodeToGB(request.getParameter("Hidden_Check"));
			int i_pos;
			System.out.println("ST_Check_Id is "+ST_Check_Id );
			if (ST_Check_Id==null) {
				System.out.println("setModifyRecord FAILED!" );
				return ;
				}
			StringSplit StringSplit_Tmp1=new StringSplit(ST_Check_Id,"||");
			String[] ST_Rst=StringSplit_Tmp1.toArray();
			if (ST_Rst.length<=0) {
				System.out.println("setModifyRecord FAILED! And Not find the 1" );
				return ;
				}
			i_pos=Integer.valueOf(ST_Rst[0]).intValue();
			this.mysession.setAttribute("cm.ebms.cmc.UpdateSaveState",new Integer(i_pos));//0--新增加操作,>0---UPDATE操作的位置
			Hashtable Hashtable_Tmp1=(Hashtable)this.mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
			Hashtable_Tmp1=RowColexchange(Hashtable_Tmp1);
			Vector Vector_Tmp1=(Vector)Hashtable_Tmp1.get(new Integer(i_pos));
			this.mysession.setAttribute("cm.ebms.cmc.UpdateOldValue",Vector_Tmp1);
		}

/**Function	:	ClearSession-----复位this.mysession操作
	*Parameter:	
	*Result:		
**/  
	 public void ClearSession(){
			Object Object_Tmp1;
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cm.ebms.cmc.Hashtable_save");
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.Hashtable_old");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cm.ebms.cmc.Hashtable_old"	);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.BeginRow");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cm.ebms.cmc.BeginRow"				);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.UpdateOldValue");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cm.ebms.cmc.UpdateOldValue"	);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.UpdateSaveState");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cm.ebms.cmc.UpdateSaveState");
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.TextPostion");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cm.ebms.cmc.TextPostion");

			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.TextPostion");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cm.ebms.cmc.TextPostion");


		 	this.mysession.setAttribute("cm.ebms.cmc.UpdateSaveState",new Integer(-1));//0--新增加操作,>0---UPDATE操作的位置
			}

/**Function	:	BakupSession-----备份this.mysession操作
	*Parameter:	
	*Result:		
**/  
	 public void BakupSession(){
			Object Object_Tmp1;
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
			if (Object_Tmp1!=null) 
				this.mysession.setAttribute("cm.ebms.cmc.Hashtable_save_bak",Object_Tmp1);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.Hashtable_old");
			if (Object_Tmp1!=null) 
				this.mysession.setAttribute("cm.ebms.cmc.Hashtable_old_bak"	,Object_Tmp1);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.BeginRow");
			if (Object_Tmp1!=null) 
				this.mysession.setAttribute("cm.ebms.cmc.BeginRow_bak"				,Object_Tmp1);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.UpdateOldValue");
			if (Object_Tmp1!=null) 
				this.mysession.setAttribute("cm.ebms.cmc.UpdateOldValue_bak"	,Object_Tmp1);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.UpdateSaveState");
			if (Object_Tmp1!=null) 
				this.mysession.setAttribute("cm.ebms.cmc.UpdateSaveState_bak",Object_Tmp1);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.TextPostion");
			if (Object_Tmp1!=null) 
				this.mysession.setAttribute("cm.ebms.cmc.TextPostion_bak",Object_Tmp1);
			ClearSession();
		}

/**Function	:	RestoreSession-----恢复this.mysession操作
	*Parameter:	
	*Result:		
**/  
	 public void RestoreSession(){
			Object Object_Tmp1;
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.Hashtable_save_bak");
			if (Object_Tmp1!=null) 
				this.mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Object_Tmp1);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.Hashtable_old_bak");
			if (Object_Tmp1!=null) 
				this.mysession.setAttribute("cm.ebms.cmc.Hashtable_old"	,Object_Tmp1);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.BeginRow_bak");
			if (Object_Tmp1!=null) 
				this.mysession.setAttribute("cm.ebms.cmc.BeginRow"				,Object_Tmp1);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.UpdateOldValue_bak");
			if (Object_Tmp1!=null) 
				this.mysession.setAttribute("cm.ebms.cmc.UpdateOldValue"	,Object_Tmp1);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.UpdateSaveState_bak");
			if (Object_Tmp1!=null) 
				this.mysession.setAttribute("cm.ebms.cmc.UpdateSaveState",Object_Tmp1);
			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.TextPostion_bak");
			if (Object_Tmp1!=null)
				this.mysession.setAttribute("cm.ebms.cmc.TextPostion",Object_Tmp1);
		}

	private void ShowButton() throws IOException{
		try{
			String ST_action=(String)charType.UnicodeToGB(this.request.getParameter("Hidden_Button"));
			this.response.setContentType("text/html;charset=gb2312");
			//PrintWriter PW_out=this.response.getWriter();
			PW_out.println("<input type='hidden' name='Hidden_Check' value=''>");
			PW_out.println("<input type='hidden' name='Hidden_Button' value=''>");
			PW_out.println("<input type='hidden' name='Hidden_Select_Name' value=''>");
			//PW_out.println("</br>"); 
			PW_out.println("<div align='center'>");
			if (ST_action==null) ST_action=new String("");
			if (ST_action.equals("update"))
				PW_out.println("<input type='button' name='b_save' onfocus=clickbutton(this) class='pt9' value='保存(Alt+s)' Onclick='press_add(\""+this.ST_Press_Add +"\")'>");
			else {	
				PW_out.println("<input type='button' name='b_add' onfocus=clickbutton(this) class='pt9' value='增加(F7)' Onclick='press_add(\""+this.ST_Press_Add +"\")'>\n");
				PW_out.println("<input type='button' name='b_delete' onfocus=clickbutton(this) class='pt9' value='删除(F8)' Onclick='press_delete(\""+this.ST_Press_Delete+"\")'>\n");
				if (this.b_DisplayUpdateBtn) PW_out.println("<input type='button' name='b_update' onfocus=clickbutton(this) class='pt9' value='修改(Alt+F11)' Onclick='press_update(\""+this.ST_Press_Update+"\")'>\n");
				}
			if (this.b_DisplayReturnBtn) PW_out.println("<input type='button' name='b_exit' onfocus=clickbutton(this) class='pt9' value='返回(F12)' Onclick='press_return(\""+this.ST_Press_Return+"\")'>\n");
			PW_out.println("</div>\n");
			//PW_out.println("</br>");
			
			PW_out.println("<div align='center'>\n");
			if (b_previous){
				PW_out.println("<input type='button' name='first' onfocus=clickbutton(this) class='pt9' value='首页(Home)' Onclick='press_first(\""+this.ST_Press_PageScroll+"\")'>\n");
				PW_out.println("<input type='button' name='previous' onfocus=clickbutton(this) class='pt9' value='前页(PageUp)' Onclick='press_previous(\""+this.ST_Press_PageScroll+"\")'>\n");
				}
			if (this.b_more){
				PW_out.println("<input type='button' name='next' onfocus=clickbutton(this) class='pt9' value='后页(PageDown)' Onclick='press_next(\""+this.ST_Press_PageScroll+"\")'>\n");
				PW_out.println("<input type='button' name='last' onfocus=clickbutton(this) class='pt9' value='末页(End)' Onclick='press_last(\""+this.ST_Press_PageScroll+"\")'>\n");
				}
			PW_out.println("</div>");
			//PW_out.println("</br>");
			}
		catch (Exception e){
			System.out.println(e.toString());
			}  
	} //end of function ShowButton  
}  //end of class
