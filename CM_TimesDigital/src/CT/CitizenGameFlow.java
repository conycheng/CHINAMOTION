package  CT;

/**
 * Title:        CitizenTest
 * Description:
 * Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Company: China Motion IT Ltd.
 * @author Nash Tsai
 * @version 1.0
 */
import com.pocketnet.common.util.*;
import java.io.*;

public class CitizenGameFlow extends Thread
{
    String phoneId = "";
    String action = "";
    public CitizenGameFlow(String phoneId,String act){
        this.phoneId = phoneId;
        this.action = act;
    }
    public void run(){
        Processcommand(this.phoneId,this.action);
    }
	public static void Processcommand (String PhoneID, String Msg)
	{
		CitizenTest.DebugFlag = true;
        //CitizenTest.PC_EMULATION = true;
		try
		{
            PrintStream logFilePs = new PrintStream(new BufferedOutputStream(new FileOutputStream("Sms.log")));
            System.out.println(CitizenTest.PC_EMULATION);
            if (CitizenTest.PC_EMULATION)
			{
				CitizenTest citizenTest = new CitizenTest(System.out,
                                                          logFilePs,
                                                          System.in);
				citizenTest.run();
			}
			else
			{
				System.out.println("CT Start");
				CitizenTest citizenTest = new CitizenTest(PhoneID,Msg, logFilePs);
				Thread gameThread = new Thread(citizenTest);
				gameThread.start();
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}