/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.awt.*;
import java.applet.*;
public class TestApplet extends Applet {
	public void init(){
		bss = new MBSS(this);
		
		this.setCursor(new Cursor(Cursor.WAIT_CURSOR));
		add(bss);
		this.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
	    
		//{{INIT_CONTROLS
		//}}
	}
	MBSS bss ; 
	
	//{{DECLARE_CONTROLS
	//}}
}
