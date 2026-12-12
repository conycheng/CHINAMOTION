/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
  	Jeb.Wu

  	BIG5<--->UNICODE
*/

#include <string.h>
#include <stdio.h>

#include "u2big.h"
#include "big2u.h"

/*
typedef unsigned char     BYTE; 
typedef unsigned short	  WORD;

#define HIBYTE(w)   ((BYTE) (((WORD) (w) >> 8) & 0xFF)) 
#define LOBYTE(w)   ((BYTE) (w)) 
*/

/* UNICODE-->BIG5 */
int UNI_BIG5(unsigned char *InBuf, int nLen);

/* BIG5-->UNICODE */
int BIG5_UNI(unsigned char *InBuf, int nLen);


int UNI_BIG5( unsigned char *InBuf, int nLen )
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
		t1 = (U2BIG[Index]>>8)&0xFF;
		t2 = U2BIG[Index];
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


int BIG5_UNI( unsigned char *InBuf, int nLen )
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
		if( (Temp[0]&0x80)==0 ){  //ASCII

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

		if( (Temp[0]>=0xA1) && (Temp[0]<=0xF9) ) 
		{

			if( (Temp[1]>=0x40) && (Temp[1]<=0x7E) )
			{
				Index = (Temp[0]-0xA1)*159 + (Temp[1]-0x40);

				t1 = (BIG2U[Index]>>8)&0xFF;
				t2 = BIG2U[Index];
				pTemp[0]=t1;
				pTemp[1]=t2;

			} else if( (Temp[1]>=0xA1) && (Temp[1]<=0xFE) ) {

				Index = (Temp[0]-0xA1)*159+Temp[1]-0xA0+63;

				t1 = (BIG2U[Index]>>8)&0xFF;
				t2 = BIG2U[Index];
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


