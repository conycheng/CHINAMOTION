/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.util.*;
import java.awt.*;

public class MainLand extends Panel{
    Label lable1,lable2,lable3,lable4,lable5,lable6,lable7,lable8;
    TextField text1,text2,text3,text4,text5,text6,text7,text8;
    Checkbox chk1,chk2,chk3,chk4,chk5,chk6,chk7,chk8,chk9;
    Checkbox radioButton1,radioButton2;
	CheckboxGroup Group1 = new java.awt.CheckboxGroup();
    
    public MainLand(Container p){
        p.add(this);
        setLayout(null);
        resize(620,140);
        
        lable1 = new Label("客户编号");
		lable1.reshape(1, 1, 70, 20);
		add(lable1);
		text1 = new TextField();
		text1.reshape(71, 1, 90, 20);
		add(text1);
		lable2 = new Label("开户类型");
		lable2.reshape(161, 1, 70, 20);
		add(lable2);
		text2 = new TextField();
		text2.reshape(231, 1, 90, 20);
		add(text2);
		lable3 = new Label("手机号码");
		lable3.reshape(321, 1, 70, 20);
		add(lable3);
		text3 = new TextField();
		text3.reshape(391, 1, 90, 20);
		add(text3);
		lable4 = new Label("序列号");
		lable4.reshape(481, 1, 70, 20);
		add(lable4);
		text4 = new TextField();
		text4.reshape(551, 1, 90, 20);
		add(text4);
		
		chk1 = new Checkbox("国际长途");
		chk1.reshape(0, 22, 80, 20);
		add(chk1);
		
		chk2 = new Checkbox("国际漫游");
		chk2.reshape(80, 22, 80, 20);
		add(chk2);
		
		chk3 = new Checkbox("来电显示");
		chk3.reshape(160, 22, 80, 20);
		add(chk3);
		
		chk4 = new Checkbox("呼叫转移");
		chk4.reshape(240, 22, 80, 20);
		add(chk4);
		
		chk5 = new Checkbox("呼叫等待");
		chk5.reshape(320, 22, 80, 20);
		add(chk5);
		
		chk5 = new Checkbox("呼叫限制");
		chk5.reshape(400, 22, 80, 20);
		add(chk5);
		
		chk6 = new Checkbox("三方通话");
		chk6.reshape(480, 22, 80, 20);
		add(chk6);
		
		chk7 = new Checkbox("会议电话");
		chk7.reshape(560, 22, 80, 20);
		add(chk7);
		chk8 = new Checkbox("立即计费");
		chk8.reshape(640, 22, 80, 20);
		add(chk8);
		
		lable5 = new Label("SIM卡号");
		lable5.reshape(0, 44, 70, 20);
		add(lable5);
		text5 = new TextField();
		text5.reshape(70, 44, 160, 20);
		add(text5);
		
		lable6 = new Label("用户类型");
		lable6.reshape(230, 44, 70, 20);
		add(lable6);
		radioButton1 = new Checkbox("个人");
		radioButton1.reshape(300, 44, 50, 20);
		radioButton1.setCheckboxGroup(Group1);
		add(radioButton1);
		radioButton2 = new Checkbox("公司");
		radioButton2.reshape(350, 44, 50, 20);
		radioButton2.setCheckboxGroup(Group1);
		add(radioButton2);
		lable7 = new Label("开通日期");
		lable7.reshape(400, 44, 70, 20);
		add(lable7);
		text6 = new TextField();
		text6.reshape(470, 44, 160, 20);
		add(text6);
		
		
    }
    public synchronized void show() {
    	super.show();
    }
}
