/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
	Jeb.Wu

*/

#include <stdio.h>
#include <string.h>
#include <time.h>
#include <math.h>

#include "str_tools.h"

void Short2Hex(int n, char *buf)
{
	char	out[3];
	
	memset(out, '\0', sizeof(out));

	out[0] = (char)((n>>8) & 0xFF);
	out[1] = (char)(n & 0xFF);
	
	memcpy(buf, out, 2);

}

void Int2Hex(int n, char *buf)
{
	char	out[5];
	
	memset(out, '\0', sizeof(out));

	out[0] = (char)((n>>24) & 0xFF);
	out[1] = (char)((n>>16) & 0xFF);
	out[2] = (char)((n>>8) & 0xFF);
	out[3] = (char)(n & 0xFF);
	
	memcpy(buf, out, 4);

}

int Hex2Int(char *buf)
{
	int	n;
	
	n = ((buf[0] << 24) & 0xFF000000) 
		| ((buf[1] << 16) & 0xFF0000) 
		| ((buf[2] << 8) & 0xFF00) 
		| (buf[3] & 0xFF);

	return n;
}

unsigned long long Hex2llu(char *buf)
{
	unsigned long long 	n;

	n = ((buf[0] << 24) & 0xFF000000) 
		| ((buf[1] << 16) & 0xFF0000) 
		| ((buf[2] << 8) & 0xFF00) 
		| (buf[3] & 0xFF);

	return n;
}

int octet2bin(char *octet) 
{
  	int result=0;
	
	if (octet[0]>96)
    	result+=octet[0]-87;
  	else if (octet[0]>57)
    	result+=octet[0]-55;
  	else
    	result+=octet[0]-48;

  	result=result<<4;

	if (octet[1]>96 )
    	result+=octet[1]-87;
  	else if (octet[1]>57)
    	result+=octet[1]-55;
  	else
    	result+=octet[1]-48;

  	return result;
}


int str2binary(char *str, char *binary, int length)
{
  	int 	i;

	if( (length<=0)||((length%2)!=0) )
		return -1;

	memset(binary, '\0', sizeof(binary));

	for(i=0; i<length/2; i++)
    	binary[i]=octet2bin(str+(i<<1));
  	binary[length/2]=0;

	return length/2;
}

void binary2str(char *binary, char *str , int length)
{
  	int i;
  	char octett[5];

  	str[0]=0;
	
  	for (i=0; i<length; i++)
  	{
    	sprintf(octett,"%02X", (unsigned char)binary[i]);
    	strcat(str, octett);
  	}
}

void str2(char *src, int num)
{
    int     i;
	char    ch;

	for(i=0; i<num/2; i++)
	{
	 	ch = src[i];
	 	src[i] = src[num-i-1];
	 	src[num-i-1] = ch;
	}
}

void high_low(char *src, int len)
{
    int     i;
	char    ch;

	for(i=0; i<len/2; i++)
	{
	 	ch = src[i];
	 	src[i] = src[len-i-1];
	 	src[len-i-1] = ch;
	}
}

int Ull2Hex(unsigned long long u, char *hex)
{
	int     idx=0, i, len;
    char    buf[64], radix[20], bin[64];

	if( u<0 )
		return 0;
	
	memset(hex, 0, sizeof(hex));

	strcpy(radix, "0123456789ABCDEF");

	for (; u != 0; u/=16)
	  	buf[idx++] = radix[u%16];
	buf[idx] = 0;
 	
	len = strlen(buf);

    if( len%2 )
		strcat(buf, "0");

    str2(buf, strlen(buf));

    len = str2binary(buf, bin, strlen(buf));
	
	if( len<8 )
		memcpy(hex+8-len, bin, len);
	
    return len;
}

void Moto2(int n, char *buff)
{
	memset(buff, '\0', sizeof(buff));

	buff[0] = (n&0xF0)>>4|0x30;
	buff[1] = (n&0xF)|0x30;
}

