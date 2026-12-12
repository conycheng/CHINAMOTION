/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
 * @(#)mms-mt.java	1.0  2003/11/21
 *
 * 
 */
package com.cm.mms;

import java.util.*;
import java.io.*;
import java.lang.Thread;

/**
 * @author cm
 * @version 1.0
 */

public class IdxNames
{
	private Hashtable hType;
	private Hashtable hName;

	private boolean debug;

	public IdxNames()
	{
		debug = false;
	}

	public void setDebug(boolean debug)
	{
		this.debug = debug;
	}

	public Hashtable getType()
	{
		return hType;
	}

	public Hashtable getName()
	{
		return hName;
	}

	private String getPureString(String a)
	{
		String aa = new String(a);
		String xx = "";

		char ch;
		for(int i =0;i<aa.length();i++)
		{
			ch = aa.charAt(i);
			int n;
			n = ch;
			if(ch == 10||ch == 13||ch == 32)
			{
				continue;
			}

			xx += ch;
		}

		return xx;
	}

	public boolean parse(byte[] content)
	{
		if(hType == null) hType = new Hashtable();
		if(hName == null) hName = new Hashtable();

		String strContent = new String(content);
		
		int pos;
		int i = 0;
		while(true)
		{
			pos = strContent.indexOf(" ");
			if(pos <0) break;

			String strType = strContent.substring(0,pos);
			strContent = strContent.substring(pos + 1);

			pos = strContent.indexOf("\r");
			if(pos <0) strContent.indexOf("\n");
			if(pos <0) break;

			String strName = strContent.substring(0,pos);
			strContent = strContent.substring(pos + 1);

			strType = getPureString(strType);
			strName = getPureString(strName);

			if(debug)
			{
				System.out.println("Type -->" + strType + "Q");
				System.out.println("Name -->" + strName + "Q");
			}
			
			hType.put(Integer.toString(i),strType);
			hName.put(Integer.toString(i),strName);

			i++;

		}
		if(hType.size() != hName.size())
			return false;

		return true;
	}

	public static void main_test(String[] args)
    {
		String idxName = "";

		byte []content;
		try
		{
			content = readFromFile("C:\\mms\\mt\\20031126\\001\\cmind.idx");
		}
		catch( IOException e )
		{
			content = new byte[0];
			e.printStackTrace();
		}


		System.out.println(new String(content));

		IdxNames h = new IdxNames();
		h.setDebug(false);

		System.out.println(h.parse(content));

		for(int i=0;i<h.getType().size();i++)
		{
			String Type = (String)h.getType().get(Integer.toString(i));
			String Name = (String)h.getName().get(Integer.toString(i));

			System.out.println("Type ----->" + Type);
			System.out.println("Name ----->" + Name);

		}
    }    
	
    private static byte[] readFromFile(String file_name) throws IOException
    {
        FileInputStream fin = new FileInputStream(file_name);
        byte [] buf = new byte[fin.available()];
        fin.read(buf);
        fin.close();
        return buf;
    }	
}
