/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import symantec.itools.db.pro.*;
import symjava.sql.*;
import java.util.Date;
import java.awt.*;
import java.awt.Event;
import java.awt.TextComponent;

public class FUMs  // Frequently used methods
{
    public final static long MILLIS_OF_DAY = 1000L*24L*60L*60L;
    //( Added by Deng Lin 1998-07-17 15:00
    public final static String SUFFIX = "#";
    public final static double INTEREST= 0.02;
    
    public static int start_cnt_date = 1;
    public static int bill_type;
    public static int payment_due;
    //)

    public static void doSleep(long msec) {
        try {
            Thread.currentThread().sleep(msec);
        } catch (InterruptedException e) {}
    }

    public static RelationView request(String sql) throws SQLException
    {
		RelationView rv = null;

		Request rq = new Request(Password.ecs,Password.customer);
		rq.setSQL(sql);
		rq.setOptimisticConcurrency("All");
		rq.setInitialRecordPosition("First");
		rv = new RelationView(rq);
		rv.setName("rv");

		return rv;
    }

    public static Request request() throws SQLException
    {
		Request rq = null;

        rq = new Request(Password.ecs,Password.customer);
		///rq.setSQL(sql);
		rq.setOptimisticConcurrency("All");
		rq.setInitialRecordPosition("First");

		return rq;
    }

    public static void lockTable(String tbl,boolean bLock)
    {
        String sql = bLock?("LOCK TABLE "+tbl+" IN SHARE MODE"):("UNLOCK TABLE "+tbl);

        try{
            Request rq = request();
            if(rq != null){
		        rq.setOptimisticConcurrency("All");
		        rq.setInitialRecordPosition("First");
                rq.setSQL(sql);
                rq.executeRequest();
            }
        }
        catch(SQLException e){
            System.out.println("Lock table "+tbl+"error: "+e);
        }
    }

    public static void setBoolean(RelationView rv,String field,boolean state) throws SQLException
    {
        String str = state?"t":"f";

        rv.setString(field,str);
    }

    public static boolean getBoolean(RelationView rv,String field) throws SQLException
    {
        boolean state = false;
        if(!rv.isNull(field)){
            String str = rv.getString(field);
            if(str != null && str.trim().equalsIgnoreCase("t")){
                state = true;
            }
        }
        return state;
    }

    public static void setString(RelationView rv,String field,String str) throws SQLException
    {
        if(str != null && str.length() > 0){
            rv.setString(field,str);
        }
        else{
            rv.setNull(field,1);
        }
    }

    public static void setString(RelationView rv,String field,String str,int len) throws SQLException
    {
        if(str != null && str.length() > 0){
            rv.setString(field,str);
        }
        else{
            rv.setNull(field,len);
        }
    }

    public static String getString(RelationView rv,String field) throws SQLException
    {
        String str = "";
        if(!rv.isNull(field)){
            str = rv.getString(field);
            if(str != null){
                str = str.trim();
            }
            else str = "";
        }

        return str;
    }

    public static double roundoff(double number, int dec) {
        try {
            double multiplier = java.lang.Math.pow(10, dec);
            number *= multiplier;
            number = java.lang.Math.round(number);
            return number/multiplier;
        } catch (ArithmeticException e) {
            return number;
        }
    }

    public static String toDecimal(float val,int dec)
    {
        /* Deleted by Deng Lin 1998-05-11 10:00
        long base = 1;
        val = (float) roundoff((double) val, dec);
        for(int i = 0 ; i < dec ; i++) base *= 10;
        long lval = (long)(val*base);

        String s = "";
        s += lval/base;
        s += ".";

        lval %= base;
        for(base /= 10 ; lval < base ; base /= 10){
            s += "0";
            if(lval == 0 && base == 10) break;
        }
        s += lval;

        return s;
        */

        //( Added by Deng Lin 1998-05-11 10:00
        // Adjust val
        boolean negative = false; 
        if( val < 0 )
        {
          negative = true;
          val = -val;
        }
        
        long base = 1;
        //val = (float) roundoff((double) val, dec);
        for(int i = 0 ; i < dec ; i++) base *= 10;
        //long lval = (long)(val*base);
        long lval = java.lang.Math.round( (double)(val*base) );

        String s = "";
        s += lval/base;
        s += ".";

        lval %= base;
        for(base /= 10 ; lval < base ; base /= 10){
            s += "0";
            if(lval == 0 && base == 10) break;
        }
        s += lval;

        if( negative )
          s = "-"+s;

        return s;
        //)
    }

