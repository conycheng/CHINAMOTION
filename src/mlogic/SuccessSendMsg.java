/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package mlogic;

public class SuccessSendMsg extends Thread {
    private int gwMsgId;
    public static void main(String[] args) {
    }
    public  SuccessSendMsg(int msgId){
        this.gwMsgId = msgId;
    }
    public void run(){
        delMsgByGWMsgId(this.gwMsgId);
    }
    private void delMsgByGWMsgId(int msgId){
        //del record form db
    }

}