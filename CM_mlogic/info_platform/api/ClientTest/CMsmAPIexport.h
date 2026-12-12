/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
//CMsmAPIexport.h

// (c) 深圳市润迅通信有限公司 2002
//

//初始化接口
extern "C" BOOL WINAPI IFInitInterface(LPCTSTR lpszUserName,			//用户名
									   LPCTSTR lpszPassWord,			//口令	
									   LPCTSTR lpszNetTimeout,			//网络超时值
									   bool bProxyFlag,					//代理标志
									   LPCTSTR lpszProxyServer,			//代理服务器地址
									   LPCTSTR lpszProxyUser,			//代理服务器用户名
									   LPCTSTR lpszProxyPassword		//代理服务器密码
									   );

//退出接口
extern "C" BOOL WINAPI IFExitInterface();

//提交短消息
extern "C" BOOL WINAPI SubmitSM(LPCTSTR lpszMobileNumber, 				//手机号码
							    LPCTSTR lpszShortMessage,				//信息内容
							    char* lpErrorMessage					//返回：失败原因
							    );