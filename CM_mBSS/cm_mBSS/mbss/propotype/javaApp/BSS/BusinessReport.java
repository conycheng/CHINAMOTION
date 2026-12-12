/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;

public class BusinessReport extends Panel {

	public BusinessReport() {

		//{{INIT_CONTROLS
		setLayout(new CardLayout(0,0));
		resize(570,430);
		setBackground(new Color(12632256));
		label3D1 = new symantec.itools.awt.Label3D();
		label3D1.reshape(0,0,570,430);
		label3D1.setFont(new Font("Courier", Font.BOLD, 40));
		add(label3D1);
		label3D1.setText("Business Reporting...");
		//}}

		//{{INIT_MENUS
		//}}
	}
    public synchronized void show() {
    	super.show();
    }

	public boolean handleEvent(Event event) {
    	if (event.id == Event.WINDOW_DESTROY) {
            hide();         // hide the Frame
            return true;
    	}
		return super.handleEvent(event);
	}

	//{{DECLARE_CONTROLS
	symantec.itools.awt.Label3D label3D1;
	//}}

	//{{DECLARE_MENUS
	//}}
}
