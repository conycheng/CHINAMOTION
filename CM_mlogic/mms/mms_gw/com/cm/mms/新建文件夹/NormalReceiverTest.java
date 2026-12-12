/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
 * @(#)NormalRecieverTest.java	1.0 2003/02/25
 *
 * 版权所有 2003 华为技术有限公司
 */

package com.huawei.mms.demo;

import java.util.*;
import com.huawei.mms.pdu.*;
import com.huawei.mms.vas.*;
import java.io.*;

/**
 * 多媒体消息业务增值应用开发接口演示。
 * 该范例演示了 普通应用接收方式的使用方法
 * @author华为技术有限公司
 * @version 1.0
 */
public class NormalReceiverTest implements MMessageHandle
{
    /**
     * 该方法用于对从MMSC传递过来的消息进行处理
     * @param message 原始消息
     */
    public void handle(MMessage message)
    {
        //1.	用户实现消息处理接口
        //就是对接收到的消息进行处理
        System.out.println( "收到多媒体消息，内容如下：" );
        System.out.println( "来自：" + message.getFrom() );
        System.out.println( "标题：" + message.getSubject() );
        System.out.println( "消息ID：" + message.getMessageId() );
        Vector to = message.getTo();
        if( to != null )
        {
            int size = to.size();
            for ( int i = 0; i < size; i ++ )
            {
                MMSAddress tmp = (MMSAddress)to.get( i );
                if( tmp != null )
                {
                    System.out.println( "发送方号码：" + tmp.getAddress() );
                }
            }
        }

        System.out.println( "消息内容：" );
        //获取消息内容
        for ( Iterator i = message.getContents().iterator(); i.hasNext(); )
        {
            MMSContent mmc = (MMSContent)i.next();
            System.out.println(mmc.toString());//或者提取消息并进行相关操作
        }
    }

    /**
     * 主程序入口
     * @param args
     */
    public static void main( String[] args )
    {
        //2.    创建接收代理
        MMReceiver receiver = new MMReceiver();
        //设置侦听端口
        receiver.setListenPort(1234);

        //3.	注册消息处理过程
        receiver.setMessageHandle( new NormalReceiverTest() );

        //4.	启动接收线程
        receiver.start();
        //等待用户在控制台上按回车结束，否则程序会马上终止
        try
        {
            System.in.read();
        }
        catch( IOException e )
        {
        }
        receiver.stop();
    }
}
