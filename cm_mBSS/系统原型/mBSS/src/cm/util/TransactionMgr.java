/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.util;


import javax.naming.*;
import java.util.*;
import javax.transaction.*;


public class TransactionMgr {
    public TransactionMgr(){
        this.tx = this.getTX();
    }
    public void begin()throws Exception
    {
        this.tx.begin(); 
        
    }
    public void commit()throws Exception
    {
        this.tx.commit(); 
    }
    public void rollback()throws Exception
    {
       this.tx.rollback(); 
    }
    public void close(){}
    private UserTransaction tx ;
    
    private UserTransaction getTX()
    {
        UserTransaction utx = null; 
        try {
            
            utx = (UserTransaction) ctx.lookup("javax.transaction.UserTransaction");           
            
        } catch (Exception e) {
            e.printStackTrace(); 
        } 
        return utx; 
    }
    
    private static Context ctx = getInitialContext(); 
    private static Context getInitialContext()
	{
		Properties p = new Properties();
		p.put(Context.INITIAL_CONTEXT_FACTORY, "weblogic.jndi.TengahInitialContextFactory");
		p.put(Context.PROVIDER_URL, "t3://localhost:7001");

		try {
		
		    return new InitialContext(p);
		} catch(Exception e) {
		   e.printStackTrace(); 
		}
		return null; 
	}
}