/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
package com.cm.mms;

import java.io.*;

public class TOOL
{
	public static byte Integer2Byte(int i)
	{
		return (byte)(new Integer(i).byteValue());
	}
	
	public static char[] Stream2Char(byte[] bytes)
	{
		int len = bytes.length /2;
		char [] ret = new char[len];
		
		for(int i=0;i< len; i++)
		{
			int temp1 = bytes[2*i];
			int temp2 = bytes[2*i+1];
			if(temp1 < 0)
				temp1 += 256;
			if(temp2 < 0)
				temp2 += 256;
			temp1 += 32;
			temp2 += 32;
			ret[i] = (char)((int) ((temp2 << 8) + (temp1 << 0)));		
		}
		return ret;
	}
   
	public static String Stream2String(byte[] bytes)
	{
		int len = bytes.length /2;
		char [] ret = new char[len];
		for(int i=0;i< len; i++)
		{
			int temp1 = bytes[2*i];
			int temp2 = bytes[2*i+1];
			if(temp1 < 0)
				temp1 += 256;
			if(temp2 < 0)
				temp2 += 256;
			ret[i] = (char)((int) ((temp2 << 8) + (temp1 << 0)));
		}
		return new String(ret);
	}
	
    public static String Stream2String(byte[] bytes, int iOffset, int iLength) {
        return new String(bytes, iOffset, iLength);
    }

	/**
	* may not use
	*/	
	public static byte[] ntohs(byte[] bytes)
	{
		byte[] hbytes = new byte[bytes.length];
		return hbytes;
	}

	/**
	Stream2Short
	*/ 
	public static int Stream2Short(byte b1, byte b2) 
	{
		int ch1 = b1;
		int ch2 = b2;
		if (ch1 < 0) ch1 += 256 ;
		if (ch2 < 0) ch2 += 256 ;
		return (int) ((ch2 << 8) + (ch1 << 0));
	}


    public static short Stream2Short(byte[] bytes, int iOffset) {
        int i1=(int)(bytes[iOffset + 1]);
        if (i1 < 0)
            i1 += 256;
        int i2=(int)(bytes[iOffset]);
        if (i2 < 0)
            i2 += 256;
        int iValue = (i1 | (i2 << 8));
        return (short)iValue;
    }
 
    public static int Stream2Integer(byte[] bytes, int iOffset,int len) 
    {
        int i=(int)(bytes[iOffset]);
        if (i < 0) i += 256;
        return i;
    }

    public static int Stream2Integer(byte[] bytes, int iOffset) 
    {
        int i1=(int)(bytes[iOffset + 3]);
        if (i1 < 0)
            i1 += 256;
        int i2=(int)(bytes[iOffset + 2]);
        if (i2 < 0)
            i2 += 256;
        int i3=(int)(bytes[iOffset + 1]);
        if (i3 < 0)
            i3 += 256;
        int i4=(int)(bytes[iOffset]);
        if (i4 < 0)
            i4 += 256;
        int i5 = i4 << 24;
        int iValue = i1 | (i2 << 8) | (i3 << 16) | (i4 << 24);
        return iValue;
    }

	public static int Stream2Integer(byte b1, byte b2, byte b3, byte b4) 
	{
		int ch1 = b1;
		int ch2 = b2;
		int ch3 = b3;
		int ch4 = b4;
		if (ch1 < 0) ch1 += 256 ;
		if (ch3 < 0) ch3 += 256 ;
		if (ch2 < 0) ch2 += 256 ;
		if (ch4 < 0) ch4 += 256 ;
		return (int) ((ch4 << 24) + (ch3 << 16) + (ch2 << 8) + (ch1 << 0));
	}

	/**
	获得某个属性的值，位置由iOffset指定，返回byte[]
	*/	
	public static byte[] Stream2Content(byte[] bytes, int iOffset)
	{
		byte[] contentByte;
		int contentLen = Stream2Short(bytes,iOffset)-3;
		contentByte = new byte[contentLen];
		try{
			System.arraycopy(bytes,(iOffset+2),contentByte,0,contentLen);
		}catch(Exception e){
			return null;
		}
		/**
		for(short i=0;i<contentLen;i++){
			contentByte[i] = bytes[iOffset+2+i];
		}
		*/
		return contentByte;
	}
	
	/**
	to NBS	
	*/ 	
	
	public static void Byte2Stream(byte[] dest,int iOffset,byte[] src)
	{
		try{
			System.arraycopy(src,0,dest,iOffset,src.length);
		}catch(Exception e){}
	}

    public static byte[] Short2Stream(short shortValue) 
    {
		//低字节在前，高字节在后
    	byte ret[] = new byte[2];
        ret[0] = (byte)(shortValue >> 8);
        ret[1] = (byte)shortValue;

		int a = ret[0];
		int b = ret[1];

		System.out.println("[0]=" + a);
		System.out.println("[1]=" + b);

        return ret;
    }

    public static void Short2Stream(byte[] bytes, int iOffset, short shortValue) 
    {
        bytes[iOffset] = (byte)(shortValue >> 8);
        bytes[iOffset + 1] = (byte)shortValue;
    }
    
    /**
    public static byte[] Short2Stream(short shortValue)
    {
    	byte[2] shortByte = new byte[2];
    	shortByte[0] = (byte)(shortValue >> 8);
    	shortByte[1] = (byte)shortValue;
    	return shortByte;
    }
    */
     
