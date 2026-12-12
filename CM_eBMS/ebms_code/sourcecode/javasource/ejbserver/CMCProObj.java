/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm;
import java.io.Serializable;
/**
 * Class：        	CMCProObj
 * Function:      	eBMS项目中CMC公司的页面Java程序的基类
 * Origina Author:  章桂华
 * Origina Date:    2001/2/20
 * Update Author:   章桂华
 * Update Date:     2001/2/20
 * Remark：					作为基类,可以在以后的处理中逐渐插入共性的业务或其它逻辑的处理方法
 **/

public class CMCProObj extends Object implements Serializable{
	public final String CM_DTD_USER_NAME		="user_name";
	public final String CM_DTD_USER_PASSWD	="password";
	public final String CM_DTD_SYSTEM_ID		="system_id";

	public CMCProObj(){
		}
}
