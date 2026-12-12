/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm;
import java.io.Serializable;
/**
 * Class：        	CMCFraObj
 * Function:      	eBMS项目中CMC公司的页面Java程序的基类
 * Origina Author:  章桂华
 * Origina Date:    2001/2/20
 * Update Author:   章桂华
 * Update Date:     2001/2/20
 * Remark：					作为基类,可以在以后的处理中逐渐插入共性的业务或其它逻辑的处理方法
 **/

public class CMCFraObj extends Object implements Serializable{
	public final String ST_DTDNameLab="user_name";
	public final String ST_DTDPasswdLab="password";
	public final String ST_DTDSystemIdLab="system_id";

	public CMCFraObj(){
		}
}