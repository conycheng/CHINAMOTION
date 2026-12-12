/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;
/**
 * Function：      	公共页面上添加、删除、修改、查询等按钮处理数据时的共用模块
 * Parameter:         无
 * Origina Author:    钟学明
 * Origina Date:       2001/3/19
 * Update Author:	刘文锋
 * Update Date:		2001/4/2
 * Return Value：   无
 * Remark：				无
 **/

import client.cm.ebms.cmc.share.*;
import client.cm.*;

import java.util.*;
import java.net.*;
import java.io.*;

public class AprilVector extends CMCFraObj implements Serializable {

	public AprilVector() {
		}

//definde the find function
  public int find(Hashtable Hastable_Input,Vector Vector_Input){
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
					break;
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
  
//add a row into Hashtable
	public Hashtable add(Hashtable Hashtable_InPut,Vector Vector_InPut,boolean B_condiction){
		Hashtable Hashtable_temp = Hashtable_InPut;
		Hashtable Hashtable_return = new Hashtable();
		boolean B_temp=B_condiction;
		Vector Vector_temp = Vector_InPut;
		if (Vector_temp.isEmpty()) return Hashtable_temp;
		
		if (Hashtable_temp.isEmpty()){
			for (int j=0;j<Vector_temp.size();j++){
				Vector Vector_add=new Vector();
				String ST_element=new String();
				Integer Int_j=new Integer(j);
				ST_element=(String)Vector_temp.elementAt(j);
				Vector_add.add((String)ST_element);
				Hashtable_return.put((Integer)Int_j,(Vector)Vector_add);
				}
			return Hashtable_return;
		}
		else{
		  int location=0;
		  location=find(Hashtable_temp,Vector_temp);
		  if (location!=-1){
		     if (!B_temp) return Hashtable_temp;     //if the row which will be added is exist then return origin
		  }
    }
		
		for (int i=0;i<Hashtable_temp.size();i++){
			Integer Int_i=new Integer(i);            //Vector_Hash.size();
			Vector Vector_Hash =(Vector) Hashtable_temp.get((Integer)Int_i);
			String ST_add = (String) Vector_temp.elementAt(i);
			Vector_Hash.add((String)ST_add);
			Hashtable_return.put((Integer)Int_i,(Vector)Vector_Hash);		
			}
		return Hashtable_return;
	}

//delete a row from Hashtable
	public Hashtable delete(Hashtable Hashtable_InPut,Vector Vector_InPut){
    Hashtable Hashtable_temp=Hashtable_InPut;          //input Hashtable
		Hashtable Hashtable_return = new Hashtable();      //return Hashtable
		Vector Vector_temp = Vector_InPut;                 //input Vector
		if (Vector_temp.isEmpty()) return Hashtable_temp;
		if (Hashtable_temp.isEmpty()) return Hashtable_temp;
				
		int location=0;
		location=find(Hashtable_temp,Vector_temp);
		if (location==-1) return Hashtable_temp;     //if the row not exist then return origin
		  		
		for (int j=0;j<Hashtable_temp.size();j++){
			Integer Int_j=new Integer(j);
			Vector Vector_Hash=new Vector();
			Vector_Hash=(Vector)Hashtable_temp.get((Integer)Int_j);
      Vector_Hash.remove(location);
			Hashtable_return.put((Integer)Int_j,(Vector)Vector_Hash);
			}
	return Hashtable_return;
  }

//重载function--delete
	public Hashtable delete(Hashtable Hashtable_InPut,int input){
    Hashtable Hashtable_temp=Hashtable_InPut;          //input Hashtable		
		Hashtable Hashtable_return = new Hashtable();      //return Hashtable	
		int location=input;
		if (Hashtable_temp.isEmpty()) return Hashtable_temp;	
	
		for (int j=0;j<Hashtable_temp.size();j++){
			Integer Int_j=new Integer(j);
			Vector Vector_Hash=new Vector();
			Vector_Hash=(Vector)Hashtable_temp.get((Integer)Int_j);
      Vector_Hash.remove(location);
			Hashtable_return.put((Integer)Int_j,(Vector)Vector_Hash);
			}
	return Hashtable_return;
  }	
	
	
//update a row from Hashtable
	public Hashtable update(Hashtable Hashtable_InPut,Vector Vector_InPut1,Vector Vector_Input2){
    Hashtable Hashtable_temp=Hashtable_InPut;          //input Hashtable
		Hashtable Hashtable_return = new Hashtable();      //return Hashtable
		Vector Vector_old = Vector_InPut1;                 //the row which will be updated
		Vector Vector_new = Vector_Input2;                 //the value which will update
		if (Vector_old.isEmpty()) return Hashtable_temp;
		if (Hashtable_temp.isEmpty()) return Hashtable_temp;	
		
		int location=0;
		location=find(Hashtable_temp,Vector_old);
		if (location==-1) return Hashtable_temp;     //if the row not exist then return origin
		location=find(Hashtable_temp,Vector_new);
		if (location!=-1) return Hashtable_temp;     //if the new row exist then return origin
		  				
		for (int k=0;k<Hashtable_temp.size();k++){
			Integer Int_k=new Integer(k);
			Vector Vector_Hash=new Vector();
			Vector_Hash=(Vector)Hashtable_temp.get((Integer)Int_k);
      String ST_new=new String("");
      ST_new=(String)Vector_new.elementAt(k);
			Vector_Hash.set((int)location,(String)ST_new);
			Hashtable_return.put((Integer)Int_k,(Vector)Vector_Hash);
			}
	return Hashtable_return;
  }	

//重载function--update
	public Hashtable update(Hashtable Hashtable_InPut,int input,Vector Vector_Input2){
    Hashtable Hashtable_temp=Hashtable_InPut;          //input Hashtable
		Hashtable Hashtable_return = new Hashtable();      //return Hashtable

		int location=input;                                //the row number which will be updated
		Vector Vector_new = Vector_Input2;                 //the value which will update
		int location_new=-1;
		location_new=find(Hashtable_temp,Vector_new);
	  if (location_new!=-1) return Hashtable_temp;     //if the new row exist then return origin

		if (Hashtable_temp.isEmpty()) return Hashtable_temp;		
		
		for (int k=0;k<Hashtable_temp.size();k++){
			Integer Int_k=new Integer(k);
			Vector Vector_Hash=new Vector();
			Vector_Hash=(Vector)Hashtable_temp.get((Integer)Int_k);
      String ST_new=new String("");
      ST_new=(String)Vector_new.elementAt(k);
			Vector_Hash.set((int)location,(String)ST_new);
			Hashtable_return.put((Integer)Int_k,(Vector)Vector_Hash);
			}
	return Hashtable_return;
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
      AprilVector  AprilVector_test=new AprilVector();
     
      int find=0;
       
      Hashtable_result=AprilVector_test.update(Hashtable_test,V_col3,V_col4);
 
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