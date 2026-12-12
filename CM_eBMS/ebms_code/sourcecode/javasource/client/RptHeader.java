/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;
/**
 * Function：			 
 * Parameter:			无
 * Origina Author:	李富雄
 * Origina Date:		2001/3/24
 * Update Author:	李富雄
 * Update Date:		2002/3/24
 * Return Value：	无
 * Remark：			无
 **/
import client.cm.ebms.cmc.share.*;
import client.cm.*;

import java.util.*;
import java.net.*;
import java.io.*;
 
//public class RptHeader extends CMCFraObj implements Serializable{

public class RptHeader implements Serializable{
 	private String	ST_Caption = "";
 	private int		i_width = 0;
 	public RptHeader(){
 		}

 	public RptHeader(String ST_Caption,int i_width){
 		setCaption(ST_Caption);
 		setWidth(i_width);
 		}

 	public String getCaption() { return ST_Caption;	}	
 	
 	public void setCaption(String sCaption) { ST_Caption = sCaption; }
 	
 	public int getWidth() { return i_width; }
 	
 	public void setWidth(int iWidth) { i_width = iWidth; }
 	
} 	// The end of the class.