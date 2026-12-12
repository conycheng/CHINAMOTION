/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
    A basic extension of the java.awt.Frame class
 */

import java.awt.*;
import java.util.Date;
public class Password extends Panel {
	void bLogOn_Clicked(Event event) {
        ECS.ecs.setCursor(Frame.WAIT_CURSOR);
	    t_operator.disable();
	    t_password.disable();
        b_logOn.disable();
        if(informix_tbloperator==null){
            init();
            if(informix_tbloperator==null){
        	    t_operator.enable();
        	    t_password.enable();
                b_logOn.enable();
                ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
                return;
            }
        }
		//{{CONNECTION
		// Disable the Frame
        if(!isLogOn){
		    Date d=new Date();
		    try{
		        /* Deleted by Deng Lin 1998-11-03 10:00
		        // Y2K Error
		        String sql="\""+d.getYear()+"-"+(d.getMonth()+1)+"-"+d.getDate()+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0\"";
		        */
		        //( Added by Deng Lin 1998-11-03 10:00
		        String sql="\""+ (d.getYear()+1900) +"-"+
		                   (d.getMonth()+1)+"-"+d.getDate()+" "+
		                   d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0\"";
		        //)
		        
		        sql+=" where operator_id=\""+operator_id+"\"";
    		    informix_tbloperatorRequest.setSQL("update informix.tbloperator set last_logoff="+sql);
		        informix_tbloperatorRequest.executeRequest();
    		}
    		catch(symjava.sql.SQLException e){
                Component th=this;
                while(!(th instanceof Frame)){
                    th=th.getParent();
                }
                new ErrorMessageBox((Frame)(th),"´íÎó: " + e.getMessage()).show();
    		}
            //parent.hide();         // hide the Frame
            //System.exit(0); // close the application
            parent.disableButton();
            isLogOn=true;
            t_operator.enable();
            t_password.enable();
            t_operator.setText("");
            t_password.setText("");
            b_logOn.setLabel("µÇÂ¼");
            parent.isLogin=false;
            b_logOn.enable();
            t_operator.requestFocus();
            ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
            return;
        }
		boolean find=false;
		String operator_pwd,pa,op;
		operator_id=(t_operator.getText()).trim();
		operator_pwd=(t_password.getText()).trim();
		try{
		    if(informix_tbloperator==null|customer==null){
		        init();
		    }
    		if(informix_tbloperator.first()){
    		    do{
            		op=informix_tbloperator.getString("operator_id");
            		op=op.trim();
            		pa=informix_tbloperator.getString("operator_pwd");
            		pa=pa.trim();
            		if(operator_id.equals(op)&&operator_pwd.equals(pa)){
            		    find=true;
            		    level=informix_tbloperator.getString("level");
            		    if(level!=null){
            		        level=level.trim();
            		    }
            		    level+="";
            		    opr_name=operator_id;
            		}
                }while(!find&&informix_tbloperator.next());
            }
       	}
    	catch(symjava.sql.SQLException e){
            new ErrorMessageBox(ECS.ecs,"´íÎó: " + e.getMessage()).show();
    	}
		if(find){
		    Date d=new Date();
		    try{
		        /* Deleted by Deng Lin 1998-11-03 10:00
		        // Y2K Error
		        String sql="\""+d.getYear()+"-"+(d.getMonth()+1)+"-"+d.getDate()+" "+d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0\"";
		        */
		        //( Added by Deng Lin 1998-11-03 10:00
		        String sql="\""+ (d.getYear()+1900) +"-"+
		                   (d.getMonth()+1)+"-"+d.getDate()+" "+
		                   d.getHours()+":"+d.getMinutes()+":"+d.getSeconds()+".0\"";
		        //)
		        
		        sql+=" where operator_id=\""+operator_id+"\"";
    		    informix_tbloperatorRequest.setSQL("update informix.tbloperator set last_login="+sql);
		        informix_tbloperatorRequest.executeRequest();
    		}
    		catch(symjava.sql.SQLException e){
                Component th=this;
                while(!(th instanceof Frame)){
                    th=th.getParent();
                }
                new ErrorMessageBox((Frame)(th),"´íÎó: " + e.getMessage()).show();
    		}
            parent.enableButton();
            isLogOn=false;
            b_logOn.setLabel("ÍË³öÏµÍ³");
            parent.isLogin=true;
        }
        else
        {
            new ErrorMessageBox(ECS.ecs,"´íÎó: µÇÂ¼Ê§°Ü.").show();
            t_operator.enable();
            t_password.enable();
            t_operator.requestFocus();
        }
        b_logOn.enable();
        ECS.ecs.setCursor(Frame.DEFAULT_CURSOR);
        return;
		//}}
	}

