/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.util.*;
import java.awt.*;

public class HKong extends Panel{
    Checkbox chk1,chk2,chk3,chk4;
    Label lable1,lable2,lable3,lable4,lable5,lable6,lable7,lable8;
    TextField text1,text2,text3,text4,text5,text6,text7,text8;
    HKong(Container p){
        p.add(this);
        setLayout(null);
        resize(620,140);
        
        lable1 = new Label("¿Í»§±àºÅ");
		lable1.reshape(1, 1, 70, 20);
		add(lable1);
		text1 = new TextField();
		text1.reshape(71, 1, 140, 20);
		add(text1);
		lable2 = new Label("CSLºÅÂë");
		lable2.reshape(211, 1, 70, 20);
		add(lable2);
		text2 = new TextField();
		text2.reshape(281, 1, 140, 20);
		add(text2);
		
		
		lable3 = new Label("SIM¿¨ºÅ");
		lable3.reshape(1, 22, 70, 20);
		add(lable3);
		text3 = new TextField();
		text3.reshape(71, 22, 140, 20);
		add(text3);
		lable4 = new Label("ÃÜÂë");
		lable4.reshape(211, 22, 70, 20);
		add(lable4);
		text4 = new TextField();
		text4.reshape(281, 22, 140, 20);
		add(text4);
		
		
        
    }
}
