/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>

int 	iscncol(int c);
void 	cutsp(char* text);
int 	cutword(char *text);

main()
{

	int		i, j, k;
	char	temp[300];

	//strcpy(temp, "地位1234567890123456789012345678901234567890123456789012345678901234567890");
	strcpy(temp, " （接上）新客户可享受各种最新优惠,旧客户则可获现金形式奖励两个月基本月租,详情请拨打活动专线87300228-8122.润迅感谢您的支持和关注");

	//strcpy(temp, "中华abc");

	printf(" len = %d!\n", strlen(temp));
	j = cutword(temp);

	printf(" word = %d\n", j);
}

int iscncol(int c)
{
	int	i;

	if( (c&0x80)==0 )
	{
		if( c<32 )
			return 1;
		else
			return 0;
	}else
		return 0;
}

void cutsp(char* text)
{
    int     i, count, length, omitted;

	count=0;

	while( iscncol(text[count]) || text[count]==0x20 )
		count++;

	omitted=0;
	length=strlen(text);

	for (i=0; i<=(length-count); i++)
		if (text[i+count]=='\r')
			omitted++;
		else
			text[i-omitted]=text[i+count];

	length=strlen(text);

	while( (length>0) && (iscncol(text[length-1])||text[length-1]==0x20) )
   	{
    	text[length-1]=0;
		length--;
	}
}

int cutword(char *text)
{
	int		i, c, len, sum;

	i = 0;
	sum = 0;

	len = strlen(text);

	while( i<len )
	{
		c = (unsigned char)text[i];
		
		if( c>0x7F )
		{
			i+=2;
			sum++;
		} else {
			i++;	
			sum++;
		}

	}

	return sum;

}
/* End */