void cutsp(char* text)
{
    int     i, count, length, omitted;

	count=0;

	while( (text[count]!=0)&&(text[count]==0x20||text[count]==0x09||text[count]==0x0A) )
		count++;

   	omitted=0;
   	length=strlen(text);

    for (i=0; i<=(length-count); i++)
        if (text[i+count]=='\r')
            omitted++;
        else
            text[i-omitted]=text[i+count];

  	length=strlen(text);

	while( (length>0)&&(text[length-1]==0x09||text[length-1]==0x20||text[length-1]==0x0A) )
	{
	   	text[length-1]=0;
      	length--;
	}
}

void cut_hl(char* text)
{
    int     i, count, length, omitted;

	count=0;

	while( (text[count]!=0)&&(text[count]==0x30||text[count]==0x09||text[count]==0x0A) )
		count++;

   	omitted=0;
   	length=strlen(text);

    for (i=0; i<=(length-count); i++)
        if (text[i+count]=='\r')
            omitted++;
        else
            text[i-omitted]=text[i+count];

}


void cutno(char *str)
{
	str[0] = ' ';
	str[1] = ' ';
	cutsp(str);
	
	if( (str[0]=='8')&&(str[1]=='6') )
	{
		str[0] = ' ';
		str[1] = ' ';
		cutsp(str);
	}
	return;

}

void cut_ctl(char *str)
{
	int		i, len, dit;
	
	len = strlen(str);

	for(i=0; i<len; i++)
	{
		dit = (unsigned char)str[i];	
		
		if( dit<20 )
			str[i] = ' ';

	}

	cutsp(str);

	return;
}

void cut86(char *str)
{
	cutsp(str);
	
	if( (str[0]=='8')&&(str[1]=='6') )
	{
		str[0] = ' ';
		str[1] = ' ';
		cutsp(str);
	}
	return;
}

void cut_str(char *src, char *str)
{
	int	i, len1, len2;

	cutsp(src);
	len1 = strlen(src);
	len2 = strlen(str);

	if( len1<len2 )
		return;

	if( strncmp(src, str, len2)==0 )
	{
		for(i=0; i<len2; i++)
			src[i] = ' ';
		
		cutsp(src);
	}

	return;
}

void add86(char *str)
{
	int		len;
	char	temp[128];

	memset(temp, '\0', sizeof(temp));

	cutsp(str);
	len = strlen(str)+2;
	sprintf(temp, "86%s", str);
	memcpy(str, temp, len);
	
	return;
}

void add_str(char *src, char *str)
{
	int		len, len1, len2;
	char	temp[128];

	memset(temp, '\0', sizeof(temp));
	
	cutsp(src);
	len2 = strlen(str);
	
	if( strncmp(src, str, len2)!=0 )
	{
		sprintf(temp, "%s%s", str, src);
		memcpy(src, temp, strlen(temp));
	}

	return;
}

void chop(char *str) 
{
	int i;

    if( str==NULL )
		return;

	i = strlen(str)-1;

	while((i >= 0) && (str[i] == '\r' || str[i] == '\n'))
		str[i--] = 0;
}

void cut_time(char *str)
{
	cutsp(str);
	
	if( (str[0]=='2')&&(str[1]=='0') )
	{
		str[0] = ' ';
		str[1] = ' ';
		cutsp(str);
	}
	return;
}

void str_bb(char *str)
{
  	int i, len;

    len = strlen(str);

	for(i=0; i<len; i++)
		if( str[i]==0x20 )
			str[i] = ':';
	return;
}


char *strsub(char *dest, char *src, size_t n, size_t m)
{
	char *tmp=dest;
	size_t len, i;
	
	if( (n<0)||(n>strlen(src)) ){
		*dest = '\0';
 		return tmp;
	}

	while( n-- )
		src++;

	while(m-- && (*dest++ = *src++) != '\0')
	/* nothing */;
	*dest = '\0';

 	return tmp;
}

int AsciiOrGb(char *str)
{
    int i;

	for(i=0; i<strlen(str); i++)
		if( str[i]&0x80 )
			return 1;
	return 0;
}

int IsDigitStr(char *str)
{
	int	i;

	for(i=0; i<strlen(str); i++)
		if( (str[i]<'0')||(str[i]>'9') )
			return 0;
	return 1;
}

int IsMobile(char *str)
{
	if( strlen(str)!=11 )
		return 0;

	if( IsDigitStr(str) )
		if( (str[0]=='1')&&(str[1]=='3') )
			return 1;
		else
			return 0;
	else
		return 0;
}

