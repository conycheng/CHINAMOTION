/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;

import client.cm.ebms.cmc.share.*;
import client.cm.*;
import java.io.*;
import java.io.Serializable;

/**
	* 功能:将字符串在GB码和UNICODE码之间转换
	* 公司:深圳易网通电子有限公司
	* 作者:zhangguihua
	* 日期:1999-9-2
	*/

public class charType extends CMCFraObj implements Serializable{
public final static int GBCODE   = 1111;
public final static int UNICODE  = 2222;
public charType() {
}
public static int isGB_Unicode(String sInput){
    int i=0;
    int iChar=0;
    int iLength=sInput.length();
    while (i<iLength) {
        iChar=(int)sInput.charAt(i);
        if (iChar>128 || iChar<0) {
           break;
        }
        i++;
    }
    if (i==iLength)  {
        return (GBCODE+UNICODE);  //sInput is empty or only ASCII string.
    }
    if ((iChar & 0xff00)!=0xff00 && (iChar & 0xff00)!=0x0) {
        return (UNICODE);
    }else {
        iChar = iChar & 0x00ff;
        if (iChar>160 && iChar<248)  {
            return (GBCODE);
        }else {
            return (UNICODE);
        }
    }
}
public static String UnicodeToGB(String sInput)
{
    int i;
    int iLength;
    if(sInput==null)    return "";
    
    if (isGB_Unicode(sInput)==UNICODE)  {
         return sInput;
    }
    else {
         iLength=sInput.length();
         byte[] bBytes=new byte[iLength];
         for (i=0;i<iLength;i++)  {
              bBytes[i]=(byte)sInput.charAt(i);
         }
         try {
              return (new String(bBytes,"GB2312"));
         }catch(Exception e) {
              System.out.println("characters convert failed!  "+e);
              return null;
         }
    }
}

String GBByteToUnicode(byte[] btInput,int iLength) {
    String sOutput="";
    for (int i=0;i<iLength;i++) {
        if (btInput[i]!=0x0d)  {
            sOutput=sOutput+(char)(0x00ff&btInput[i]);
        }
    }
    return GBToUnicode(sOutput);
}


public static String GBToUnicode(String sInput)
{

    int iLength=0;
    int i,j;
    short stChar;
    String stringTemp="";
    if(sInput==null)    return "";
    if (isGB_Unicode(sInput)==GBCODE)  {
         return sInput;
    }
    else {
         // get the unicode string length
         j=sInput.length();
         for (i=0;i<j;i++) {
              stChar=(short)sInput.charAt(i);
              if (stChar<128 && stChar>-1)  {
                   iLength++;
              }else {
                   iLength+=2;
              }
         }

         try {
              byte[] bBytes=sInput.getBytes("GB2312");
              for(i=0;i<iLength;i++)  {
                   stringTemp=stringTemp+(char)bBytes[i];
              }
         }catch(Exception e) {
              System.out.println("CHARACTER CONVERT FAILED! "+e);
              return null;
         }
         return (stringTemp);
    }
}


public static byte[] UnicodeToGBByte(String sInput)   {
    String sOutput="";
    int iLength=sInput.length();
    char cChar;
    for (int i=0;i<iLength;i++) {
        cChar=sInput.charAt(i);
        if (cChar=='\n') {
            if (isGB_Unicode(sInput)!=GBCODE) {
                sOutput=sOutput+(char)0x0d+(char)0x0a;
            }
        }  else {
            sOutput=sOutput+cChar;
        }
    }

    sOutput=UnicodeToGB(sOutput);
    iLength=sOutput.length();
    byte[]  bBytes=new byte[iLength];
    for(int i=0;i<iLength;i++)  {
        bBytes[i]=(byte)sOutput.charAt(i);
    }
    return (bBytes);
}


public static int GBByteLength(String sInput)   {

    if (isGB_Unicode(sInput)==GBCODE)  {
        return(sInput.length());
    }

    int iLength=0;
    int iInputLength=sInput.length();
    short stChar;
    short stReturn=(short)'\n';
    for (int i=0;i<iInputLength;i++)    {
        stChar=(short)sInput.charAt(i);
        if (stChar<128 && stChar>-1 && stChar!=stReturn)    {
            iLength++;
        }else {
            iLength=iLength+2;
        }
    }
    return (iLength);
}

}

