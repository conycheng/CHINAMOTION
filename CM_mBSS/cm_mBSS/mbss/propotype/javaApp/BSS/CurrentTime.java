/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.util.Date;
class CurrentTime extends Thread
{
    ECS parent;
    public CurrentTime(ECS p){
        parent=p;
    }
    public void run(){
        while(true){
            Date d=new Date();
            /* Deleted by Deng Lin 1998-11-04 10:00
            parent.currentTime.setText(FUMs.dateToString(d).substring(2, 19));
            */
            //( Added by Deng Lin 1998-11-04 10:00
            parent.currentTime.setText(FUMs.dateToString(d).substring(0, 19));
            //)
            try{
                sleep(1000);
            }
            catch(InterruptedException e){
                new ErrorMessageBox(ECS.ecs,"´íÎó: " + e.getMessage()).show();
            }
        }
    }
}

