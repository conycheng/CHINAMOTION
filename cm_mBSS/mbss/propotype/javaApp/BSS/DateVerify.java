/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.io.*;
import java.io.StreamTokenizer;

//suport date format:
//      yy-mm-dd h:m:s.ms
//      yy-mm-dd
//      yy/mm/dd h:m:s.ms
//      yy/mm/dd
//      yyyy-mm-dd h:m:s.ms
//      yyyy-mm-dd
//      yyyy/mm/dd h:m:s.ms
//      yyyy/mm/dd
//      h:m:s
//      h:m:s.ms

public class DateVerify
{
    private static int getDaysInMonth(int y,int m)
    {
        int day[] = { 31,28,31,30,31,30,31,31,30,31,30,31 };

        if(m < 1) m = 1;
        else if(m > 12) m = 12;
        int days = day[m-1];
        if(m == 2 && (y%4 == 0) && !(y%100 == 0 && y%400 != 0)){
            days = 29;
        }
        return days;
    }

    private static int parseYear(int y)
    {
        if(y >= 0 && y < 100){
            if(y < 20){
                y += 2000;
            }
            else{
                y += 1900;
            }
        }
        else if(y < 0 || y > 9999) y = -1;

        return y;
    }

    private static int parseValue(int d,int min,int max)
    {
        if(d < min || d > max) d = -1;
        return d;
    }

    public static String verify(String date)
    {
        StreamTokenizer stk = new StreamTokenizer(new StringBufferInputStream(date.trim()));
        int step = 0; //year-0,'/'-1,month-2,'/'-3,day-4,hour-5,':'-6,min-7,':'-8,sec.minisec-9
        int nDate[] = new int[7]; //year,month,day,hour,min,sec,minisec
        int index;
        int tagDate = '/';
        String validDate = null;

        stk.ordinaryChar('/');
        stk.ordinaryChar('-');
        stk.ordinaryChar(':');

        for(index = 0 ; index < 7 ; index++) nDate[index] = -1;
        try{
            for(index = -1; stk.nextToken() != stk.TT_EOF; ){
                ///System.out.println(">> "+step+": "+stk.ttype);
                ///System.out.println(">> "+stk.sval);
                ///System.out.println(">> "+stk.nval);
                ///System.in.read();
                if((step == 0 || step == 2 || step == 4 || step == 5 || step == 7 || step == 9)
                    && stk.ttype == stk.TT_NUMBER){
                    nDate[++index] = (int)(stk.nval);
                    if(step == 9){
                        nDate[6] = (int)((stk.nval-(int)(stk.nval))*10); //minisec
                    }
                    step++;
                }
                else if(step == 1){
                    if(stk.ttype == '/' || stk.ttype == '-'){
                        tagDate = stk.ttype;
                        step++;
                    }
                    else if(stk.ttype == ':'){
                        nDate[3] = nDate[0]; //hour = year
                        nDate[0] = -1; //year = -1
                        step = 7;
                        index = 3;
                    }
                    else break;
                }
                else if((step == 3 && stk.ttype == tagDate) ||
                        ((step == 6 || step == 8) && stk.ttype == ':')){
                    step++;
                }
                else break;
            }
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        ///for(index = 0 ; index < 7 ; index++){
        ///    System.out.println(index+": "+nDate[index]);
        ///}

        if(step == 5 || step == 10){ // only date
            int year,month,day;
            year = parseYear(nDate[0]);
            month = parseValue(nDate[1],1,12);
            day = parseValue(nDate[2],1,31);

            if(year >= 0 && month > 0 && day > 0 && day <= getDaysInMonth(year,month)){
                validDate = year+"-"+month+"-"+day;

                if(step == 10){
                    int hour,min,sec,minisec;
                    hour = parseValue(nDate[3],0,23);
                    min = parseValue(nDate[4],0,59);
                    sec = parseValue(nDate[5],0,59);
                    minisec = nDate[6];

                    if(hour >= 0 && min >= 0 && sec >= 0){
                        validDate += " "+hour+":"+min+":"+sec;
                        if(minisec >= 0){
                            validDate += "."+minisec;
                        }
                    }
                    else validDate += " 0:0:0.0";
                }
                else validDate += " 0:0:0.0";
            }
        }

        stk = null;
        return validDate;
    }
}

