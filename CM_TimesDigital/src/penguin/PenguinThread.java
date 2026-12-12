/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package penguin;

import com.pocketnet.common.util.*;


public class PenguinThread extends Thread
{
	PenguinTools penguinTools=new PenguinTools();

	PenguinThread()
	{
		start();
	}

	public void run()
	{
		while (true)
		{
			System.out.println("");
			System.out.println("Penguin:"+FETBean.beanDate());
			myExec();
			System.out.println("Penguin:1"+FETBean.beanDate());
			try{
				this.sleep(1000);// execute every minute
			}catch (InterruptedException e){}
			System.out.println("End Penguin:"+FETBean.beanDate());
		}
	}

	public void myExec()
	{
		try
		{
			while (true)
			{
				System.out.println("Penguin myExc:"+FETBean.beanDate());
				penguinTools.updateDay();
				System.out.println("Penguin myEx123456:"+FETBean.beanDate());
				for (int i=1;i<=10;i++)
				{
					System.out.println("Penguin myExc0:"+FETBean.beanDate());
					penguinTools.sendEvent();
					penguinTools.checkGameFinished();
					penguinTools.checkEventTimeOut();
					penguinTools.deleteNoAlive();
					this.sleep(10000);// execute every minute
				}
			}
		}
		catch (InterruptedException e)
		{}
	}

	public void mystop()
	{
		this.stop();
	}


}