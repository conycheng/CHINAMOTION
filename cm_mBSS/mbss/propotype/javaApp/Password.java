/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class Password extends Panel implements ActionListener{

	public Password(MBSS parent) {
        this.parent=parent;

		//{{INIT_CONTROLS
		setLayout(null);
//		addNotify();
		resize(580,450);
		setBackground(new Color(12632256));
		borderPanel1 = new Panel();
		borderPanel1.setLayout(new CardLayout(0,0));
		borderPanel1.reshape(12,24,372,264);
		add(borderPanel1);

		keyPressManagerPanel1 = new Panel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,367,259);

		borderPanel1.add("4",keyPressManagerPanel1);

		t_operator = new java.awt.TextField(8);
		t_operator.reshape(36,96,238,25);
		keyPressManagerPanel1.add(t_operator);
		t_password = new java.awt.TextField(8);
		t_password.setEchoCharacter('*');
		t_password.reshape(36,156,238,25);
		keyPressManagerPanel1.add(t_password);
		b_logOn = new java.awt.Button("登录");
		b_logOn.reshape(36,204,153,34);
		b_logOn.setFont(new Font("Dialog", Font.BOLD, 14));
		b_logOn.addActionListener(this);
		keyPressManagerPanel1.add(b_logOn);
		label2 = new java.awt.Label("操作员：",Label.RIGHT);
		label2.reshape(34,72,60,23);
		keyPressManagerPanel1.add(label2);
		label3 = new java.awt.Label("口令：");
		label3.reshape(46,130,46,24);
		keyPressManagerPanel1.add(label3);

        label3D1 = new Label();
		label3D1.reshape(36,12,298,42);
		label3D1.setFont(new Font("Dialog", Font.BOLD, 24));
		label3D1.setText("人员登录");
		keyPressManagerPanel1.add(label3D1);
		//}}
		//init();

        t_operator.requestFocus();

		//{{INIT_MENUS
		//}}
	}

	public void actionPerformed(ActionEvent e){
		//MBSS.mbss.setCursor(Frame.WAIT_CURSOR);
		t_operator.disable();
	    t_password.disable();
        b_logOn.disable();
        parent.enableButton();
        //isLogOn=false;
        b_logOn.setLabel("退出系统");
        //parent.isLogin=true;
        b_logOn.enable();
		//MBSS.mbss.setCursor(Frame.DEFAULT_CURSOR);
	}

	public synchronized void init_pwd() {
	    t_operator.requestFocus();
	}
	 Panel keyPressManagerPanel1,borderPanel1;
	 Label label3D1,label3,label2;
	 TextField t_operator ,t_password;
	 Button b_logOn;
	MBSS parent;
  Box box1;

  public Password() {
    try {
      jbInit();
    }
    catch(Exception e) {
      e.printStackTrace();
    }
  }
  private void jbInit() throws Exception {
    box1 = Box.createHorizontalBox();
    this.add(box1, null);
  }
}