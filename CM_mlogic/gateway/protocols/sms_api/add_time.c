/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>

int add_day(int oyear, int omon, int oday, int add_days);
int count_year(int sumday);
int count_day(int year, int month, int day);
int count_nyr(int year, int off_day);

int main()
{
	int		i, j, k, res;
	
	res = count_day(2002, 3, 10);
	printf(" count_day = %d!\n", res);
	
	res = add_day(2002, 1, 1, 68);
	printf(" add_day = %d!\n", res);

	res = count_nyr(2003, 40);
	printf(" count_nyr = %d!\n", res);
	
	return 0;
}


int add_day(int oyear, int omon, int oday, int add_days)
{
    int i, res, mon[12];
    int	sumday, left_day, cur_year, cur_sumday;

    mon[0]=31; mon[2]=31; mon[3]=30; mon[4]=31;  mon[5]=30; mon[6]=31;
    mon[7]=31; mon[8]=30; mon[9]=31; mon[10]=30; mon[11]=31;

    if( oyear%4==0&&(oyear%100)!=0 || oyear%400==0 )
		mon[1]=29;
    else 
		mon[1]=28;
	
   	sumday = (oyear-1)*365+(oyear-1)/4-(oyear-1)/100+(oyear-1)/400+count_day(oyear, omon, oday)+add_days;
	
	cur_year = count_year(sumday);

   	cur_sumday = (cur_year-1)*365+(cur_year-1)/4-(cur_year-1)/100+(cur_year-1)/400;

	left_day = sumday-cur_sumday;

	res = count_nyr(cur_year, left_day);

	return res;
}

int count_year(int sumday)
{
	int		i, res;

	i=1;
	res = 0;

	if( sumday<365 )
		return -1;

	for(;;)
	{
    	res = (i-1)*365+(i-1)/4-(i-1)/100+(i-1)/400;

		if( res>=sumday )
			break;
		else
			i++;
	}

	return i-1;
}

/*
	int	year	年
	int	month	月
	int	day		日
		
	return		当年的天数
*/

int count_day(int year, int month, int day)
{
    int i, res, mon[12];
    int	sumday;

    mon[0]=31; mon[2]=31; mon[3]=30; mon[4]=31;  mon[5]=30; mon[6]=31;
    mon[7]=31; mon[8]=30; mon[9]=31; mon[10]=30; mon[11]=31;
	
	sumday = 0;

    if( year%4==0&&(year%100)!=0 || year%400==0 )
		mon[1]=29;
    else 
		mon[1]=28;
	
	if( month>12 || month<1 )
		return -1;

	if( day<1 || day>mon[month-1] )
		return -1;

	res = month-1;
	
	if( res==0 )
		sumday = day;
	else {
    	for(i=0; i<res; i++)
	    	sumday +=mon[i];
		sumday+=day;	
	}	
	return sumday;
}

/* 
	int year		年份
   	int off_day 	偏移天数 
   
   	return			10000*year+100*month+day
*/

int count_nyr(int year, int off_day)
{

    int i, n, res, mon[12], mons[12];
    int	sumday, left_day;

	if( off_day<1 || off_day>366 )
		return -1;

    mon[0]=31; mon[2]=31; mon[3]=30; mon[4]=31;  mon[5]=30; mon[6]=31;
    mon[7]=31; mon[8]=30; mon[9]=31; mon[10]=30; mon[11]=31;
	
	for(i=0; i<12; i++)
		mons[i] = 0;

    if( year%4==0&&(year%100)!=0 || year%400==0 )
		mon[1]=29;
    else 
		mon[1]=28;
		
	for(i=0; i<12; i++)
		if( i==0 )
			mons[i] = mon[i];
		else
			mons[i] = mons[i-1]+mon[i];
	
	for(i=0; i<12; i++)
		if( mons[i]>=off_day )
		{
			n = i;
			i = 12;
		}
	
	if( n==0 )
		left_day = off_day;
	else 
		left_day = off_day-mons[n-1];

	res = 10000*year+100*(n+1)+left_day;
	return res;
}

/* End */

