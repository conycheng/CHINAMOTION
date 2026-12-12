/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss;
public class ListObj {
	
	private String user;
	private String passwd;
	private int item ; 
	public ListObj(String user,String passwd){
		this.user = user;
		this.passwd = passwd ; 
		
	}
	public ListObj(int item , String user,String passwd){
		this.user = user;
		this.passwd = passwd ; 
		this.item = item ; 
	}
	
	public int getItem(){
		return this.item ; 	
	}
	public String getUser(){
		return this.user ; 	
	}
	
	public String getPasswd(){
		return this.passwd ; 	
	}
		
}
