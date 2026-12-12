/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import symantec.itools.awt.*;
import java.awt.*;
public class ServerConf extends BorderPanel{
    public String server_ip ;
    public String server_port ; 
    private DemoUI parent ; 
    public ServerConf(Container parent) {
        this.parent = (DemoUI) parent;
        vcInit();
    }
	// The following function is a placeholder for control initialization.
	// You should call this function from a constructor or initialization function.
	public void vcInit() {
		//{{INIT_CONTROLS
		try {
			setLabel("服务连接配置");
		}
		catch(java.beans.PropertyVetoException e) { }
		try {
			setAlignStyle(ServerConf.ALIGN_RIGHT);
		}
		catch(java.beans.PropertyVetoException e) { }
		setLayout(null);
		setSize(754,407);
		label1.setText("认证服务器地址");
		add(label1);
		label1.setBounds(204,72,99,24);
		add(textField1);
		textField1.setText("[REDACTED_IP]");
		textField1.setBounds(312,72,154,24);
		label2.setText("端口号");
		label2.setAlignment(java.awt.Label.RIGHT);
		add(label2);
		label2.setBounds(204,108,72,22);
		add(textField2);
		textField2.setText("7001");
		textField2.setBounds(312,108,156,23);
		button1.setLabel("连接");
		button1.addActionListener(new SymAction());
		add(button1);
		button1.setBackground(java.awt.Color.lightGray);
		button1.setBounds(240,156,72,28);
		button2.setLabel("重写");
		add(button2);
		button2.setBackground(java.awt.Color.lightGray);
		button2.setBounds(324,156,75,29);
		//}}
	}
	
    
	//{{DECLARE_CONTROLS
	java.awt.Label label1 = new java.awt.Label();
	java.awt.TextField textField1 = new java.awt.TextField();
	java.awt.Label label2 = new java.awt.Label();
	java.awt.TextField textField2 = new java.awt.TextField();
	java.awt.Button button1 = new java.awt.Button();
	java.awt.Button button2 = new java.awt.Button();
	//}}

	class SymAction implements java.awt.event.ActionListener
	{
		public void actionPerformed(java.awt.event.ActionEvent event)
		{
			Object object = event.getSource();
			
			if (object == button1){
				button1_ActionPerformed(event);
			}
			else if (object == button2)
				button2_ActionPerformed(event);
		}
	}

	void button1_ActionPerformed(java.awt.event.ActionEvent event)
	{
		// to do: code goes here.
		this.parent.setCursor(Cursor.WAIT_CURSOR);
		try {
		    String server_ip = this.textField1.getText();
		    String server_port = this.textField2.getText();
		    //parent.aPanel.initConnection(server_ip, server_port);
		}catch(Exception ee) {
		    ee.printStackTrace();
		} finally {
		    this.parent.setCursor(Cursor.DEFAULT_CURSOR);
		}
		
			 
	}

	void button2_ActionPerformed(java.awt.event.ActionEvent event)
	{
		// to do: code goes here.
		
		this.textField1.setText("");
		this.textField2.setText("");
			 
	}
}