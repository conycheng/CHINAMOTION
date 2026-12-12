/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.awt.*;
import symantec.itools.awt.BorderPanel;
import java.util.*;

public class INandOutput extends BorderPanel {
    public java.awt.Label l_in,l_out;
    public java.awt.TextArea t_in ,t_out ; 
    
    
    public INandOutput(){
        this.setLayout(null);
        try {
			setLabel("处理结果");
		}
		catch(java.beans.PropertyVetoException e) { }
        l_in = new Label("输入");
        l_in.setBounds(10,20, 50, 20);
        this.add(l_in);
        t_in = new TextArea();
        t_in.setBounds(10, 50, 300, 200);
        t_in.setColumns(80);
        t_in.setRows(100);
        this.add(t_in);
        
        l_out = new Label("输出");
        l_out.setBounds(330,20, 50, 20);
        this.add(l_out);
        t_out = new TextArea();
        t_out.setBounds(330, 50, 300, 200);
        t_out.setColumns(80);
        t_out.setRows(100);
        this.add(t_out);
        
    }
    
}