    public static java.util.Date parseServicedate(String day) {
        // Have to be in the format mm/dd/yyyy hh:nn:ss or yyyy-mm-dd hh:nn:ss.mmm
        String d = new String(day);
        java.util.Date date = new java.util.Date();
        if (day.indexOf('/')!=-1) {
            try{
                int index = 0,i;
                String delimit = "// ::";
                String da[] = new String[delimit.length()+1];

                for(i = 0 ; i < delimit.length() ; i++){
                    if((index = d.indexOf(delimit.charAt(i))) != -1){
                        da[i] = d.substring(0,index);
                        d = d.substring(index+1);
                    }
                    else{
                        da[i] = d;
                        break;
                    }
                }

                System.out.println("IndexOf '/': " + da[0] + "," + da[1] + "," + da[2]);
                //date.setMonth(Integer.parseInt(da[0])-1);
                //date.setDate(Integer.parseInt(da[1]));
                int year = Integer.parseInt(da[2]);
                if (year >= 1900) year -= 1900;
                date.setYear(year);
                date = new java.util.Date(date.getYear(), Integer.parseInt(da[0])-1, Integer.parseInt(da[1]));
                //date.setHours(0);
                //date.setMinutes(0);
                //date.setSeconds(0);
                // date.setHours(Integer.parseInt(da[3]));
                // date.setMinutes(Integer.parseInt(da[4]));
                // date.setSeconds(Integer.parseInt(da[5]));
            }
            catch(Exception e){
                System.out.println(e);
                date = null;
            }
        }
        else if (day.indexOf('-')!=-1) {
            try{
                int index = 0,i;
                String delimit = "-- ::";
                String da[] = new String[delimit.length()+1];

                for(i = 0 ; i < delimit.length() ; i++){
                    if((index = d.indexOf(delimit.charAt(i))) != -1){
                        da[i] = d.substring(0,index);
                        d = d.substring(index+1);
                    }
                    else{
                        da[i] = d;
                        break;
                    }
                }
                //System.out.println("IndexOf '-': " + da[0] + "," + da[1] + "," + da[2]);
                int year = Integer.parseInt(da[0]);
                if (year >= 1900) year -= 1900;
                date = new java.util.Date(year, Integer.parseInt(da[1], 10)-1, Integer.parseInt(da[2], 10));
                //date.setYear(year);
                //date.setMonth(Integer.parseInt(da[1], 10)-1);
                //date.setDate(Integer.parseInt(da[2], 10));
                //date.setHours(0);
                //date.setMinutes(0);
                //date.setSeconds(0);
            }
            catch(Exception e){
                System.out.println(e);
                date = null;
            }
        }
        return date;
    }

    public static java.util.Date parseDate(String day)
    {
        //d must in format according dateToString
        String d = new String(day);
        Date date = new Date();
        try{
            int index = 0,i;
            String delimit = "-- ::.";
            String da[] = new String[delimit.length()+1];

            for(i = 0 ; i < delimit.length() ; i++){
                if((index = d.indexOf(delimit.charAt(i))) != -1){
                    da[i] = d.substring(0,index);
                    d = d.substring(index+1);
                }
                else{
                    da[i] = d;
                    break;
                }
            }

            int year = Integer.parseInt(da[0]);
            if(year >= 1900) year -= 1900;
            //date.setYear(year);
            //date.setMonth(Integer.parseInt(da[1])-1);
            //date.setDate(Integer.parseInt(da[2]));
            //date.setHours(Integer.parseInt(da[3]));
            //date.setMinutes(Integer.parseInt(da[4]));
            //date.setSeconds(Integer.parseInt(da[5]));
            date = new java.util.Date(year, Integer.parseInt(da[1])-1, Integer.parseInt(da[2]), Integer.parseInt(da[3]), Integer.parseInt(da[4]), Integer.parseInt(da[5]));
        }
        catch(Exception e){
            System.out.println(e);
            date = null;
        }

        return date;
    }

