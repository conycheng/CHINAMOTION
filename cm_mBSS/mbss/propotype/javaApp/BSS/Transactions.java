/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import FUMs;
import BillingSubsystem;

public class Transactions extends ImportUsages
{
    public Transactions(BillingSubsystem site)
    {
        super(site);
    }

    public synchronized void run()
    {
        //// lock tblTransactionLog when in this method
        try{ // for finally
            site.addReport(this,"started by "+opr_name);
            ///lockTable(true);
            procRecords();
            if(bRequestCancel){
                site.addReport(this,"canceled");
            }
            else{
                site.addReport(this,"stopped");
            }
        }
        finally{
            ///lockTable(false);
        }
    }

    // the following methods implements BssOpSafe
    public void lockTable(boolean bLock)
    {
        FUMs.lockTable("informix.tbltransactionlog",bLock);
    }
}
