/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef UMPPTYPE_H
#define UMPPTYPE_H

#include "sgiptype.h"
#define UMPP_VOICE_DIAL_UP	0x00000001
#define UMPP_VOICE_DIALUP_RESP	0x80000001
#define UMPP_RING_BACK	0x00000002
#define UMPP_RING_BACK_RESP	0x80000002
#define UMPP_CONNECT	0x00000003
#define UMPP_CONNECT_RESP	0x80000003
#define UMPP_VOICE_SEND_KEY	0x00000004
#define UMPP_VOICE_SEND_KEY_RESP 	0x80000004
#define UMPP_TRANSACTION_END	0x00000005
#define UMPP_TRANSACTION_END_RESP	0x80000005
#define VFREPORT	0x00000006
#define VFREPORT_RESP	0x80000006

#define UMPP_PLAY_VOICE	 7
#define UMPP_PLAY_VOICE_RESP 	0x80000007
#define UMPP_PLAY_TTS		0x00000008
#define UMPP_PLAY_TTS_RESP 	0x80000008
#define UMPP_VOICE_RECORD	0x00000009
#define UMPP_VOICE_RECORD_RESP	0x80000009
#define UMPP_FAX_SEND	0x0000000a
#define UMPP_FAX_SEND_RESP	0x8000000a
#define UMPP_HANG_UP	0x0000000b
#define UMPP_HANG_UP_RESP 	0x8000000b
#define UMPP_FAX_START	0x0000000c
#define UMPP_FAX_START_RESP	0x8000000c
#define UMPP_SP_VOICE_DIAL_UP	0x0000000d
#define UMPP_SP_VOICE_DIAL_UP_RESP	0x8000000d
#define UMPP_COUPLE	0x0000000e
#define UMPP_COUPLE_RESP	0x8000000e
#define UMPP_SP_COUPLE	0x0000000f
#define UMPP_SP_COUPLE_RESP	0x8000000f

#define UMPP_PUSH_PLAY	0x00000010
#define UMPP_PUSH_PLAY_RESP	0x80000010
#define UMPP_PUSH_FAX_SEND	0x00000011
#define UMPP_PUSH_FAX_SEND_RESP	0x80000011

#define UMPP_HEAD_LEN	60

typedef struct voice_content
{
	UINT_1 ContentType;
	UINT_1 ContentFormat;
	UINT_1 CodingType;
	UINT_4 ContentLength;
	char   ContentValue[1024];
}VOICE_CONTENT;

/////////////////////////////////////////////
//UMPP_ PLAY_VOICE   //播放语音

int CPlayVoice(
char * TContent,
char * TSessID,
UINT_1 OperatorType,
UINT_1 ReceiveType,
UINT_4 InterruptFlag1,
UINT_4 InterruptFlag2,
UINT_4 InterruptFlag3,
UINT_1 FixedFlag,
UINT_1 FixedValue,
UINT_1 TEndFlag,
UINT_1 TEndValue,
UINT_1 TimeOut,
UINT_1 TConfigNameLength,
char * TConfigNameValue,
UINT_1 TGrammarNameLength,
char * TGrammarNameValue,
char * TLanguage,
char *  TNetworkType,
UINT_1   TBargeInFlag,
UINT_1 TRelatingVoiceFileNameLength,
char *  TRelatingVoiceFileNameValue,
UINT_4  TExtendContentLength,
char *  TExtendContentValue,
UINT_1  TPlayWay,
UINT_1  TContentFormat,
UINT_1  TCodingType,
UINT_4  TContentLength,
char *  TContentValue,
UINT_4  TPrefixLength,
char * TPrefixValue,
char * Reserve
);

//UMPP_PLAY_TTS  从文本播放语音
int CPlayTts(char *TContent,
			char * TSessID,
			UINT_1 OperatorType,
			UINT_1 ReceiveType,
			char * InterruptFlag,
			UINT_1 FixedFlag, 
			UINT_1 FixedValue,
			UINT_1 TEndFlag,
			UINT_1 TEndValue,
			UINT_1 TimeOut,
			UINT_1 TConfigNameLength,
			char * TConfigNameValue,
			UINT_1 TGrammarNameLength,
			char * TGrammarNameValue,
			char * TLanguage,
            char *        TNetworkType,
            UINT_1        TBargeInFlag,
            UINT_1        TRelatingVoiceFileNameLength,
            char *        TRelatingVoiceFileNameValue,
            UINT_4        TExtendContentLength,
            char *        TExtendContentValue,
            UINT_1        TPlayWay,
            UINT_1        TContentFormat,
            UINT_1        TCodingType,
            UINT_4        TContentLength,
            char *        TContentValue,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve);

//UMPP_VOICE_RECORD 录音
int CVoiceRecord(char *TContent,
			char *        TSessID,
            UINT_4        TFixedTimeEnd,
            UINT_4        TMUTETime,
            UINT_1        TRecordEndFlag,
            UINT_1        TContentFormat,
            UINT_1        TCodingType,
            UINT_4        TContentLength,
            char *        TContentValue,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,            
			char *Reserve);	

//UMPP_FAX_SEND 发送传真		
int CFaxSend(char *TContent,
			char *        TSessID,
            UINT_1        TContentFormat,
            UINT_1        TCodingType,
            UINT_4        TContentLength,
            char *        TContentValue,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve);	

//UMPP_HANG_UP：强制对指定通道用户挂机
int CHangUp(char *TContent,
			char *        TSessID,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve);	

//UMPP_FAX_START：起动传真接收
int CFaxStart(char *TContent,
			char *        TSessID,
            UINT_1        TContentFormat,
            UINT_4        TContentLength,
            char *        TContentValue,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve);	

//UMPP_SP_VOICE_DIAL_UP：IAP传给语音系统的用户拔号请求
int CSpDialUp(char *TContent,
			char *        TSessID,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve);	

//UMPP_COUPLE :对指定的两个用户进行连接
int CCouple(char * TContent,
             char *        TSessID,
            UINT_2   ChannelIDSource,
            UINT_2   ChannelIDCouple,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve);	

//UMPP_SP_COUPLE :对指定的两个用户进行连接
int CSpCouple(char * TContent,
             char *        TSessID,
            UINT_2   ChannelIDSource,
            char *   UserPhoneCouple,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve);	

//UMPP_PUSH_PLAY：语音通知
int CPushPlay(char *TContent,
			char *        TSessID,
				UINT_1 TContentNumber,
				VOICE_CONTENT TVoiceContent[5],
				char *Reserve);

//MPP_PUSH_FAX_SEND：发送传真
int CPushFaxSend(char *TContent,
			    char *        TSessID,
				UINT_1 TContentNumber,
				VOICE_CONTENT TVoiceContent[5],
				char *Reserve);

#endif
