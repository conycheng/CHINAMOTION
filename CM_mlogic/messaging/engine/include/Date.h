/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __DATE_H__
#define __DATE_H__

/*********************************************
      日期基本类.
 ********************************************/
class CDate
{
public:
 CDate(){
	memset(m_pDate,0,15);
 }

 CDate(const char* pDate){
	memset(m_pDate,0,15);
	memcpy(m_pDate,pDate,14);
 }

 CDate(const CDate & another){
        memset(m_pDate,0,15);
        memcpy(m_pDate,another.m_pDate,14);
 }

 virtual ~CDate(){ };

 static CDate getCurrentTime(){
        CDate ff;
        time_t long_time;
        time( &long_time );                /* Get time as long integer. */
        ff.SetStandardTime(long_time);
        return ff;
 }

 operator   CDate *()
 {
	return this;
 }

 CDate& operator =(CDate &nDate)
 {
	SetDateChar(nDate.GetDateChar());
	return *this;	
 }
 void operator =(char *pDate)
 {
        memset(m_pDate,0,15);
        memcpy(m_pDate,pDate,14);
 }

 CDate* operator -> ()
 {
        return this;
 }

 CDate& operator & ()
 {
        return *this;
 }

 bool operator !=(CDate& nDate)
 {
        if(strcmp(m_pDate,nDate.m_pDate) != 0)
             return true;
        return false;
 }
 bool operator ==(CDate& nDate)
 {
        if(strcmp(m_pDate,nDate.m_pDate) == 0)
              return true;
        return false;
 }
 
 bool operator >=(CDate& nDate)
 {
       if(strcmp(m_pDate,nDate.m_pDate) >= 0)
               return true;
       return false;
 }
 
 bool operator <=( CDate& nDate)
 {
      if(strcmp(m_pDate,nDate.m_pDate) <= 0)
          return true;
      return false;
 }
 
 bool operator >( CDate& nDate)
 {
      if(strcmp(m_pDate,nDate.m_pDate) > 0)
          return true;
      return false;
 }
 
 bool operator <( CDate& nDate)
 {
      if(strcmp(m_pDate,nDate.m_pDate) < 0)
          return true;
      return false;
 }

 CDate* operator=( CDate* pDate )
 {
	return pDate;
 }
 
 friend CDate operator- (CDate &dd,long  ff)
 {
        time_t last;
        CDate Temp;

        Temp = dd;

        Temp.GetDate(last);


        last -= ff;

        Temp.SetStandardTime(last);

        return Temp;
 }
 
 friend CDate operator+ (long  ff, CDate &dd)
 {
	time_t last;
	CDate Temp;

	Temp = dd;

	Temp.GetDate(last);
   

	last += ff;

	Temp.SetStandardTime(last);

	return Temp;
 }

 friend CDate operator + (CDate &dd,long ff)
 {
	time_t last;
	
	CDate Temp;

	Temp = dd;

	Temp.GetDate(last);

	last += ff;

	Temp.SetStandardTime(last);

	return Temp;

 }

public:	
	bool GetDate(string& pDate);
	bool GetDate(time_t& retTime);
	bool GetDate(char* pDate,int len = 15);
	bool GetFormatString(string& outstr,string sFormat="%YYYY%年%MM%月%DD%");
	char* GetDateChar();

private:	
	bool SetStandardTime(time_t tmin);
	void SetDateChar(char *p);
 
private:
       char m_pDate[15];    //YYYYMMDDHHMMSS+\0
       long m_nSystemTime;
       static int m_nLen;
};

#endif
