/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.awt.*;
import symantec.itools.awt.BorderPanel;
import java.util.*;
import java.util.Properties;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.rmi.PortableRemoteObject;
import cm.ejb.controller.*;
import cm.util.Resultobj;
import cm.web.controller.WebClientController ; 
import java.awt.event.*;



public class UASDemo extends Panel implements ActionListener {
    public WebClientController wcc ;
    public  ClientDemo client;
    public DemoUI demoUI ;
    public INandOutput p_in_out = new INandOutput();
    public UASDemo(java.awt.Container parent){
        this.demoUI = (DemoUI)parent ; 
        wcc = new WebClientController();
        wcc.init(); 
        client = new ClientDemo(this);
        client.setBounds(10,10, 700, 200);
        this.add(client);
        p_in_out.setBounds(10,220, 700, 280);
        this.add(p_in_out);
        
		setLayout(null);
		setSize(800,500);		
	}
	
	public void actionPerformed(ActionEvent e){
    
    }
    
    	
	    
	
	
	
	
	
}