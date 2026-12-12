/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package penguin;
// An simple example for MGW-S MQ Version
// 2001/02/15 by Eris


import java.io.*;
import java.lang.*;
import java.util.*;

public class PenguinStart
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("Starting....");
			PenguinThread penguinThread = new PenguinThread();
			BufferedReader in=new BufferedReader(new InputStreamReader(System.in));

			while (true)
			{

				if(in.readLine().equals("c"))
				{
					System.out.println("getc");
					penguinThread.stop();
					//mqgetMgr.mystop();
					break;
				}

			}

		}
		catch (IOException e)
		{

		}
	}
}

