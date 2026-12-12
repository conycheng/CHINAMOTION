/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;
/**
 * Function：      	公共页面上添加、删除、修改、查询等按钮处理数据时的共用模块
 * Parameter:       无
 * Origina Author:  章桂华
 * Origina Date:    2001/3/19
 * Update Author:   钟学明
 * Update Date:     2002/3/25
 * Return Value：   无
 * Remark：					无
 **/
import client.cm.ebms.cmc.share.*;
import client.cm.*;

import java.util.*;
import java.net.*;
import java.io.*;
import java.io.Serializable;
import javax.servlet.*;
import javax.servlet.http.*;

public class VectorOprate  extends CMCFraObj implements Serializable{
	public Hashtable Hashtable_delete;
	public Hashtable Hashtable_select;
  public HttpServletRequest Request;//Request-----jsp页面里的request对象
	
	public void init(HttpServletRequest request1){
		this.Request=request1;
		Hashtable_delete=null;
		Hashtable_select=null;
		}

	public VectorOprate() {
		}

	public VectorOprate(HttpServletRequest req) {
		init(req);
		}

/**Function	:	getSelectRow-----设置增加按扭提交的页面
	*Parameter:	int i-----i>=0,选种的行数
	*Result:		
**/		
 public Hashtable getSelectHash(){
 	return this.Hashtable_select;
	}

/**Function	:	getSelectRow-----设置增加按扭提交的页面
	*Parameter:	int i-----i>=0,选种的行数
	*Result:		
**/		
 public Vector getSelectRow(int i_Row){
	HttpSession mysession=this.Request.getSession();
	Vector V1=null;
	Hashtable Hashtable_Value = (Hashtable)mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
	Hashtable_Value = Translation.Hashtable_ColToRow(Hashtable_Value);
	if (i_Row < Hashtable_Value.size()) {
		V1=(Vector)Hashtable_Value.get(new Integer(i_Row));
		int i_Count = 0;
		if (Hashtable_select==null) Hashtable_select=new Hashtable();
			else i_Count = Hashtable_select.size();
		Hashtable_select.put(new Integer(i_Count),V1);
		}
	return V1;
	}

/**Function	:	VectorOprate.getDelHashRst-----得到删除后的Hash表(以列为单位)
	*Parameter:	
	*Result:		Hashtable(以列为单位)
**/
	public Hashtable getDelHashRst(){
		return this.Hashtable_delete;
		}
	
/**Function	:	find-----在哈希表中查找指定内容的行的位置
  *Parameter:	Hastable_Input-----要查找的哈希表
	*Parameter:	Vector_InPut-----要查找的内容
 	*Result:		int----返回的位置号
**/
  private int find(Hashtable Hastable_Input,Vector Vector_Input){
    Hashtable Hastable_temp=Hastable_Input;
    Vector Vector_temp=Vector_Input;
  	if (Hastable_temp.isEmpty()) return -1;
  	if (Vector_temp.isEmpty()) return -1;    
    Vector Vector_hash=new Vector();
    Vector Vector_find=new Vector(); 
    String ST_in=new String("");
    Integer Int_i=new Integer(0);
    Integer Int_j=new Integer(0);
   	int location=-1,location_old=-1,j=0,i=0;
    Vector_hash=(Vector)Hastable_temp.get((Integer)Int_i);
 		ST_in=(String)Vector_temp.elementAt(0);
 		//while(j<Vector_hash.size()){
 		for (j=0;j<Vector_hash.size();j++){
		  location=Vector_hash.indexOf((String)ST_in,j);
		  if (location!=-1 && location!=location_old) {
  	  	Integer Int_location=new Integer(location);
		    Vector_find.add((Integer)Int_location);
		    location_old=location;
	   	}
	  }
 	  if (Vector_find.isEmpty()) return -1; 	 
    for (j=1;j<Hastable_temp.size();j++){
    	Int_j=new Integer(j);
			Vector_hash=(Vector)Hastable_temp.get((Integer)Int_j);
			ST_in=(String)Vector_temp.elementAt(j);
		  for (i=Vector_find.size()-1;i>=0;i--){
		  	Integer Int_find=new Integer(0);
		  	int find=-1;
		  	Int_find=(Integer)Vector_find.elementAt(i);
		  	find=Int_find.intValue();
				String String_Tmp1=(String)Vector_hash.elementAt(find);
				if (!String_Tmp1.equals(ST_in)) {
					Vector_find.remove(i);
				}
			}
		}
    if (Vector_find.isEmpty()){
      return -1;
    }
    else{
      Integer Int_first=new Integer(0);
      int first;
      Int_first=(Integer)Vector_find.firstElement();
      first=Int_first.intValue();
      return first;
    }
		
  }
  
/**Function	:	VectorOprate.add-----在哈希表里加入一行
  *Parameter:	Vector_InPut-----加入的内容，放在一个Vector内，
  *Parameter:	b_condiction-----true为即使有相同内容的行也增加，false为如果存在相同内容的行不加
	*Result:		给session中的哈希表增加一行
**/
	public void add(Vector Vector_InPut,boolean b_condiction){
		HttpSession mysession=this.Request.getSession();
		Hashtable Hashtable_old = (Hashtable)mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
		if (Hashtable_old==null){
			 Hashtable_old = new Hashtable();
		}

		Hashtable Hashtable_Bak_Old = (Hashtable)Hashtable_old.clone();
		Hashtable_Bak_Old = Translation.Hashtable_ColToRow(Hashtable_Bak_Old);
		
		Hashtable Hashtable_new = new Hashtable();
		boolean b_con=b_condiction;
		Vector Vector_add = Vector_InPut;
		if (Vector_add.isEmpty()){
				Hashtable_new=Hashtable_old;
				mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_new);
				return;
		}
		
