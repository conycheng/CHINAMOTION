/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include<iostream>
#include<stdio.h>
#include<stdlib.h>
#include<string>
#include<string.h>


//#include "inc.h"
//#include "base.h"

#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>
#include "smspipe.h"

#include "../console/common/log.h"

#define  GW2SMMID_PIPE            "/var/gw_to_smmid_pipe"
#define  SMMID2GW_PIPE            "/var/smmid_to_gw_pipe"

extern std::string ToSCP;
extern std::string FromSCP;

int fdO,fdI;

CSmsPipe CSmsPipe::m_SmsPipe;

CSmsPipe::CSmsPipe()
{
}

bool CSmsPipe::Open()
{
   if(ToSCP =="")
      ToSCP = GW2SMMID_PIPE; 

   if(FromSCP =="")
      FromSCP = SMMID2GW_PIPE; 

   m_fdIN = open(ToSCP.c_str(), O_WRONLY|O_NDELAY);
   if(m_fdIN == -1){        
    //  mkfifo(GW2SMMID_PIPE, S_IFIFO|0777);
    //  m_fdIN = open(GW2SMMID_PIPE, O_WRONLY|O_NDELAY);
        if(m_fdIN == -1){                     	                 
           cout << "open PIPE: \"" << ToSCP << "\" Error" << endl; 
           //return false;
        }
   }else     
        cout << "open PIPE: \"" << ToSCP << "\" OK" << endl; 

   m_fdOUT = open(FromSCP.c_str(), 
//	SMMID2GW_PIPE,
	O_RDONLY|O_NDELAY);
//	cout << "PIPE OUT:" << m_fdOUT << endl;
   if(m_fdOUT == -1){        
     // mkfifo(SMMID2GW_PIPE, S_IFIFO|0777);
     // m_fdOUT = open(SMMID2GW_PIPE, O_RDONLY|O_NDELAY);
        if(m_fdOUT == -1){                     	                 
           cout << "open PIPE: \"" << FromSCP << "\" Error" << endl; 
           //return false;
        }
    }else
        cout << "open PIPE: \"" << FromSCP << "\" OK" << endl; 
fdO = m_fdOUT;
fdI = m_fdIN;
//int len;
// int   rtn = read(m_fdOUT, &len,4);//pdata, 4);
//cout << len << endl;

    return true;
}

	

CSmsPipe::~CSmsPipe()
{
   close(m_fdIN);
   close(m_fdOUT);	
}	



int  CSmsPipe::SendMsg(char  *pdata, int length)

{
   	m_fdIN = fdI;

   	if(m_fdIN <= 0)
	{
		cout << "上行发送管道出错:"  << m_fdIN << endl;
      		//return 0;
		m_fdIN = open(ToSCP.c_str(), O_WRONLY|O_NDELAY);
		Log::log("mo-pipe","MO PIPE Error");
	}
   	char *msg = pdata;


	int rtn;

   	rtn = write(m_fdIN,msg,length);
   	char msg1[1024];
        memset(msg1,0,sizeof(msg1));
        sprintf(msg1,"MO = %d",rtn);
        Log::log("mo-pipe",msg1);

   	if(rtn <= 0){ //FULL or Break;	
		m_fdIN = -9;
      		return rtn;
	}

   	int sendcnt = rtn;

   	while(sendcnt != length){
		rtn = write(m_fdIN,msg+sendcnt,length-sendcnt);
		if(rtn <= 0){      	 	
			m_fdIN = -9;
      	    		return sendcnt;

      	 }else{

      	    sendcnt += rtn;  

      	 }      
//	char msg1[1024];
//	memset(msg1,0,sizeof(msg1));
//	sprintf(msg1,"MO L = %d",length); 	    
//	Log::log("sm",msg1);

   }	//end while.

} 

int CSmsPipe::ReadLen(char* pdata)
{
	char len[4];
	m_fdOUT = fdO;
	if(m_fdOUT <= 0)
	{
//	cout << "File handle Wrong!" << endl;
		Log::log("mt-pipe","MT PIPE Error");
		return 0;
 	}

 	int rtn = 0;	      
  	rtn = read(m_fdOUT, len,4);//pdata, 4);	     
  	if(rtn == 0){       //FIFO break;
      		//Log::log("sm","FIFO break");
		return -1;
   	}else if(rtn < 0){  //FIFO empty.
		//Log::log("sm", "MT FIFO empty");
      		return 0;	
  	}
	//cout << " in processing " << endl;
	int ll;
	memcpy(&ll,len,4);

	ll = ntohl(ll);
	char msg[1024];
	memset(msg,0,sizeof(msg));
	sprintf(msg,"MT = %d",ll);
	Log::log("mt-pipe",msg);
     	return ll;
}


int  CSmsPipe::RecvMsg(char  *pdata, int length)
{
	m_fdOUT = fdO;

   	if(m_fdOUT <= 0)
	{
		cout << "下行接收管道出错！ " << endl;
		Log::log("mt-pipe","MT Pipe!");
      		return 0;
	}
   	int rtn = 0;	      

   	int len = ReadLen(pdata);
   	if (len <= 0)
	{
		//cout << "get data len " << len << endl;
	 	return 0;
	}
   	rtn = read(m_fdOUT, pdata, len - 4);	     
   	cout << "Get Recv Len is " << rtn ;
   	if(rtn == 0){       //FIFO break;
      		return -1;
   	}else if(rtn < 0){  //FIFO empty.
      		return 0;	
   	}
   	cout << "信息从管道内成功读入!" << endl;

   	return rtn;

}	



/*
int  CSmsPipe::RecvMsg(char  *pdata, int length)
{
   if(m_fdOUT <= 0)
      return 0;

   int rtn = 0;	      
   rtn = read(m_fdOUT, pdata, length);	     
   if(rtn == 0){       //FIFO break;
      return -1;
   }else if(rtn < 0){  //FIFO empty.
      return 0;	
   }

   cout << "信息从管道内成功读入!" << endl;

   return rtn;

   	      

}	

*/
