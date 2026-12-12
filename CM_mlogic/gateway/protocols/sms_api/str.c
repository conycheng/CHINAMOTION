/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>

int add_day(int oyear, int omon, int oday, int newday);
int jj_day(int year, int month, int day);
int jj_year(int n);

int main()
{
	int		i, j, k, res;
	
	res = jj_day(2002, 3, 10);
	printf(" jj_day = %d!\n", res);
	
	res = add_day(2002, 1, 1, 69);
	printf(" add_day = %d!\n", res);

	res = jj_mon(2003, 1);
	printf(" jj_mon = %d!\n", res);
	
	return 0;
}


int add_day(int year, int omon, int oday, int newday)
{
    int i, res, mon[12];
    int	sumday, left_day, o_year, o_sumday;

    mon[0]=31; mon[2]=31; mon[3]=30; mon[4]=31;  mon[5]=30; mon[6]=31;
    mon[7]=31; mon[8]=30; mon[9]=31; mon[10]=30; mon[11]=31;

    if( year%4==0&&(year%100)!=0 || year%400==0 )
		mon[1]=29;
    else 
		mon[1]=28;
	
   	sumday=(year-1)*365+(year-1)/4-(year-1)/100+(year-1)/400+jj_day(year, omon, oday)+newday;
	
	o_year = jj_year(sumday);

   	o_sumday=(o_year-1)*365+(o_year-1)/4-(o_year-1)/100+(o_year-1)/400;

	left_day = sumday-o_sumday;
	printf(" o_year = %d!\n", o_year);
	printf(" left_day = %d!\n", left_day);

	res = jj_mon(o_year, left_day);

	return res;
}

int jj_year(int n)
{
	int		i, sumday;

	i=1;
	sumday = 0;

	if( n<365 )
		return -1;

	for(;;)
	{
    	sumday=(i-1)*365+(i-1)/4-(i-1)/100+(i-1)/400;

		if( sumday>=n )
			break;
		else
			i++;
	}

	return i-1;
}

int jj_day(int year, int month, int day)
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

int jj_mon(int year, int mday)
{

    int i, n, res, mon[12], mons[12];
    int	sumday, left_day;

	if( mday<0 || mday>366 )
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
		if( mons[i]>=mday )
		{
			n = i;
			i = 12;
		}
	
	if( n==0 )
		left_day = mday;
	else 
		left_day = mday-mons[n-1];

	res = 10000*year+100*(n+1)+left_day;
	return res;
}

/* End */