		if (Hashtable_old.isEmpty()){
				for (int j=0;j<Vector_add.size();j++){
				    Vector Vector_temp=new Vector();					
						String ST_element=new String();
						ST_element=(String)Vector_add.elementAt(j);
						Vector_temp.add((String)ST_element);
						Hashtable_new.put(new Integer(j),(Vector)Vector_temp);
				}
		    mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_new);
				return;				
	  }
		else{
		  int location=0;
		  location=find(Hashtable_old,Vector_add);
		  if (location!=-1){
		     if (!b_con) {      //if the row which will be added is exist then return origin
		        Hashtable_new = Hashtable_old;
		        mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_new);
						return;		        
		     } 
		  }
    }
		
		for (int i=0;i<Hashtable_old.size();i++){
			Integer Int_i=new Integer(i);            //Vector_Hash.size();
			Vector Vector_hash =(Vector) Hashtable_old.get((Integer)Int_i);
			String ST_add = (String) Vector_add.elementAt(i);
			Vector_hash.add(0,(String)ST_add);
			Hashtable_new.put((Integer)Int_i,(Vector)Vector_hash);		
		}
		mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_new);
		Hashtable_Bak_Old = Translation.Hashtable_ColToRow(Hashtable_Bak_Old);
		mysession.setAttribute("cm.ebms.cmc.Hashtable_old",Hashtable_Bak_Old);
		return;
	}

/**Function	:	VectorOprate.delete-----在哈希表中删除指定的值
	*Parameter:	Vector_InPut-----要删除的值
 	*Result:		
**/
	public void delete(Vector Vector_InPut){
		HttpSession mysession=this.Request.getSession();
		Hashtable Hashtable_old = (Hashtable)mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
		if (Hashtable_old==null){
			 Hashtable_old = new Hashtable();
		}
		Hashtable Hashtable_Bak_Old = (Hashtable)Hashtable_old.clone();
		Hashtable_Bak_Old = Translation.Hashtable_ColToRow(Hashtable_Bak_Old);
		
		if (Hashtable_delete==null) {
			Hashtable_delete=new Hashtable();
			for (int k=0;k<Hashtable_old.size();k++){
				Vector Vector_delete=new Vector();
				Hashtable_delete.put(new Integer(k),Vector_delete);
				}
			}

		Hashtable Hashtable_new = new Hashtable();
		Vector Vector_delete = Vector_InPut;		
		if (Vector_delete.isEmpty()) {
			 Hashtable_new = Hashtable_old;
			 mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_new);
			 return;
		}
		if (Hashtable_old.isEmpty()) return;
		int location=0;
		location=find(Hashtable_old,Vector_delete);
		if (location==-1) return;     //if the row not exist then return origin

		  		
		for (int j=0;j<Hashtable_old.size();j++){
			Integer Int_j=new Integer(j);
			Vector Vector_hash=new Vector();
			Vector_hash=(Vector)Hashtable_old.get((Integer)Int_j);
			
			Vector Vector_delete_Tmp=(Vector)Hashtable_delete.get(new Integer(j));
			Vector_delete_Tmp.add((String)Vector_hash.elementAt(location));
			Hashtable_delete.put(new Integer(j),Vector_delete_Tmp);
			
      Vector_hash.remove(location);
			Hashtable_new.put((Integer)Int_j,(Vector)Vector_hash);
		}
		mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_new);
		Hashtable_Bak_Old = Translation.Hashtable_ColToRow(Hashtable_Bak_Old);
		mysession.setAttribute("cm.ebms.cmc.Hashtable_old",Hashtable_Bak_Old);
	  return;
  }

