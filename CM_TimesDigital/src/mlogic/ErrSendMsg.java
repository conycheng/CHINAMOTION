/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package mlogic;

public class ErrSendMsg extends Thread {
    private int gwMsgId;
    public static void main(String[] args) {
    }
    public ErrSendMsg(int gwMsgId){
        this.gwMsgId = gwMsgId;
    }
    private void sendMsgAgain(){

    }
    public void run(){
        sendMsgAgain();
    }
}