void TimeHex(char *str)
{
	time_t 	clock;
	struct 	tm *tptr;
	char        temp[15], buf[5];
	int         sum;

	time(&clock);
	tptr = localtime(&clock);
	sprintf(temp, "%d%02d%02d%02d%02d", tptr->tm_mon+1, tptr->tm_mday,tptr->tm_hour, tptr->tm_min, tptr->tm_sec);

	sum = atoi(temp);

    Int2Hex(sum, buf);
    memcpy(str, buf, 4);
}

void msg_stat(char *str)
{
	
	int		i, res, len;
	char	state[20];

	cutsp(str);

	if( IsDigitStr(str)	)
	{
		res = atoi(str);

		switch( res )
		{
			case 1:
				strcpy(str, "ENROUTE");
				break;

			case 2:
				strcpy(str, "DELIVRD");
				break;

			case 3:
				strcpy(str, "EXPIRED");
				break;

			case 4:
				strcpy(str, "DELETED");
				break;

			case 5:
				strcpy(str, "UNDELIV");
				break;

			case 6:
				strcpy(str, "ACCEPTD");
				break;

			case 7:
				strcpy(str, "UNKNOWN");
				break;

			case 8:
				strcpy(str, "REJECTD");
				break;

			default:
				strcpy(str, "UNKNOWN");
				break;
		}

	} else {
		
		len = strlen(str);
		
		if( len>7 )
			for(i=7; i<len; i++)
				str[i] = 0;
	}

}

int FindString(char *str, int len, char *buf, int type)
{
	int		pos, length, limt;

	pos = 0;
	memset(buf, '\0', sizeof(buf));

	while( pos<len )
	{
		limt = (unsigned char)str[pos];

		if( limt==type )
		{
			length = (unsigned char)str[pos+1]*256+(unsigned char)str[pos+2];

			if( length>3 )
			{
				memcpy(buf, str+pos+3, length-3);
				buf[length-3] = 0;
				return length-3;
			}else
				return 0;

		}else
			pos += (unsigned char)str[pos+1]*256+(unsigned char)str[pos+2];
	}
	
	return 0;
}

int ToString(char *buf, int len, int type, int length, char *value)
{
	int		tolen, bodylen;
	char	temp[512], tt[5], tmp[1024];
	
	if( len<0 )
		return 0;

	memset(temp, '\0', sizeof(temp));
	memset(tmp, '\0', sizeof(tmp));
	
	memcpy(tmp, buf, len);

	bodylen = length+3;
	Short2Hex(bodylen, tt);
	temp[0] = type;
	memcpy(temp+1, tt, 2);
	memcpy(temp+3, value, length);

	tolen = len+bodylen;
	memcpy(tmp+len, temp, bodylen);
	
	tmp[tolen] = 0;

	memcpy(buf, tmp, tolen);

	return tolen;
}

int Octet2Int(char *str)
{
    int     i, len, len1, n;
	char    temp[20], tt1[10], tt[10];

	memset(tt, '\0', sizeof(tt));
	
	strcpy(temp, str);
	len = strlen(temp);
	
	if( len%2!=0 )
	{
		str2(temp, len);
		strcat(temp, "0");
		str2(temp, len+1);
	}

	len1 = str2binary(temp, tt1, strlen(temp));

	if( len1> 4 )
		return -1;
	else 
		memcpy(tt+4-len1, tt1, len1);
	
	n = Hex2Int(tt);
	
	return n;
}

