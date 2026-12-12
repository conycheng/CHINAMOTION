/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.awt.*;
import symantec.itools.awt.*;
import java.util.*;
import cm.web.controller.event.*;
public class ClientDemo extends BorderPanel {
    UASDemo parent;
    public ClientDemo(UASDemo parent){
        this.parent = parent ; 
        vcInit();
    
		//{{REGISTER_LISTENERS
		SymAction lSymAction = new SymAction();
		button1.addActionListener(lSymAction);
		//}}
	}
	// The following function is a placeholder for control initialization.
	// You should call this function from a constructor or initialization function.
	public void vcInit() {
		//{{INIT_CONTROLS
		setLayout(null);
		setSize(435,183);
		label1.setText("Service Bean ");
		add(label1);
		label1.setBounds(84,24,72,24);
		label2.setText("Methods");
		add(label2);
		label2.setBounds(84,60,62,24);
		textField1.setText("cm.mbss.business.domain.account.AccountServ");
		textField2.setText("qry_AccountByNo");
		add(textField1);
		textField1.setBounds(168,24,178,19);
		add(textField2);
		textField2.setBounds(168,60,180,17);
		button1.setLabel("运行");
		add(button1);
		button1.setBackground(java.awt.Color.lightGray);
		button1.setBounds(108,144,71,23);
		button2.setLabel("重填");
		add(button2);
		button2.setBackground(java.awt.Color.lightGray);
		button2.setBounds(204,144,74,24);
		choice1.addItem("java.util.Vector");
		choice1.addItem("cm.util.Resultobj");
		choice1.addItem("java.lang.String");
		choice1.addItem("java.lang.String[]");
		choice1.addItem("java.util.HashMap");
		choice1.addItem("java.util.Hashtable");
		add(choice1);
		choice1.select("java.lang.String");
		choice1.setBounds(168,84,178,21);
		label3.setText("参数类型");
		add(label3);
		label3.setBounds(84,84,76,18);
		radioButton1.setCheckboxGroup(Group1);
		radioButton1.setLabel("按结果集显示");
		add(radioButton1);
		radioButton1.setBounds(168,108,100,28);
		radioButton2.setCheckboxGroup(Group1);
		radioButton2.setLabel("按向量显示");
		radioButton2.setState(true);
		add(radioButton2);
		radioButton2.setBounds(288,108,100,24);
		sss.setText("结果显示方式");
		add(sss);
		sss.setForeground(java.awt.Color.black);
		sss.setBounds(84,108,70,21);
		//}}
	}
	
	//{{DECLARE_CONTROLS
	java.awt.Label label1 = new java.awt.Label();
	java.awt.Label label2 = new java.awt.Label();
	java.awt.TextField textField1 = new java.awt.TextField();
	java.awt.TextField textField2 = new java.awt.TextField();
	java.awt.Button button1 = new java.awt.Button();
	java.awt.Button button2 = new java.awt.Button();
	java.awt.Choice choice1 = new java.awt.Choice();
	java.awt.Label label3 = new java.awt.Label();
	java.awt.Checkbox radioButton1 = new java.awt.Checkbox();
	java.awt.CheckboxGroup Group1 = new java.awt.CheckboxGroup();
	java.awt.Checkbox radioButton2 = new java.awt.Checkbox();
	java.awt.Label sss = new java.awt.Label();
	//}}

	class SymAction implements java.awt.event.ActionListener
	{
		public void actionPerformed(java.awt.event.ActionEvent event)
		{
			Object object = event.getSource();
			if (object == button1)
				button1_ActionPerformed(event);
		}
	}

