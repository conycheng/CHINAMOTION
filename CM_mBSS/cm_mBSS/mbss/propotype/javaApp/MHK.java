/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.util.*;
import java.awt.*;

public class MHK extends Panel{
    Checkbox chk1,chk2,chk3,chk4;
    Label lable1,lable2,lable3,lable4,lable5,lable6,lable7,lable8;
    TextField text1,text2,text3,text4,text5,text6,text7,text8;
    MHK (Container p){
        p.add(this);
        setLayout(null);
        resize(620,140);
        
        lable1 = new Label("客户编号");
		lable1.reshape(1, 1, 70, 20);
		add(lable1);
		text1 = new TextField();
		text1.reshape(71, 1, 90, 20);
		add(text1);
		lable2 = new Label("卡号");
		lable2.reshape(161, 1, 70, 20);
		add(lable2);
		text2 = new TextField();
		text2.reshape(231, 1, 90, 20);
		add(text2);
		lable3 = new Label("大陆转接号");
		lable3.reshape(321, 1, 70, 20);
		add(lable3);
		text3 = new TextField();
		text3.reshape(391, 1, 90, 20);
		add(text3);
		
		lable4 = new Label("密码");
		lable4.reshape(0, 22, 70, 20);
		add(lable4);
		text4 = new TextField();
		text4.reshape(70, 22, 90, 20);
		add(text4);
        
        chk1 = new Checkbox("来电号码提示");
        chk1.reshape(160, 22, 90, 20);
		add(chk1);
		
		chk2 = new Checkbox("本地铃声");
        chk2.reshape(340, 22, 90, 20);
		add(chk2);
        
        lable5 = new Label("大陆目标号");
		lable5.reshape(430, 22, 70, 20);
		add(lable5);
		text5 = new TextField();
		text5.reshape(500, 22, 90, 20);
		add(text5);
        
    }
}