 	public static String SecondsToHMS(long secs)
	{
	    if(secs < 0) secs = 0;
	    int hours = (int)(secs/(60*60l));
	    int minutes = (int)((secs%(60*60l))/60l);
	    int seconds = (int)(secs%60l);

	    String HMS = "";

	    if(hours < 10){
            HMS += "0";
        }
        HMS += String.valueOf(hours)+":";
        if(minutes < 10){
            HMS += "0";
        }
        HMS += String.valueOf(minutes)+":";
	    if(seconds < 10){
	        HMS += "0";
	    }
	    HMS += String.valueOf(seconds);

	    return HMS;
    }

    public static String AdvAMonth(java.util.Date d) {
// In format mm/dd/yyyy hh:mm:ss
        int yr = d.getYear();
        int mn = d.getMonth();
        int dy = d.getDate();
        java.util.Date dd = new java.util.Date(yr, d.getMonth() + 1, 1);
        int dim = getDaysInMonth(1900 + yr, dd.getMonth() + 1);
        if (dim > dy) dd.setDate(dy);
        else dd.setDate(dim);
        return dateToString(dd);

        //d.setDate(1);
        //d.setMonth(d.getMonth()+1);
        //int dim = getDaysInMonth(1900 + yr, d.getMonth() + 1);
        //if (dim > dy) d.setDate(dy);
        //else d.setDate(dim);
        //return dateToString(d);
    }

    public static String pureDateToString(java.util.Date d)
    {
        //year from 1970 to 2037 (70-137)
        //month from 0 to 11 (0-11)
        //day from 1 to 31 (1-31)
        //No time info.
        int value;
        String date = "";

        value = 1900 + d.getYear();
        ///if(value < 10) date += "000";
        ///else if(value < 100) date += "00";
        ///else if(value < 1000) date += "0";
        date += value;
        date += "-";

        value = 1 + d.getMonth();
        if(value < 10) date += "0";
        date += value;
        date += "-";

        value = d.getDate();
        if(value < 10) date += "0";
        date += value;

        date += " 00:00:00.0";
        //System.out.println("date: " + date);
        return date;
    }

    public static String dateToString(java.util.Date d)
    {
        //year from 1970 to 2037 (70-137)
        //month from 0 to 11 (0-11)
        //day from 1 to 31 (1-31)
        int value;
        String date = "";

        value = 1900 + d.getYear();
        ///if(value < 10) date += "000";
        ///else if(value < 100) date += "00";
        ///else if(value < 1000) date += "0";
        date += value;
        date += "-";

        value = 1 + d.getMonth();
        if(value < 10) date += "0";
        date += value;
        date += "-";

        value = d.getDate();
        if(value < 10) date += "0";
        date += value;
        date += " ";

        value = d.getHours();
        if(value < 10) date += "0";
        date += value;
        date += ":";

        value = d.getMinutes();
        if(value < 10) date += "0";
        date += value;
        date += ":";

        value = d.getSeconds();
        if(value < 10) date += "0";
        date += value;

        date += ".0";
        //System.out.println("date: " + date);
        return date;
    }

    public static String getSystemTime()
    {

        java.util.Date da=new java.util.Date();
        String date;

        /* Deleted by Deng Lin 1998-11-03 10:00
        // Y2K Error
        if(da.getYear()<70){
    	    date="20"+da.getYear()+"-"+(da.getMonth()+1)+"-"+da.getDate()+" "+da.getHours()+":"+da.getMinutes()+":"+da.getSeconds()+".0";
    	}
    	else{
    	    date="19"+da.getYear()+"-"+(da.getMonth()+1)+"-"+da.getDate()+" "+da.getHours()+":"+da.getMinutes()+":"+da.getSeconds()+".0";
        }
        */
        //( Added by Deng Lin 1998-11-03 10:00
    	date=(da.getYear()+1900)+"-"+
    	     (da.getMonth()+1)+"-"+da.getDate()+" "+
    	     da.getHours()+":"+da.getMinutes()+":"+da.getSeconds()+".0";
        //)
        
        return date;//ToString(new java.util.Date());
    }

