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

public class Money_Upper{
    public String ST_Money_Upper;
    public double d_Money_Lower=0.00;
    
		public Money_Upper(double d_Input){
			this.d_Money_Lower=d_Input;
		}

		public void setMoney_Lower(double d_Input){
			this.d_Money_Lower=d_Input;
	  }
	
		public String UppertoLower(){
			double d_Lower=this.d_Money_Lower;
			String ST_return=new String("");
			String ST_dx=new String("");
			String ST_olddx=new String("");
			String ST_dw=new String("");
			String ST_sz=new String("");
			String ST_Lower=new String("");
			int i_len=0,i_zslen=0,i=0,pos=0;
			ST_Lower=Double.toString(d_Lower);
			pos=ST_Lower.indexOf('.',0);   //找小数点位置

			if (pos==-1){
				ST_Lower +='.';       //若没小数点则加上
				i_len=ST_Lower.length();
			  pos=i_len;
			}
			else{
			  i_len=ST_Lower.length();
			}

			pos=pos+1;
			
			switch (i_len - pos){
				case 0:
			      i_zslen=i_len - 1;     //小数点前位数
				case 1:
			      i_zslen=i_len - 2;     //小数点前位数
				case 2:
			      i_zslen=i_len - 3;     //小数点前位数
			}

			for (i=1;i<=i_len;i++){
System.out.println("=======================");
				ST_sz=ST_Lower.substring(i-1,i);
				if (ST_sz.equals("1"))  ST_dx="壹";
				if (ST_sz.equals("2"))	ST_dx="贰";
				if (ST_sz.equals("3"))  ST_dx="叁";
				if (ST_sz.equals("4"))  ST_dx="肆";
				if (ST_sz.equals("5"))	ST_dx="伍";
				if (ST_sz.equals("6"))	ST_dx="陆";
				if (ST_sz.equals("7"))	ST_dx="柒";
				if (ST_sz.equals("8"))	ST_dx="捌";
				if (ST_sz.equals("9"))	ST_dx="玖";
				if (ST_sz.equals("0"))	ST_dx="零";
				if (ST_sz.equals("."))	ST_dx="";

				switch (i_zslen-i+1){
					case 8:
						ST_dw="仟";
						break;
					case 7:       
						ST_dw="佰";
						break;
					case 6:       
						ST_dw="拾";
						break;
					case 5:
						ST_dw="万";
						break;
					case 4:     
						ST_dw="仟";
						break;
					case 3:     
						ST_dw="佰";
						break;
					case 2:     
						ST_dw="拾";
						break;
					case 1:     
						ST_dw="元";
						break;
					case 0:
						ST_dw="";
						break;
					case -1:
						ST_dw="角";
						break;
					case -2:
						ST_dw="分";
				}

				if (ST_dx.equals("零")){
				   if (ST_olddx.equals("零")){
							ST_dx="";
							if ((i_zslen-i+1!=1)&&(i_zslen-i+1!=5)&&(i_zslen-i+1!=-1)){
									ST_dw="";
							}
					 }
					 else{
							if ((i_zslen-i+1!=1)&&(i_zslen-i+1!=5)&&(i_zslen-i+1!=-1)){
  								ST_dw="";
							}					 
					 }
				}
				
				if (i_zslen-i+1==1){
					if (ST_dx.equals("零")) ST_dx="";
				}
				if (i_zslen-i+1==-1){
					if (ST_dx.equals("")) ST_dx="零";
				}

				ST_return+=ST_dx+ST_dw; 
				if (ST_dx.equals("")) ST_olddx="零";
				else ST_olddx=ST_dx;
			}	 //end of for
			return ST_return;
   }  //end of function UppertoLower


//调试本例
	  public static void main(String args[]) {
	  	Money_Upper zxm=new Money_Upper(50300.05);
      String ST_out=zxm.UppertoLower();
      System.out.println(ST_out);
	  }
	  
}  //end of class