	/*public static void charTxtAreaProc(Event event) {
		String txtTmp = ((TextArea)event.target).getText();
		int iCols = ((TextArea)event.target).getColumns();
		if(iCols == 0) iCols = Integer.MAX_VALUE;
		int iRows = ((TextArea)event.target).getRows();
		if(iRows == 0) iRows = Integer.MAX_VALUE;

		if(txtTmp.length() >= iCols*iRows){
		    if(event.key >= 32) event.key = 0;
		}
	}
	*/
	public static void charTxtAreaProc(Event event,int num) {
		String txtTmp = ((TextArea)event.target).getText();
		if(num == 0) num = Integer.MAX_VALUE;

		if(txtTmp.length() >= num){
		    if(event.key >= 32) event.key = 0;
		}
	}

	public static void charTxtProc(Event event) {
		String txtTmp = ((TextField)event.target).getText();
		int iCols = ((TextField)event.target).getColumns();
		if(iCols == 0) iCols = Integer.MAX_VALUE;

		if(txtTmp.length() >= iCols){ //TextField
		    if(event.key >= 32) event.key = 0;
		}
	}
	public static void charTxtProc(Event event,int num) {
		String txtTmp = ((TextField)event.target).getText();
		if(num == 0) num = Integer.MAX_VALUE;

		if(txtTmp.length() >= num){ //TextField
		    if(event.key >= 32) event.key = 0;
		}
	}

	public static void intTxtProc(Event event) {
		String txtTmp = ((TextField)event.target).getText();
		int iCols = ((TextField)event.target).getColumns();
		if(iCols == 0) iCols = Integer.MAX_VALUE;
		int iKey = event.key;

		if(txtTmp.length() >= iCols){ //TextField
		    if(iKey >= 32) event.key = 0;
		}

		if(iKey >= 32 && (iKey < '0' || iKey > '9')) // Character
		    event.key = 0;
	}

	public static void floatTxtProc(Event event) {

		String txtTmp = ((TextField)event.target).getText();
		int iCols = ((TextField)event.target).getColumns();
		if(iCols == 0) iCols = Integer.MAX_VALUE;
		int iKey = event.key;

		if(txtTmp.length() >= iCols){ //TextField
		    if(iKey >= 32) event.key = 0;
		}

		if(iKey >= 32 &&
		   !((iKey >= '0' && iKey <= '9') ||
		    (iKey == '.' && txtTmp.indexOf('.') == -1))) //String
		        event.key = 0;
	}
	/*
    static String getNowTime(){
        java.util.Date now=new java.util.Date();
        return now.toLocaleString();
    }
*/

	public Password(ECS parent) {
        this.parent=parent;

		//{{INIT_CONTROLS
		setLayout(null);
//		addNotify();
		resize(580,450);
		setBackground(new Color(12632256));
		borderPanel1 = new symantec.itools.awt.BorderPanel();
		borderPanel1.setLayout(new CardLayout(0,0));
		borderPanel1.reshape(12,24,372,264);
		add(borderPanel1);
		borderPanel1.setPaddingTop(1);
		borderPanel1.setPaddingBottom(1);
		borderPanel1.setPaddingLeft(1);
		borderPanel1.setPaddingRight(1);
		borderPanel1.setIPadTop(1);
		borderPanel1.setIPadBottom(1);
		borderPanel1.setIPadSides(1);
		borderPanel1.setBevelStyle(symantec.itools.awt.BorderPanel.BEVEL_LOWERED);
		keyPressManagerPanel1 = new symantec.itools.awt.KeyPressManagerPanel();
		keyPressManagerPanel1.setLayout(null);
		keyPressManagerPanel1.reshape(0,0,367,259);
		borderPanel1.add(keyPressManagerPanel1);
		t_operator = new java.awt.TextField(8);
		t_operator.reshape(36,96,238,25);
		keyPressManagerPanel1.add(t_operator);
		t_password = new java.awt.TextField(8);
		t_password.setEchoCharacter('*');
		t_password.reshape(36,156,238,25);
		keyPressManagerPanel1.add(t_password);
		b_logOn = new java.awt.Button("µÇÂ¼");
		b_logOn.reshape(36,204,153,34);
		b_logOn.setFont(new Font("Dialog", Font.BOLD, 14));
		keyPressManagerPanel1.add(b_logOn);
		label2 = new java.awt.Label("²Ù×÷Ô±£º",Label.RIGHT);
		label2.reshape(34,72,60,23);
		keyPressManagerPanel1.add(label2);
		label3 = new java.awt.Label("¿ÚÁî£º");
		label3.reshape(46,130,46,24);
		keyPressManagerPanel1.add(label3);
        label3D1 = new symantec.itools.awt.Label3D();
		label3D1.reshape(36,12,298,42);
		label3D1.setFont(new Font("Dialog", Font.BOLD, 24));
		label3D1.setText("ÈËÔ±µÇÂ¼");
		keyPressManagerPanel1.add(label3D1);
		//}}
		init();
        new Person(null);
        t_operator.requestFocus();

		//{{INIT_MENUS
		//}}
	}
	