/**Function	:	VectorOprate.delete-----在哈希表中删除指定的行
  *Parameter:	Hastable_Input-----要删除的哈希表
	*Parameter:	input-----要删除的行,注意:从0顺序排列
 	*Result:		
**/
	public void delete(int input){
		HttpSession mysession=this.Request.getSession();
		Hashtable Hashtable_old = (Hashtable)mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
		if (Hashtable_old==null){
			 Hashtable_old = new Hashtable();
		}
		if (Hashtable_delete==null) {
			Hashtable_delete=new Hashtable();
			for (int k=0;k<Hashtable_old.size();k++){
				Vector Vector_delete=new Vector();
				Hashtable_delete.put(new Integer(k),Vector_delete);
				}
			}

		Hashtable Hashtable_Bak_Old = (Hashtable)Hashtable_old.clone();
		Hashtable_Bak_Old = Translation.Hashtable_ColToRow(Hashtable_Bak_Old);
		Hashtable Hashtable_new = new Hashtable();
		
		int location=input;
		if (Hashtable_old.isEmpty()) return;	
	
		for (int j=0;j<Hashtable_old.size();j++){
			Integer Int_j=new Integer(j);
			Vector Vector_hash=new Vector();
			Vector_hash=(Vector)Hashtable_old.get((Integer)Int_j);

			Vector Vector_delete_Tmp=(Vector)Hashtable_delete.get(new Integer(j));
			Vector_delete_Tmp.add((String)Vector_hash.elementAt(location));
			Hashtable_delete.put(new Integer(j),Vector_delete_Tmp);
			
      Vector_hash.remove(location);
			Hashtable_new.put((Integer)Int_j,(Vector)Vector_hash);
		}
	  mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_new);
		Hashtable_Bak_Old = Translation.Hashtable_ColToRow(Hashtable_Bak_Old);
		mysession.setAttribute("cm.ebms.cmc.Hashtable_old",Hashtable_Bak_Old);
	  return;
  }	
	
	
/**Function	:	VectorOprate.delete-----在哈希表中更新指定的值的行
	*Parameter:	Vector_InPut1-----要更新的行的原值
	*Parameter:	Vector_InPut1-----要更新的行的新值
 	*Result:		
**/
	public void update(Vector Vector_InPut1,Vector Vector_Input2){
		HttpSession mysession=this.Request.getSession();
		Hashtable Hashtable_old = (Hashtable)mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
		if (Hashtable_old==null){
			 Hashtable_old = new Hashtable();
		}
			
		Hashtable Hashtable_Bak_Old = (Hashtable)Hashtable_old.clone();
		Hashtable_Bak_Old = Translation.Hashtable_ColToRow(Hashtable_Bak_Old);
		Hashtable Hashtable_new = new Hashtable();
		Vector Vector_old = Vector_InPut1;                 //the row which will be updated
		Vector Vector_new = Vector_Input2;                 //the value which will update
		
		if (Vector_old.isEmpty()) return;
		if (Hashtable_old.isEmpty()) return;	
		
		int location=0;
		location=find(Hashtable_old,Vector_old);
		if (location==-1) return;                     //if the row not exist then return origin
		location=find(Hashtable_old,Vector_new);
		if (location!=-1) return;                     //if the new row exist then return origin
		  				
		for (int k=0;k<Hashtable_old.size();k++){
			Integer Int_k=new Integer(k);
			Vector Vector_hash=new Vector();
			Vector_hash=(Vector)Hashtable_old.get((Integer)Int_k);
      String ST_new=new String("");
      ST_new=(String)Vector_new.elementAt(k);
			Vector_hash.set((int)location,(String)ST_new);
			Hashtable_new.put((Integer)Int_k,(Vector)Vector_hash);
		}
	  mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_new);
		Hashtable_Bak_Old = Translation.Hashtable_ColToRow(Hashtable_Bak_Old);
		mysession.setAttribute("cm.ebms.cmc.Hashtable_old",Hashtable_Bak_Old);
	  return;
  }	

