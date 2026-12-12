/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
 * @(#)WebRecieverTest.java	 1.0  2003/02/25
 *
 * 版权所有 2003 华为技术有限公司
 */

package com.huawei.mms.demo;

import java.util.*;
import com.huawei.mms.pdu.*;
import com.huawei.mms.vas.*;

/**
 * 多媒体消息业务增值应用开发接口演示。Web方式接收多媒体消息
 * 该范例演示了 WEB接收方式的使用方法
 * 直接把该代码连同API的其他部分一起发布到WebServer上即可运作
 * @author 华为技术有限公司
 * @version 1.0
 */
public class WebReceiverTest extends MMServlet
{

    /**
     * 本方法是在抽象父类MMServlet中定义的抽象方法，
     * 用户只须实现该方法即实现了一个能够接收多媒体消息的Servlet。
     * 当有消息到达该Servlet时会自动回调用户实现的handle()方法。
     * @param message 收到的多媒体消息。
     */
    public void handle( MMessage message )
    {
        //就是对接收到的消息进行处理
        System.out.println( "收到多媒体消息，内容如下：" );
        System.out.println( "来自："+message.getFrom() );
        System.out.println( "标题："+message.getSubject() );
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
        System.out.println("消息内容：");
        //获取消息内容
        for ( Iterator i = message.getContents().iterator(); i.hasNext(); )
        {
            MMSContent mmc = (MMSContent)i.next();
            System.out.println(mmc.toString());//或者提取消息并进行相关操作
        }
    }
}