    public static String getSystemDate()
    {

        java.util.Date da=new java.util.Date();
        int yr, mn, dt;
        String date;

        /* Deleted by Deng Lin 1998-11-03 10:00
        // Y2K Error
        if (da.getYear() < 70) yr = 2000 + da.getYear();
        else yr = 1900 + da.getYear();
        */
        //( Added by Deng Lin 1998-11-03 10:00
        yr = 1900 + da.getYear();
        //)
        
        mn = da.getMonth() + 1;
        dt = da.getDate();
    	date=yr+"-"+(mn>9?String.valueOf(mn):"0"+String.valueOf(mn))+"-"+(dt>9?String.valueOf(dt):"0"+String.valueOf(dt))+" 00:00:00.0";
        return date;//ToString(new java.util.Date());
    }

    public static String getSystemDate(int Format1)
    {
        java.util.Date da=new java.util.Date();
        int yr, mn, dt;
        String date;
        
        /* Deleted by Deng Lin 1998-11-03 10:00
        // Y2K Error
        yr = da.getYear();
        */
        //( Added by Deng Lin 1998-11-03 10:00
        yr = da.getYear()+1900;
        //)
        
        mn = da.getMonth()+1;
        dt = da.getDate();
    	date=yr+"/"+(mn>9?String.valueOf(mn):"0"+String.valueOf(mn))+"/"+(dt>9?String.valueOf(dt):"0"+String.valueOf(dt));
        return date;
    }

    //day must follow yyyy-mm-dd HH:MM:SS.OOOOO  (if mm < 10 ahead with 0, dd < 10 ahead with 0, ...)
    public static String dayOffset(String day,int offset)
    {
        String date = null;
        java.util.Date d = parseDate(day);

        if(d != null){
            long millis = d.getTime() + ((long)offset)*MILLIS_OF_DAY;
            d.setTime(millis);
            date = dateToString(d);
        }

        return date;
    }
    
    /* Deleted by Dlin 1999-01-29 14:00
    //( Added by Deng Lin 1998-11-02
    // Normal day offset + 2 working days
    public static String dayOffset_a2(String day,int offset)
    {
        String date = null;
        long millis;
        int dayOfWeek;
        java.util.Date d = parseDate(day);
        
        if(d != null){
            // -1 day
            millis = d.getTime() - (long)MILLIS_OF_DAY;
            d.setTime(millis);

            // +2 working days
            dayOfWeek = d.getDay();
            if( dayOfWeek==0 || dayOfWeek==1 || dayOfWeek==2 || dayOfWeek==3  )
                offset += 2;
            else if(  dayOfWeek==4 || dayOfWeek==5 )
                offset += 4;
            else  // only saturday=6
                offset +=3; 
            // +1 day adjust
            offset += 1;
            
            millis = d.getTime() + ((long)offset)*MILLIS_OF_DAY;
            d.setTime(millis);
            date = dateToString(d);
        }

        return date;
    }
    //)
    */

    //( Added by Deng Lin 1999-01-29 14:00
    // Normal day offset + 2 working days
    public static String dayOffset_a2(String day,int offset)
    {
        String date = null, year="", month="";
        int i_year, i_month;
        long millis;
        java.util.Date d = parseDate(day);
        String sql;
        RelationView sd_vw;

        // month-1 
        i_year = 1900 + d.getYear();
        i_month = d.getMonth();
        if( i_month == 0 ) {
          i_month=12;
          i_year -= 1;
        }
        year += i_year;
        if(i_month < 10) month += "0";
        month += i_month;

        try{
            sql = "SELECT send_date FROM informix.tblSendDate ";
            sql+= " Where year='"+year+"' And month='"+month+"'";
            sd_vw = FUMs.request(sql);
            if(sd_vw != null && sd_vw.first()){
                date = sd_vw.getString("send_date");
            }
            else{
                new ErrorMessageBox("错误: 读取数据库表tblSendDate时发生错误.").show();
            }
        }
        catch (SQLException e){
            new ErrorMessageBox("错误: " + e.getMessage()).show();
        }

        return dayOffset(date,offset);
    }
    //)

