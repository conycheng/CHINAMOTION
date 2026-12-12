/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.awt.*;
import com.symantec.itools.awt.DateMaskedField;
import symantec.itools.awt.InvisibleHTMLLink;
import symantec.itools.awt.StatusBar;
public class TestFrame extends Frame{
    public TestFrame(){
        setSize(500,400);
        this.setVisible(true);
    
		//{{INIT_CONTROLS
		setLayout(null);
		setSize(430,270);
		setVisible(false);
		button1.setLabel("button");
		add(button1);
		button1.setBackground(java.awt.Color.lightGray);
		button1.setBounds(96,48,123,37);
		add(textField1);
		textField1.setBounds(96,108,166,39);
		radioButton1.setCheckboxGroup(Group1);
		radioButton1.setLabel("radiobutton");
		add(radioButton1);
		radioButton1.setBounds(336,60,100,40);
		dateMaskedField1.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.TEXT_CURSOR));
		add(dateMaskedField1);
		dateMaskedField1.setBounds(96,168,184,34);
		add(invisibleHTMLLink1);
		invisibleHTMLLink1.setBounds(96,216,68,37);
		try {
			statusBar1.setStatusText("test");
		}
		catch(java.beans.PropertyVetoException e) { }
		try {
			statusBar1.setStatusTextColor(java.awt.Color.red);
		}
		catch(java.beans.PropertyVetoException e) { }
		add(statusBar1);
		statusBar1.setBounds(36,228,372,40);
	
		setTitle("Untitled");
		//}}
	
		//{{REGISTER_LISTENERS
		SymKey aSymKey = new SymKey();
		textField1.addKeyListener(aSymKey);
		//}}
	}
	//{{DECLARE_CONTROLS
	java.awt.Button button1 = new java.awt.Button();
	java.awt.TextField textField1 = new java.awt.TextField();
	java.awt.Checkbox radioButton1 = new java.awt.Checkbox();
	java.awt.CheckboxGroup Group1 = new java.awt.CheckboxGroup();
	com.symantec.itools.awt.DateMaskedField dateMaskedField1 = new com.symantec.itools.awt.DateMaskedField();
	symantec.itools.awt.InvisibleHTMLLink invisibleHTMLLink1 = new symantec.itools.awt.InvisibleHTMLLink();
	symantec.itools.awt.StatusBar statusBar1 = new symantec.itools.awt.StatusBar();
	//}}
	//{{DECLARE_MENUS
	//}}

	class SymKey extends java.awt.event.KeyAdapter
	{
		public void keyPressed(java.awt.event.KeyEvent event)
		{
			Object object = event.getSource();
			if (object == textField1)
				textField1_KeyPressed(event);
		}
	}

	void textField1_KeyPressed(java.awt.event.KeyEvent event)
	{
		// to do: code goes here.
			 
	}
}