	public synchronized void init_pwd() {
	    t_operator.requestFocus();
	}
	
    public synchronized void show() {
    	super.show();
        t_operator.requestFocus();
    }

	public boolean handleEvent(Event event) {
    	if (event.id == Event.WINDOW_DESTROY) {
            hide();         // hide the Frame
            return true;
    	}
		if (event.target == b_logOn && event.id == Event.ACTION_EVENT) {
			bLogOn_Clicked(event);
			return true;
		}
		if (event.target == b_logOn && event.id == Event.KEY_PRESS) {
		    if (event.key == 10) bLogOn_Clicked(event);      // Same as LogOn clicked action.
		    return true;
		}
		if (event.target == t_operator && event.id == Event.KEY_PRESS) {
			charTxtProc(event);
			return false;
		}
		if (event.target == t_password && event.id == Event.KEY_PRESS) {
			charTxtProc(event);
			return false;
		}
		return super.handleEvent(event);
	}
	public void init(){
		try {
		   ecs = new symantec.itools.db.pro.Session("dbaw://dbawsvr:8889/Informix/ecsinf2/customer");
		   ecsLogonFrame = new symantec.itools.db.awt.LogonFrame();
		   ecs.setLogonObject(ecsLogonFrame);
		} catch (symjava.sql.SQLException e) {

            new ServerError((Frame) parent,this,e.getMessage()).show();
		    return;
		}
		customer = new symantec.itools.db.pro.ConnectionInfo("customer");
		customer.setUser("customer");
		customer.setPassword("__SET_AT_DEPLOY__");
		customer.setAutoDisconnect(false);
		try {
		    informix_tbloperatorRequest = new symantec.itools.db.pro.Request(ecs,customer);
		    informix_tbloperatorRequest.setSQL("SELECT operator_id,operator_pwd,last_login,last_logoff,level FROM informix.tbloperator");
		    informix_tbloperatorRequest.setOptimisticConcurrency("All");
		    informix_tbloperatorRequest.setInitialRecordPosition("First");
		    try {if (informix_tbloperator!=null) informix_tbloperator.closeMultiView();} catch (symjava.sql.SQLException e) {}
		    informix_tbloperator = new symantec.itools.db.pro.RelationView(informix_tbloperatorRequest);
		    informix_tbloperator.setName("informix_tbloperator");
		} catch (symjava.sql.SQLException e) {
            new ErrorMessageBox((Frame)(parent),"´íÎó: " + e.getMessage()).show();
		    return;
		}
    }
	//{{DECLARE_CONTROLS
	symantec.itools.awt.BorderPanel borderPanel1;
	symantec.itools.awt.KeyPressManagerPanel keyPressManagerPanel1;
	java.awt.Button b_logOn;
	java.awt.TextField t_password;
	java.awt.Label label3;
	java.awt.TextField t_operator;
	java.awt.Label label2;
	symantec.itools.awt.Label3D label3D1;
	//}}
    String operator_id;
	ECS parent;
	boolean isLogOn=true;
	static String opr_name;
	static String level;
	static symantec.itools.db.pro.Session ecs;
	static symantec.itools.db.pro.ConnectionInfo customer;
	symantec.itools.db.awt.LogonFrame ecsLogonFrame;
    symantec.itools.db.pro.Request informix_tbloperatorRequest;
    symantec.itools.db.pro.RelationView informix_tbloperator = null;

	//{{DECLARE_MENUS
	//}}
}