    public static byte[] Integer2Stream(int iValue) {
    	byte bytes[] = new byte[4];
        bytes[3] = (byte)iValue;
        bytes[2] = (byte)(iValue >> 8);
        bytes[1] = (byte)(iValue >> 16);
        bytes[0] = (byte)(iValue >> 24);
        return bytes;
    }

    public static void Integer2Stream(byte[] bytes, int iOffset, int iValue) {
        bytes[iOffset + 3] = (byte)iValue;
        bytes[iOffset + 2] = (byte)(iValue >> 8);
        bytes[iOffset + 1] = (byte)(iValue >> 16);
        bytes[iOffset] = (byte)(iValue >> 24);
    }

    public static byte[] Char2Stream(char ac[])
	{
		int i = ac.length * 2;
		byte bytes[] = new byte[i];
		
		for(int j = 0; j < ac.length; j++)
		{
			char c = ac[j];
			bytes[2 * j] = (byte)(c & 0xff);
			bytes[2 * j + 1] = (byte)((c & 0xff00) >> 8);
		}
		return bytes;
	}       

    public static byte[] String2Stream(String strValue) {
        int iCount = strValue.length();
    	byte bytes[] = new byte[iCount*2];
        for(int i = 0; i < iCount; i++) {
            char c = (char)strValue.charAt(i);
			bytes[2 * i] = (byte)(c & 0xff);
			bytes[2 * i + 1] = (byte)((c & 0xff00) >> 8);
        }
        return bytes;
    }

    public static void String2Stream(byte[] bytes, int iOffset, String strValue) {
        int iCount = strValue.length();
        for(int i = 0; i < iCount; i++) {
            bytes[iOffset + i] = (byte)strValue.charAt(i);
        }
    }
    
    public static short Integer2Short(int value)
    {
    	return (short)(new Integer(value).shortValue());
	}

    public static byte[] Octets2Stream(byte[] octets)
    {
    	int datalen = octets.length;
    	byte bytes[] = new byte[datalen];
		try{
			System.arraycopy(octets,0,bytes,0,datalen);
		}catch(Exception e){
		}
		return bytes;
    }

    public static void Octets2Stream(byte[] bytes,int iOffset,byte[] octets)
    {
    	int datalen = octets.length;
		try{
			System.arraycopy(octets,0,bytes,0,datalen);
		}catch(Exception e){
		}
		/**
		for(int i=0;i<datalen;i++){
			bytes[iOffset+i] = (byte)octets[i];
		}
		*/
    }
    
    public static byte[] EncapAttribute(byte code,byte[] attrValue)
    {
    	int len = attrValue.length + 3;
    	if(len <= 3){
    		return null;
    	}else{
	    	byte retValue[] = new byte[len + 3];
	    	retValue[0] = code;
	    	short slen = (short)( (new Integer(len)).shortValue() );
	    	Short2Stream(retValue,1,slen);
	    	try{
	    	   	System.arraycopy(retValue,3,attrValue,0,len);
	    	   	return retValue;
	    	}catch(Exception e){
	    		return null;
	    	}
	    }    	
    }
	
	/**
	*logs
	*/
	public String getConfigValue(String Keyword)
	{
		String value = "";
		return value;
	}
	
	public static byte[] Transfer(SMGPacket smgPacket)
	{
		byte dest[] = new byte[smgPacket.getPacketLength()];
		try{
			System.arraycopy(smgPacket.getMsgBuffer(),0,dest,0,smgPacket.getPacketLength());
			return dest;
		}catch(Exception e){
			System.out.println("Transfer error ...");
			return null;
		}
	}

    public static void MOLOG(String logs)
    {
        try{
           PrintWriter out1 = new PrintWriter(new BufferedWriter(new FileWriter("./logs/mo.log",true)));
           out1.println(new String(new java.util.Date()+  "      " + logs));
           out1.close();
        }catch(Exception ex){
        	ex.printStackTrace();
        }
    }

    public static void MTLOG(String logs)
    {
        try{
           PrintWriter out1 = new PrintWriter(new BufferedWriter(new FileWriter("./logs/mt.log",true)));
           out1.println(new String(new java.util.Date()+  "      " + logs));
           out1.close();
        }catch(Exception ex){
        	ex.printStackTrace();
        }
    }    
    
    public static void ERRLOG(String logs)
    {
        try{
           PrintWriter out1 = new PrintWriter(new BufferedWriter(new FileWriter("./logs/err.log",true)));
           out1.println(new String(new java.util.Date()+  "      " + logs));
           out1.close();
        }catch(Exception ex){
        	ex.printStackTrace();
        }
    }        
    
    public static void LOG(String logs)
    {
        try{
           PrintWriter out1 = new PrintWriter(new BufferedWriter(new FileWriter("./logs/std.log",true)));
           out1.println(new String(new java.util.Date()+  "      " + logs));
           out1.close();
        }catch(Exception ex){
        	ex.printStackTrace();
        }
    }    
    public static void SubmitLOG(String logs)
    {
        try{
           PrintWriter out1 = new PrintWriter(new BufferedWriter(new FileWriter("./logs/submit.log",true)));
           out1.println(new String(new java.util.Date()+  "      " + logs));
           out1.close();
        }catch(Exception ex){
        	ex.printStackTrace();
        }
    }        

    public static void GameLOG(String logs)
    {
        try{
           PrintWriter out1 = new PrintWriter(new BufferedWriter(new FileWriter("./logs/game.log",true)));
           out1.println(new String(new java.util.Date()+  "      " + logs));
           out1.close();
        }catch(Exception ex){
        	ex.printStackTrace();
        }
    }        

}