void add_time(char *str, int nhour)
{
 	struct tm   *tptr;
    time_t      clock;
	int			month[12]={31, 0, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
	int			year, mon, mday, hour, min, sec;
	int			n , m, left_day;
	char		temp[20];

	time(&clock);
	tptr = localtime(&clock);

	year = tptr->tm_year+1900;
	mon = tptr->tm_mon; 
	mday = tptr->tm_mday;
	hour = tptr->tm_hour; 
	min = tptr->tm_min; 
	sec = tptr->tm_sec;

	sprintf(temp, "%02d%02d%02d%02d%02d%02d", year%100, mon+1, mday, hour, min, sec);
	
	printf(" temp = %s!\n", temp);

	if( year%4==0&&(year%100)!=0 || year%400==0 )
		month[1]=29;
	else 
		month[1]=28;
	
	n = nhour/24;
	m = nhour%24;
	m = m+hour;

	if( m>23 )
	{
		m = m-24;
		n++;
	}

	memset(temp, '\0', sizeof(temp));

	if( n>30 || nhour==0 )
	{
		sprintf(temp, "%02d%02d%02d%02d%02d%02d", year%100, mon+1, mday, hour, min, sec);

	} else {

		n = n+mday;
		left_day = n-month[mon];

		if( left_day>0 )
		{
			if( mon==11 )
			{
				year++;
				mon=0;
				n = left_day;
			} else {

				if( left_day>month[mon+1] )
				{
					n = left_day-month[mon+1];
					mon++;
					mon++;
				} else {
					mon++;
					n = left_day;
				}
			}
		}
				
		sprintf(temp, "%02d%02d%02d%02d%02d%02d", year%100, mon+1, n, m, min, sec);
	}

	memcpy(str, temp, strlen(temp));
	str[strlen(temp)] = 0;

}


void cmpp_smsc_id(char *src, char *dest)
{
    int     n, m, m1, m2;
	char    temp[64];

	//月
	memcpy(&n, src, 2);
	n = ntohs(n);
	m = n & 0xF000;
	m = m>>12;
	sprintf(temp, "%02d", m);
	strcpy(dest, temp);

	//日
	memcpy(&n, src, 2);
	n = ntohs(n);
	m = n & 0x0F80;
	m = m>>7;
	sprintf(temp, "%02d", m);
	strcat(dest, temp);

	//时
  	memcpy(&n, src, 2);
    n = ntohs(n);
	m = n & 0x007C;
	m = m>>2;
	sprintf(temp, "%02d", m);
	strcat(dest, temp);

	//分
	memcpy(&n, src+1, 2);
	n = ntohs(n);
	m = n & 0x03F0;
	m = m>>4;
	sprintf(temp, "%02d", m);
	strcat(dest, temp);

	//秒
	memcpy(&n, src+2, 2);
	n = ntohs(n);
	m = n & 0x0FC0;
	m = m>>6;
	sprintf(temp, "%02d", m);
	strcat(dest, temp);

 	//中心号码7位
    memcpy(&n, src+2, 2);
	n = ntohs(n);
	m = n & 0x003F;

	memcpy(&n, src+4, 2);
	m1 = ntohs(n);

	m2 = (m<<16)+m1;

	sprintf(temp, "%d", m2);
	strcat(dest, temp);

	//系列号5位
	memcpy(&n, src+6, 2);
	n = ntohs(n);
	sprintf(temp, "%05d", n);
	strcat(dest, temp);

}

void sgip_smsc_id(char *src, char *dest)
{
	int     r1, r2;
	char    temp[64], tt[5];

	memset(tt, 0, sizeof(tt));
	memset(temp, 0, sizeof(temp));
	memset(dest, 0, sizeof(dest));

	memcpy(tt, src, 4);
	r1 = Hex2Int(tt);

	memset(tt, 0, sizeof(tt));
	memcpy(tt, src+4, 4);
	r2 = Hex2Int(tt);

	sprintf(temp, "%010d%010d", r1, r2);
	memcpy(dest, temp, strlen(temp));
}

void smia_smsc_id(char *src, char *dest)
{
    int     len;
	char    temp[32], tt[32];

	memset(tt, 0, sizeof(tt));
	
	strcpy(temp, src);
	len = strlen(temp);
	
	if( len%2!=0 )
	{
		str2(temp, len);
		strcat(temp, "0");
		str2(temp, len+1);
	}

	str2binary(temp, tt, strlen(temp));
	cmpp_smsc_id(tt, dest);
	
}

unsigned long long str_sum(char* str)
{
	
	int		i, len;
	unsigned long long	sum;

	sum=0;
	cut_hl(str);
	len = strlen(str);

	if( IsDigitStr(str) )
	{
		for(i=0; i<len; i++)
			sum+=(unsigned long long )((double)((unsigned char)str[i]-48)*pow(10, len-1-i));

		return sum;

	} else
		return 0;

}

/* End */

