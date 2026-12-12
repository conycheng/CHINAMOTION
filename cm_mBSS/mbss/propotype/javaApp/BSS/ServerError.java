/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Dialog class
 */

import java.awt.*;

public class ServerError extends Dialog {
	void retryButton_Clicked(Event event) {


		//{{CONNECTION
		// Hide the Dialog
		ECS.ecs.setCursor(Frame.WAIT_CURSOR);
		hide();
		parent.init();
		ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
		//}}
	}

	void okButton_Clicked(Event event) {
		//{{CONNECTION
		// Clicked from okButton Hide the Dialog
		hide();
		//}}

	}

	public ServerError(Frame parent,Password p,String errmessage) {

	    super(parent, true);
        this.parent=p;
		//{{INIT_CONTROLS
		setLayout(null);
		//addNotify();
		resize(insets().left + insets().right + 321,insets().top + insets().bottom + 150);
		setBackground(new Color(12632256));
		cancelButton = new java.awt.Button("Cancel");
		cancelButton.reshape(insets().left + 36,insets().top + 108,66,27);
		add(cancelButton);
		retryButton = new java.awt.Button("Retry");
		retryButton.reshape(insets().left + 216,insets().top + 108,66,27);
		add(retryButton);
		message = new symantec.itools.awt.WrappingLabel();
		message.reshape(insets().left + 36,insets().top + 12,244,84);
		add(message);
		message.setAlignStyle(symantec.itools.awt.WrappingLabel.ALIGN_CENTERED);
		message.setText("");
		setTitle("About");
		setResizable(false);
		//}}
		message.setText(errmessage);
	}
    public synchronized void show() {
    	Rectangle bounds = getParent().bounds();
    	Rectangle abounds = bounds();

    	move(bounds.x + (bounds.width - abounds.width)/ 2,
    	     bounds.y + (bounds.height - abounds.height)/2);

    	super.show();
    }

	public boolean handleEvent(Event event) {
	    if(event.id == Event.WINDOW_DESTROY) {
	        hide();
	        return true;
	    }
		if (event.target == cancelButton && event.id == Event.ACTION_EVENT) {
			okButton_Clicked(event);
		}
		if (event.target == retryButton && event.id == Event.ACTION_EVENT) {
			retryButton_Clicked(event);
			return true;
		}
		return super.handleEvent(event);
	}

	//{{DECLARE_CONTROLS
	java.awt.Button cancelButton;
	java.awt.Button retryButton;
	symantec.itools.awt.WrappingLabel message;
	//}}
	Password parent;
}