    public static String dayOffset(java.util.Date d,int offset)
    {
        String day;

        if(d != null){
            long millis = d.getTime() + ((long)offset)*MILLIS_OF_DAY;
            java.util.Date date = new java.util.Date(millis);
            day = dateToString(date);
        }
        else{
            day = null;
        }

        return day;
    }

    public static int getDaysInMonth(int y,int m)
    {
        int day[] = { 31,28,31,30,31,30,31,31,30,31,30,31 };

        //System.out.println("Year: " + y + ", Month: " + m);
        if(m < 1) m = 1;
        else if(m > 12) m = 12;
        int days = day[m-1];
        if(m == 2 && (y%4 == 0) && !(y%100 == 0 && y%400 != 0)){
            days = 29;
        }
        return days;
    }

    public static int getHZStart(String str)
    {
        int i;
        for(i = 0 ; i < str.length() ; i++){
            if(str.charAt(i) >= 0xb0) break;
        }

        return i;
    }

    public static String filterHZ(String str)
    {
        int start,i,len;
        String strNoHZ = "";
        len = str.length();
        quit:
        for(i = 0,start = 0 ; i < len ; ){
            for( ; i < len && str.charAt(i) < 0xb0 ; i++) ;
            strNoHZ += str.substring(start,i);

            for(i += 2 ; i < len && str.charAt(i) >= 0xb0 ; i += 2) ;
            start = i;
        }

        return strNoHZ;
    }

  	public static void hzTxtProc(Event event)
  	{
	    TextComponent tc = (TextComponent)(event.target);
        String str0 = tc.getText();
        String str = filterHZ(str0);
        if(!str.equals(str0)){
            tc.setText(str);
            int i = getHZStart(str0);
            tc.select(i,i);
        }
    }

    public static boolean wildSearch(String sstr, String pattern) {
        if (sstr.length()==0 && pattern.length()==0) return true;
        else if (pattern.length()==0 && sstr.length() > 0) return false;
        else {
            byte tsstr[]=new byte[1024], tpttn[]= new byte[1024];
            sstr.getBytes(0, sstr.length(), tsstr, 0);
            pattern.getBytes(0, pattern.length(), tpttn, 0);
            if (tpttn[0] == '%') {  //Is Wild card
                if (pattern.length() == 1) return true; //All conditions met for sure.
                else {
                    while (tpttn[1] == '%') {  //Make sure only 1 wild card character exists.
                        pattern = pattern.substring(1, pattern.length());
                        if (pattern.length() == 1) return true; // Only 1 "%" left so all conditions must be met.
                        pattern.getBytes(0, pattern.length(), tpttn, 0);
                    }
                    for (int i=0; i<sstr.length(); i++) {
                        if (tsstr[i] == tpttn[1]) {
                            if (wildSearch(sstr.substring(i, sstr.length()), pattern.substring(1, pattern.length())))
                                return true;
                        }
                    }
                    return false;
                }
            }
            else {  // Normal characters
                while (tsstr[0] == tpttn[0]) {
                    if (sstr.length()==1) {
                        if (pattern.length()==1) return true;   //is last character, perfect match.
                        else if (pattern.length()==2 && tpttn[1]=='%') return true; //last character of pattern is "%", no problem.
                        else return false;  //sorry, sstr too short!
                    }
                    else if (pattern.length()==1) return false; //oops, pattern ended prematurely
                    else {
                        sstr = sstr.substring(1, sstr.length());
                        pattern = pattern.substring(1, pattern.length());
                        sstr.getBytes(0, sstr.length(), tsstr, 0);
                        pattern.getBytes(0, pattern.length(), tpttn, 0);
                        if (tpttn[0] == '%')
                            return wildSearch(sstr, pattern);
                    }
                }
                return false;   //Don't match!
            }
        }
    }
    
