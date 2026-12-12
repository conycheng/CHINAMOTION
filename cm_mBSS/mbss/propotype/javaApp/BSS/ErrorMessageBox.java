/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Dialog class
 */

import java.awt.*;

public class ErrorMessageBox extends Dialog {

	public ErrorMessageBox(Frame parent, String ermsg, Component fcomp) {
	    super(parent, true);	    
	    ECS.ecsSetFocus(fcomp);
	    
		//{{INIT_CONTROLS
		setLayout(null);
		addNotify();
		resize(insets().left + insets().right + 392,insets().top + insets().bottom + 149);
		setBackground(new Color(12632256));
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(insets().left + 0,insets().top + 12,392,132);
		add(keyPressManagerPanel1);
		b_ok = new java.awt.Button("确定");
		b_ok.reshape(144,96,98,30);
		b_ok.setFont(new Font("Dialog", Font.PLAIN, 12));
		keyPressManagerPanel1.add(b_ok);
		message = new symantec.itools.awt.WrappingLabel();
		message.reshape(24,12,348,72);
		keyPressManagerPanel1.add(message);
		message.setAlignStyle(symantec.itools.awt.WrappingLabel.ALIGN_CENTERED);
		message.setText("");
		setTitle("");
		//}}
		message.setText(ermsg);
		setTitle("信息提示");
	}
	
    public ErrorMessageBox(String ermsg) {
        this(ECS.ecs, ermsg);
    }
    
    public ErrorMessageBox(Frame parent, String ermsg) {
        this(parent, ermsg, (Component) null);
    }
    
    public synchronized void show() {
       // Component p=null;
       // while(p==null){
       //     p=getParent();
      //  }
    	Rectangle bounds = getParent().bounds();
    	Rectangle abounds = bounds();

    	move(bounds.x + (bounds.width - abounds.width)/ 2,
    	     bounds.y + (bounds.height - abounds.height)/2);
        //move((800-abounds.width)/2,(600-abounds.height)/2);
    	super.show();
    	message.requestFocus();
    }

	public boolean handleEvent(Event event) {
	    if(event.id == Event.WINDOW_DESTROY) {
	        hide();
	        dispose();
	        return true;
	    }
		if (event.target == b_ok && event.id == Event.ACTION_EVENT) {
		    hide();
	        getParent().requestFocus();
            dispose();
            return true;
		}
		return super.handleEvent(event);
	}

	//{{DECLARE_CONTROLS
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Button b_ok;
	symantec.itools.awt.WrappingLabel message;
	//}}
}