	void button1_ActionPerformed(java.awt.event.ActionEvent event)
	{
		// to do: code goes here.
		this.parent.demoUI.setCursor(Cursor.WAIT_CURSOR);
		try {
		GeneralEvent generalEvent = new GeneralEvent();
		String objName = this.textField1.getText();
		String methods = this.textField2.getText();
		generalEvent.setActionName(objName);
		generalEvent.setActionBehave(methods);
		
		String para_type = this.choice1.getSelectedItem();
		String para_value = parent.p_in_out.t_in.getText();
		    
		if(para_type.equals("java.lang.String[]")){
	        java.util.StringTokenizer token = new StringTokenizer(para_value,"|");
	        int count = token.countTokens();
	        String []para = new String[count];
	        int i = 0;
	        while(token.hasMoreElements()){
	            
	            para[i] = (String)token.nextElement();
	            i++ ; 
	            System.out.println("temp : " + para[i]);
	        }
		}else if(para_type.equals("java.lang.String")){
		    generalEvent.setDataObject(para_value);
		}else if(para_type.equals("cm.util.Resultobj")){
		    cm.util.Resultobj re = new cm.util.Resultobj();
		    re.setStatus(0);
		    
		    java.util.StringTokenizer token = new StringTokenizer(para_value,"|");
	        while(token.hasMoreElements()){
	                
	            String temp = (String)token.nextElement();
	            re.addElement(temp);
	            System.out.println("temp : " + temp);
	        }
	        generalEvent.setDataObject(re);
		}else if(para_type.equals("java.util.Vector")){
		    
		    java.util.StringTokenizer token = new StringTokenizer(para_value,"|");
		    Vector v = new Vector();
		    
	        while(token.hasMoreElements()){
	            
	            String temp = (String)token.nextElement();
	            v.addElement(temp);
	            System.out.println("temp : " + temp);
	        }
	        generalEvent.setDataObject(v);
		}else if(para_type.equals("java.util.HashMap"))
		{
		    java.util.HashMap map = new java.util.HashMap();
		    java.util.StringTokenizer token = new StringTokenizer(para_value,"|");
		    while(token.hasMoreElements()){
	            String temp = (String)token.nextElement();
	            int pos = temp.indexOf("=");
	            String key = temp.substring(0,pos);
	            String value = temp.substring(pos+1);
	            System.out.println(key + " : " + value);
	            map.put(key,value);
	            
	        }
	        generalEvent.setDataObject(map);
		    
		}else if( para_type.equals("java.util.Hashtable")){
		    
		    java.util.Hashtable map = new java.util.Hashtable();
		    java.util.StringTokenizer token = new StringTokenizer(para_value,"|");
		    while(token.hasMoreElements()){
	            String temp = (String)token.nextElement();
	            int pos = temp.indexOf("=");
	            String key = temp.substring(0,pos);
	            String value = temp.substring(pos+1);
	            System.out.println("temp : " + temp);
	            map.put(key,value);
	            
	        }
            generalEvent.setDataObject(map);
		    
		}
		
		cm.util.Resultobj res = parent.wcc.handleEvent(generalEvent);
		this.fillOut(res);
		} catch (Exception ee) {
		    ee.printStackTrace();
		} finally {
		    this.parent.demoUI.setCursor(Cursor.DEFAULT_CURSOR);
		} 
			 
	}
	private void fillOut(cm.util.Resultobj res) throws Exception{
	    String str = "";
	    if(res.getStatus()==0){
	        str += " 处理成功!\n";
	        
	    }else {
	        str += " 处理失败！失败原因：" + res.getErrMessage() + "\n";
	    }
	    if(this.radioButton1.getState()){
	        int rows = res.getRows();
            int cols = res.getCols();        	    
	        for(int i=0;i<rows;i++) {
    	        for(int j=0;j<cols;j++){
    	            str += res.getCell(j,i) + "\n";
    	        }
	        }
	    }else if(this.radioButton2.getState()){
	        int size = res.size();
	        for(int i=0;i<size;i++){
	            Object obj = res.get(i);
	            str += obj.toString() + "\n";
	        }
	    }
	    this.parent.p_in_out.t_out.setText(str);
	}
	
}