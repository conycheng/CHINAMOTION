/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Short Middleware
 *     Code: zst.     Date: 2002-06-27.
 *     Note
 *         Modify:
 *
 *****************************************************************/
 #include "inc.h"
#include "Date.h"

/*********************************************
      日期基本类.
 ********************************************/
int CDate::m_nLen = 15;

bool CDate::GetDate(string& pDate)
{
	char *pp = new char[15];
	memset(pp,0,15);
	memcpy(pp,m_pDate,14);
	pDate = pp;
	delete [] pp;
	return true;
};

bool CDate::GetDate(time_t& t)
{

	tm tmRep;
	int y,m,d,h,mi,s;
	char tmp[20];

        memset(tmp,0,20);
	memcpy(tmp,m_pDate,4);
	y = atoi(tmp);

	memset(tmp,0,20);
	memcpy(tmp,&m_pDate[4],2);
	m = atoi(tmp);

	memset(tmp,0,20);
	memcpy(tmp,&m_pDate[6],2);
	d = atoi(tmp);

	memset(tmp,0,20);
	memcpy(tmp,&m_pDate[8],2);
	h = atoi(tmp);

	memset(tmp,0,20);
	memcpy(tmp,&m_pDate[10],2);
	mi = atoi(tmp);

	memset(tmp,0,20);
	memcpy(tmp,&m_pDate[12],2);
	s = atoi(tmp);

        if ( y < 1970 )
        {
          y = 70;
          m = 1;
          d = 1;
        }

	if(h > 24) h = 24;
	if(h < 0) h = 0;
	if(mi < 0) mi = 0;
	if(mi > 59) mi = 59;
	if(s < 0) s = 0;
	if(s > 59) s = 59;


        tmRep.tm_year = y - 1900 ;
        tmRep.tm_mon = m-1;
        tmRep.tm_mday = d;
        tmRep.tm_hour = h;
        tmRep.tm_min = mi;
        tmRep.tm_sec = s;
        tmRep.tm_isdst = 0;
 
	if(strlen(m_pDate) != 14)
	{
		tmRep.tm_year = 1970 - 1900 ;
		tmRep.tm_mon = 1-1;
		tmRep.tm_mday = 1;
		tmRep.tm_hour = 0;
		tmRep.tm_min = 0;
		tmRep.tm_sec = 0;
		tmRep.tm_isdst = 0;
	}
	
        t = mktime( &tmRep );
	return true;
}


/**

  sFroamt as following:
	%YYYY% --> Year
	%MM%   --> Month
	%DD%   --> Day of Month
	%HH% --> 24 HOUR
	%MI%   --> MINUTE
	%SS%   --> SECOND
	
	eg:

		fmt = "%YYYY%年 %MM%月 %DD%"
		date  = 19901210112441

		outstr:
		  1990年 12月 10日
		 

*/


bool CDate::GetFormatString(string& outstr,string sFormat)
{
#undef MAX_CHAR_LEN
#define MAX_CHAR_LEN 1024

	char *fmt = (char*)sFormat.c_str();
	int fmt_len = strlen(fmt);

	bool pare_flag = false;
	int index1st = 0;
        int index2nd = 0;
        int last_index2nd = 0;
	char  tmpFmt[128],tmpStr[128];

	outstr = "";
	string in1 ;

	GetDate(in1);

	char in[15] ;
	memset(in,0,15);
	memcpy(in,in1.c_str(),14);
	int i;

	for(i = 0; i < fmt_len ;i ++)
	{
		if(fmt[i] == '%')
		{
			if(!pare_flag)
			{
				index1st = i;
				memset(tmpStr,0,128);
				if(index1st - last_index2nd - 1 >= 0)
				{
					memcpy(
					tmpStr,
					&fmt[last_index2nd ],
					index1st - last_index2nd );
					outstr += tmpStr;
				}
				pare_flag = true;
			}
			else
			{
				index2nd = i;
				pare_flag = false;
				memset(tmpFmt,0,128);
				memcpy(tmpFmt,&fmt[index1st + 1],index2nd - index1st -1 );
				memset(tmpStr,0,128);
				string sTmpFmt = tmpFmt;
				if(sTmpFmt == "YYYY")
					memcpy(tmpStr,in,4);
				else if(sTmpFmt == "MM")
					memcpy(tmpStr,&in[4],2);
				else if(sTmpFmt == "DD")
					memcpy(tmpStr,&in[6],2);
				else if(sTmpFmt == "HH")
					memcpy(tmpStr,&in[8],2);
				else if(sTmpFmt == "MI")
					memcpy(tmpStr,&in[10],2);
				else if(sTmpFmt == "SS")
					memcpy(tmpStr,&in[12],2);
				
				outstr += tmpStr;

				last_index2nd = index2nd + 1;
			}
		}
	}

	memset(tmpStr,0,128);
	if(fmt_len - index2nd - 1 > 0)
	{
		memcpy(tmpFmt,&fmt[index2nd + 1], fmt_len - index2nd - 1);
	outstr += tmpFmt;	
	}

	return true;
}

bool CDate::SetStandardTime(time_t tmin)
{
	tm *in;
	in = localtime(&tmin);


	memset(m_pDate,0,15);
	char yyyy[5];
		//y
	memset(yyyy,0,5);

	sprintf(yyyy,"%04d",in->tm_year + 1900);
	strcat(m_pDate,yyyy);
		//m
	memset(yyyy,0,5);
	sprintf(yyyy,"%02d",in->tm_mon + 1);
	strcat(m_pDate,yyyy);
		//d
	memset(yyyy,0,5);
	sprintf(yyyy,"%02d",in->tm_mday);
	strcat(m_pDate,yyyy);
		//h
	memset(yyyy,0,5);
	sprintf(yyyy,"%02d",in->tm_hour);
	strcat(m_pDate,yyyy);
		//mi
	memset(yyyy,0,5);
	sprintf(yyyy,"%02d",in->tm_min);
	strcat(m_pDate,yyyy);
		//d
	memset(yyyy,0,5);
	sprintf(yyyy,"%02d",in->tm_sec);
	strcat(m_pDate,yyyy);
		

	return true;
}

void CDate::SetDateChar(char *p)
{
	 memset(m_pDate,0,15);
	 memcpy(m_pDate,p,14);
	 return;
}

char* CDate::GetDateChar()
{
	 return m_pDate;
}

bool CDate::GetDate(char* pDate,int len)
{
	if(len < 15)
	    return false;
	memset(pDate,0,15);
	memcpy(pDate,m_pDate,14);
	return true;
}
