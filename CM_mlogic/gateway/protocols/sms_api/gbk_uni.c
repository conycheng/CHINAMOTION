/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
  	Jeb.Wu

  	GBK<-->UNICODE 
*/

#include <string.h>
#include <stdio.h>

#include "u2gbk.h"
#include "gbk2u.h"

/*
extern unsigned short BIG2GBK[];
extern unsigned short GBK2U[];
*/

/*
typedef unsigned char     BYTE; 
typedef unsigned short	  WORD;

#define HIBYTE(w)   ((BYTE) (((WORD) (w) >> 8) & 0xFF)) 
#define LOBYTE(w)   ((BYTE) (w)) 
*/

/* GBK<-->UNICODE */
int UNI_GBK(unsigned char *InBuf, int nLen);
int GBK_UNI(unsigned char *InBuf, int nLen);

int UNI_GBK( unsigned char *InBuf, int nLen )
{
	int  	len, Index, Count;
	unsigned char 	t1, t2;	
	unsigned char *pTemp, *Temp, T_Inbuf[1440];

	Temp = InBuf;
	pTemp = T_Inbuf;
	Count = 0;
	len = 0;

	if( nLen>1024 )
		nLen = 1024;

	while( Count<nLen )  
	{

		if( (Temp[0]==0) && ((Temp[1]&0x80)==0) )
		{
			pTemp[0] = Temp[1]&0x7F;
			pTemp++;
			len++;
			Temp+=2;
			Count+=2;
			continue;
		}

		if( nLen==Count+1 )
			break;

		Index=( (unsigned char)Temp[0] )*256+(unsigned char )Temp[1]-128;
		t1 = (U2GBK[Index]>>8)&0xFF;
		t2 = U2GBK[Index];
		pTemp[0]=t1;
		pTemp[1]=t2;

		pTemp+=2;
		len+=2;
		Temp+=2;
		Count+=2;
	}

	memcpy(InBuf, T_Inbuf, len);
	InBuf[len] = 0x00;

	return len;
}


int GBK_UNI( unsigned char *InBuf, int nLen )
{
	int  	len, Index, Count;
	unsigned char 	t1, t2;	
	unsigned char *pTemp, *Temp, T_Inbuf[1440];

	Temp = InBuf;
	pTemp = T_Inbuf;
	Count = 0;
	len = 0;

	if( nLen>1024 )
		nLen = 1024;

	while( Count<nLen )  
	{
		if( (Temp[0]&0x80)==0 )   //ASCII
		{   

			pTemp[0]=0;
			pTemp[1] = Temp[0];
			Temp++;
			Count++;
			pTemp+=2;
			len+=2;
			continue;
		}

		if( nLen==Count+1 )
			break;

		if( (Temp[0]>0x80) && (Temp[0]<0xFF) )
		{
			if( (Temp[1]>=0x40) && (Temp[1]<=0xFE) )
			{
				Index=( (unsigned char)Temp[0]-129 )*192+(unsigned char )Temp[1]-64;
				t1 = (GBK2U[Index]>>8)&0xFF;
				t2 = GBK2U[Index];
				pTemp[0]=t1;
				pTemp[1]=t2;

			} else {

				pTemp[0]=0x30;
				pTemp[1]=0x00;
			}

			Temp+=2;
			Count+=2;

		} else {

			pTemp[0]=0x30;
			pTemp[1]=0x00;
			Temp+=2;
			Count+=2;
		}

		pTemp+=2;
		len+=2;
	}

	memcpy(InBuf, T_Inbuf, len);
	InBuf[len] = 0x00;

	return len;
}

/* End */

