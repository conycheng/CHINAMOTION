/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.exception;
public class CMException extends Exception{
    
    public String msg ;
    public int error_no ; 
    public Exception rootException ;
    
    public CMException(String msg)
    {
        super(msg);
        this.msg = msg;
    }
    public CMException(int no , String msg) 
    {
        super(msg);
        this.error_no = no ; 
        this.msg = msg;
    }
    public CMException(int no , String msg,Exception rootException) 
    {
        super(msg);
        this.error_no = no ; 
        this.msg = msg ;
        this.rootException = rootException ;
    }
    public String getErrMsg(){
    	if(this.msg == null || this.msg.equals("")){
    		
    	}
    	return this.msg;
    	
    }
}