    //(*******Added by Deng Lin 1998-11-25**************
    public static void GetSysSettings() {
        String sql;
        RelationView abi_vw;

        try{
            sql = "SELECT billing_type,billing_offset,payment_due,start_cnt_date FROM informix.tblSettings ";
            abi_vw = FUMs.request(sql);
            if(abi_vw != null && abi_vw.first()){
                bill_type = abi_vw.getInt("billing_type");
                payment_due = abi_vw.getInt("payment_due");
                start_cnt_date = abi_vw.getInt("start_cnt_date");
            }
            else{
                new ErrorMessageBox("错误: 读取系统资料时发生错误.").show();
            }
        }
        catch (SQLException e){
            new ErrorMessageBox("错误: " + e.getMessage()).show();
        }
    }

    // Returns the first invoice_date according to bill_type.
    public static String FirstInvoiceDate(String service_date) {
        int billing_offset = 0;
        java.util.Date d = parseServicedate(service_date);
        if (bill_type == 0){ // anniversary: billing after days of the next month
            return AdvAMonth(d);
        }
        else{ // monthly: billing in the 1st day of next month
            java.util.Date dd;
            if( d.getDate()>=start_cnt_date )  
              dd = new java.util.Date(d.getYear(), d.getMonth()+1, start_cnt_date);
            else
              dd = new java.util.Date(d.getYear(), d.getMonth(), start_cnt_date);

            return dateToString(dd);
        }
    }
    //)***************************************************

    //( Added by Dlin 1999-03-05 16:00
    private static long modsig(long l) {   // takes appropriate significant figure out of a long integer
        long size = new Double(Math.log((double) l)/Math.log(10)).longValue() + 1;
        if (size < 15) return l;   // no need to convert.
        double modifier = Math.pow(10, size - 15);
        double res = Math.round(((double) l) / modifier);
        return new Double(res).longValue() / 10 * new Double(modifier * 10).longValue();
    }
    
    public static String doubleToString(double d, int dec) {
        String pre, t="";
        if (d<0) {      // take care of negative number
            pre="-";
            d=-d;
        }
        else pre="";
        long l = new Double(d).longValue();
        double r = java.lang.Math.pow(10, dec);
        if (new Float(Math.abs(Math.log(d)/Math.log(10))).longValue() + dec + 1 >= 18){
            double dd = (d - (double)l);   // Do a round up at requested decimal point
            dd = dd * r;
            dd = dd - (double) new Double(dd).longValue();
            if (dd>0.5) {
                d = d + 5 * java.lang.Math.pow(10, -(dec+1));
            }
            t += String.valueOf(l);     //Start conversion process
            d = d - (double) l;
            if (d!=0){
                t = t+".";
                while (d!=0 && dec>0) {
                    d = d * 10;
                    l = new Double(d).longValue();
                    t = t+ String.valueOf(l);
                    d = d - (double) l;
                    dec --;
                }
            }
        }
        else{
            d = Math.round(d * r);
            l = modsig(new Double(d).longValue());
            t = String.valueOf(l);     //Start conversion process
            if(t.length()<dec){
                int j=0,len=0;
                String t1="";
                t1 += "0.";
                for(j=0;j<(dec-t.length());j++){
                    t1 += "0";
                }
                t1 += t;
                t = t1;
            }
            else if(!t.equals("0")){
                t = t.substring(0,t.length() - dec)+"."+t.substring(t.length()-dec, t.length());
            }
        }
        int i=0;
        for(i=t.length();i>0;i--){
            if((t.indexOf(".")!=-1) && t.substring(i-1,i).equals("0")){
                t = t.substring(0,i-1);
            }
            else if(t.substring(i-1,i).equals(".")){
                t = t.substring(0,i-1);
                break;
            }
            else break;
        }
		int pos = t.indexOf(".");
		if(pos==0){t = "0" + t;}
		else if(pos==-1){t += ".";}
		pos = t.indexOf(".");
		int strlen = t.length();
		if((strlen-pos-1)<dec){
			for(i=0;i<(dec+pos+1-strlen);i++){
				t += "0";
			}
		}

		//(jdeng modified 98.12.16 start
		strlen = t.length();
		//jdeng modified end)

		if(strlen == pos+1){
		    t = t.substring(0, t.length()-1);
		}
        return pre+t;
    }
    //)
}

interface BssOpSafe
{
    public void run();
    public void requestCancel();
    public void lockTable(boolean bLock);
}