/**Function	:	VectorOprate.update-----在哈希表中更新指定行的值
	*Parameter:	Vector_InPut1-----要更新的行的位置
	*Parameter:	Vector_InPut1-----要更新的行的新值
 	*Result:		
**/
	public void update(int input,Vector Vector_Input2){
		HttpSession mysession=this.Request.getSession();
		Hashtable Hashtable_old = (Hashtable)mysession.getAttribute("cm.ebms.cmc.Hashtable_save");
		if (Hashtable_old==null){
			 Hashtable_old = new Hashtable();
		}
			
		Hashtable Hashtable_Bak_Old = (Hashtable)Hashtable_old.clone();
		Hashtable_Bak_Old = Translation.Hashtable_ColToRow(Hashtable_Bak_Old);	
		Hashtable Hashtable_new = new Hashtable(); 
		int location=input;                                //the row number which will be updated
		Vector Vector_new = Vector_Input2;                 //the value which will update
		
		int location_new=-1;
		location_new=find(Hashtable_old,Vector_new);
	  if (location_new!=-1) return;                      //if the new row exist then return origin

		if (Hashtable_old.isEmpty()) return;
		
		for (int k=0;k<Hashtable_old.size();k++){
			Integer Int_k=new Integer(k);
			Vector Vector_hash=new Vector();
			Vector_hash=(Vector)Hashtable_old.get((Integer)Int_k);
      String ST_new=new String("");
      ST_new=(String)Vector_new.elementAt(k);
			Vector_hash.set((int)location,(String)ST_new);
			Hashtable_new.put((Integer)Int_k,(Vector)Vector_hash);
		}
	  mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_new);
		Hashtable_Bak_Old = Translation.Hashtable_ColToRow(Hashtable_Bak_Old);
		mysession.setAttribute("cm.ebms.cmc.Hashtable_old",Hashtable_Bak_Old);
	  return;
  }		

/**Function	:	VectorOprate.Rollback-----取消上次操作(主要是防止对数据库提交不成功)
  *Parameter:	
 	*Result:		
**/
	public void Rollback(){
		HttpSession mysession=this.Request.getSession();
		Hashtable Hashtable_old = (Hashtable)mysession.getAttribute("cm.ebms.cmc.Hashtable_old");
		if (Hashtable_old==null){
			 Hashtable_old = new Hashtable();
		}
		mysession.setAttribute("cm.ebms.cmc.Hashtable_save",Hashtable_old);
		return;
	}

/*
//调试本例
	  public static void main(String args[]) {
	  	Hashtable Hashtable_test=new Hashtable();
	  	Hashtable Hashtable_result=new Hashtable();
	  	Vector V_col1=new Vector();
	  	Vector V_col2=new Vector();	  
	  	Vector V_col3=new Vector();	
	  	Vector V_col4=new Vector();	
	  	String ST_i1 = new String("col-1");
	  	String ST_j1 = new String("col-2");
	  	String ST_i2 = new String("row-1");
	  	String ST_j2 = new String("row-2");
	  	V_col1.addElement((String) ST_i1);
	  	V_col1.addElement((String) ST_j1);
	  	V_col2.addElement((String) ST_i2);
	  	V_col2.addElement((String) ST_j2);	
	  	V_col3.addElement((String) "col-2");
	  	V_col3.addElement((String) "row-2");	
	    V_col4.addElement((String) "88");
	    V_col4.addElement((String) "99");

//System.out.println("V_col1.old size() is "+V_col1.size());
//System.out.println("V_col2.old size() is "+V_col2.size());
	  	Integer i1=new Integer(0);
	  	Integer i2=new Integer(1);
			Hashtable_test.put((Object)i1,(Object)V_col1);	  		  	  	
	  	Hashtable_test.put((Object)i2,(Object)V_col2);	  		  	  	
      VectorOprate  VectorOprate_test=new VectorOprate();
     
      int find=0;
       
      Hashtable_result=VectorOprate_test.update(Hashtable_test,V_col3,V_col4);
 
      Vector Vector_see1 = new Vector();
      Vector Vector_see2 = new Vector();      
      Vector_see1=(Vector)Hashtable_result.get((Object)i1);
      Vector_see2=(Vector)Hashtable_result.get((Object)i2);
      
      String ST_new=new String("");
      for (int i=0;i<Vector_see1.size();i++){
      	ST_new=(String)Vector_see1.elementAt(i);
        System.out.println("Vector_see1.elementAt("+i+") is "+ST_new);
      }
 
      for (int i=0;i<Vector_see2.size();i++){
      	ST_new=(String)Vector_see2.elementAt(i);
        System.out.println("Vector_see2.elementAt("+i+") is "+ST_new);
      } 
   }    
*/
}