/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc;
import cm.ebms.*;
import com.cm.*;
import com.cm.db.*;
public class CMCBusObj extends CMC {
	public final static int DB_ERROR=-1;
	public final static int DB_OK=0;
	public final static int Del_OK=0;
	public final static boolean CHECK_PASS=true;
	public final static boolean CHECK_ERROR=false;
	
	//=====

	public final int CM_LOGOUTERROR = 1;
	public final int CM_LOGERROR = -1;
	//add by Larry.Qin in 2001-04-09
	public final int CM_BATCH=1;
	public final int CM_UNBATCH=0;

	

	
}