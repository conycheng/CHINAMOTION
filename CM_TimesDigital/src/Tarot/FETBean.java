/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package Tarot;

//output html
import java.util.*;

class FETBean {

  //date
  /**
    取得日期Stirng
    exp:2001/05/01/12/23/55
   */
  static String beanDate() {
    Calendar date = Calendar.getInstance();
    StringBuffer now = new StringBuffer();
    now.append(date.get(Calendar.YEAR));
    int month = date.get(Calendar.MONTH) + 1;
    if (month < 10) {
      now.append("/0" + month);
    }
    else {
      now.append("/" + month);
    }
    int day = date.get(Calendar.DATE);
    if (day < 10) {
      now.append("/0" + day);
    }
    else {
      now.append("/" + day);
    }
    int hour = date.get(Calendar.HOUR_OF_DAY);
    if (hour < 10) {
      now.append("/0" + hour);
    }
    else {
      now.append("/" + hour);
    }
    int minute = date.get(Calendar.MINUTE);
    if (minute < 10) {
      now.append("/0" + minute);
    }
    else {
      now.append("/" + minute);
    }
    int second = date.get(Calendar.SECOND);
    if (second < 10) {
      now.append("/0" + second);
    }
    else {
      now.append("/" + second);
    }
    return now.toString();
  }

  static int beanSmsOutSerials() {
    String sql;
    int smsoutlog_serial;

    //smsoutlog_serial
    sql = "SELECT MAX(SMSOUT_SERIAL) FROM SMSOUTLOG";
    String serials[][] = FETConnectionPool.query(sql, 0);
    if (serials[0][0].equals(" ")) {
      smsoutlog_serial = 1;
    }
    else {
      smsoutlog_serial = Integer.parseInt(serials[0][0]) + 1;
    }
    return smsoutlog_serial;
  }
}
