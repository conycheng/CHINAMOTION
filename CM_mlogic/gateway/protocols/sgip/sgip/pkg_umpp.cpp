/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
 * name:pkg_umpp.cpp
 *
 * 2001-05-29 Guowp 
 *
 * Description: SGIP EXTEND PACKAGE 
 */

#include <iostream.h>
#include <stdio.h>
#include <string.h>
#include <stdlib.h>
#include "pkg_umpp.h"
#include <sys/types.h>
#include <netinet/in.h>
#include <inttypes.h>
///////////////////////////////////
/* Functoin:CPlayVoice
 * Description:Create a CPlayVoice Package
 * output : TContent
 * return : PackageLength
 */

//UMPP_PLAY_VOICE   //播放语音
int CPlayVoice(char *TContent,
			char * TSessID,
			UINT_1 OperatorType,
			UINT_1 ReceiveType,
			UINT_4  InterruptFlag1,
			UINT_4  InterruptFlag2,
			UINT_4  InterruptFlag3,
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
			char *Reserve)
{
	int i;
	int offset = 0;
	UINT_2 tmp2;
	UINT_4 tmp4;
	
	tmp4 = htonl(UMPP_PLAY_VOICE);
	memcpy( TContent+offset,&tmp4 ,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

	memcpy( TContent+offset,TSessID,56 );
	offset += 56;

        memcpy( TContent+offset,&OperatorType,1);
	offset += 1;
	
	memcpy( TContent+offset,&ReceiveType,1);
	offset += 1;

	memcpy( TContent+offset,&InterruptFlag1,4 );
	offset += 4;

   memcpy( TContent+offset,&InterruptFlag2,4 );
    offset += 4;

    memcpy( TContent+offset,&InterruptFlag3,4 );
    offset += 4;

	
	memcpy( TContent+offset,&FixedFlag,1 );
	offset += 1;

	memcpy( TContent+offset,&FixedValue,1 );
	offset += 1;

	memcpy( TContent+offset,&TEndFlag,1 );
	offset += 1;

	memcpy( TContent+offset,&TEndValue,1 );
	offset += 1;

	memcpy( TContent+offset,&TimeOut,1 );
	offset += 1;

	memcpy( TContent+offset,&TConfigNameLength,1 );
	offset += 1;
	
	memcpy( TContent+offset,&TConfigNameValue,TConfigNameLength);
        offset +=TConfigNameLength;

 	memcpy( TContent+offset,&TGrammarNameLength,1 );
	offset += 1;
	
         memcpy( TContent+offset,&TGrammarNameValue,TGrammarNameLength);
         offset +=TGrammarNameLength;
 
         memcpy( TContent+offset,&TLanguage,15 );
	offset += 15;

	memcpy( TContent+offset,&TNetworkType,15 );
	offset += 15;

	memcpy( TContent+offset,&TBargeInFlag,1 );
	offset += 1;

	memcpy( TContent+offset,&TRelatingVoiceFileNameLength,1 );
	offset += 1;

          memcpy( TContent+offset,&TRelatingVoiceFileNameValue,TRelatingVoiceFileNameLength);
         offset +=TRelatingVoiceFileNameLength;

	tmp4=htonl(TExtendContentLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

        memcpy( TContent+offset,&TExtendContentValue,TExtendContentLength);
        offset +=TExtendContentLength;

	memcpy( TContent+offset,&TPlayWay,1 );
	offset += 1;
	
	memcpy( TContent+offset,&TContentFormat,1 );
	offset += 1;

	memcpy( TContent+offset,&TCodingType,1 );
	offset += 1;

	tmp4=htonl(TContentLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TContentValue,TContentLength );
	offset += TContentLength;

	tmp4=htonl(TPrefixLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TPrefixValue,TPrefixLength );
	offset += TPrefixLength;

	memcpy( TContent+offset,Reserve,strlen(Reserve) );
	offset += 8;

	return offset;
	
}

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
			char *Reserve)
{
	int i;
	int offset = 0;
	UINT_2 tmp2;
	UINT_4 tmp4;
	
	tmp4 = htonl(UMPP_PLAY_TTS);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

	memcpy( TContent+offset,TSessID,56 );
	offset += 56;

    memcpy( TContent+offset,&OperatorType,1);
	offset += 1;

	memcpy( TContent+offset,&ReceiveType,1);
	offset += 1;

	memcpy( TContent+offset,InterruptFlag,strlen(InterruptFlag) );
	offset += 12;
	
	memcpy( TContent+offset,&FixedFlag,1 );
	offset += 1;

	memcpy( TContent+offset,&FixedValue,1 );
	offset += 1;

	memcpy( TContent+offset,&TEndFlag,1 );
	offset += 1;

	memcpy( TContent+offset,&TEndValue,1 );
	offset += 1;

	memcpy( TContent+offset,&TimeOut,1 );
	offset += 1;

	memcpy( TContent+offset,&TConfigNameLength,1 );
	offset += 1;
	
	memcpy( TContent+offset,TConfigNameValue,TConfigNameLength);
    offset +=TConfigNameLength;

 	memcpy( TContent+offset,&TGrammarNameLength,1 );
	offset += 1;
	
    memcpy( TContent+offset,TGrammarNameValue,TGrammarNameLength);
    offset +=TGrammarNameLength;  
 
    memcpy( TContent+offset,TLanguage,15 );
	offset += 15;

	memcpy( TContent+offset,TNetworkType,15 );
	offset += 15;

	memcpy( TContent+offset,&TBargeInFlag,1 );
	offset += 1;

	memcpy( TContent+offset,&TRelatingVoiceFileNameLength,1 );
	offset += 1;

    memcpy( TContent+offset,TRelatingVoiceFileNameValue,TRelatingVoiceFileNameLength);
    offset +=TRelatingVoiceFileNameLength;  

	tmp4=htonl(TExtendContentLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

    memcpy( TContent+offset,TExtendContentValue,TExtendContentLength);
    offset +=TExtendContentLength;

	memcpy( TContent+offset,&TPlayWay,1 );
	offset += 1;
	
	memcpy( TContent+offset,&TContentFormat,1 );
	offset += 1;

	memcpy( TContent+offset,&TCodingType,1 );
	offset += 1;

	tmp4=htonl(TContentLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TContentValue,TContentLength );
	offset += TContentLength;

	tmp4=htonl(TPrefixLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TPrefixValue,TPrefixLength );
	offset += TPrefixLength;

	memcpy( TContent+offset,Reserve,strlen(Reserve) );
	offset += 8;

	return offset;	
}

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
			char *Reserve)
{
	int i;
	int offset = 0;
	UINT_2 tmp2;
	UINT_4 tmp4;
	
	tmp4 = htonl(9);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

	memcpy( TContent+offset,TSessID,56 );
	offset += 56;

	tmp4=htonl(TFixedTimeEnd);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

        tmp4=htonl(TMUTETime);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

       	memcpy( TContent+offset,&TRecordEndFlag,1 );
	offset += 1;
                
       	memcpy( TContent+offset,&TContentFormat,1 );
	offset += 1;

	memcpy( TContent+offset,&TCodingType,1 );
	offset += 1;

	tmp4=htonl(TContentLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TContentValue,TContentLength );
	offset += TContentLength;

	tmp4=htonl(TPrefixLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TPrefixValue,TPrefixLength );
	offset += TPrefixLength;

	memcpy( TContent+offset,Reserve,strlen(Reserve) );
	offset += 8;

	return offset;	
}

//UMPP_FAX_SEND 发送传真		
int CFaxSend(char *TContent,
			char *        TSessID,
            UINT_1        TContentFormat,
            UINT_1        TCodingType,
            UINT_4        TContentLength,
            char *        TContentValue,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve)
{
	int i;
	int offset = 0;
	UINT_2 tmp2;
	UINT_4 tmp4;
	
	tmp4 = htonl(10);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

	memcpy( TContent+offset,TSessID,56 );
	offset += 56;

	memcpy( TContent+offset,&TContentFormat,1 );
	offset += 1;

	memcpy( TContent+offset,&TCodingType,1 );
	offset += 1;

	tmp4=htonl(TContentLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TContentValue,TContentLength );
	offset += TContentLength;

	tmp4=htonl(TPrefixLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TPrefixValue,TPrefixLength );
	offset += TPrefixLength;

	memcpy( TContent+offset,Reserve,strlen(Reserve) );
	offset += 8;

	return offset;	
}	

//UMPP_HANG_UP：强制对指定通道用户挂机
int CHangUp(char *TContent,
			char *        TSessID,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve)
{
	int i;
	int offset = 0;
	UINT_2 tmp2;
	UINT_4 tmp4;
	
	tmp4 = htonl(11);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

	memcpy( TContent+offset,TSessID,56 );
	offset += 56;

	tmp4=htonl(TPrefixLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TPrefixValue,TPrefixLength );
	offset += TPrefixLength;

	memcpy( TContent+offset,Reserve,strlen(Reserve) );
	offset += 8;

	return offset;	
}	

//UMPP_FAX_START：起动传真接收
int CFaxStart(char *TContent,
			char *        TSessID,
            UINT_1        TContentFormat,
            UINT_4        TContentLength,
            char *        TContentValue,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve)
{
	int i;
	int offset = 0;
	UINT_2 tmp2;
	UINT_4 tmp4;
	
	tmp4 = htonl(12);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

	memcpy( TContent+offset,TSessID,56 );
	offset += 56;

	memcpy( TContent+offset,&TContentFormat,1 );
	offset += 1;

	tmp4=htonl(TContentLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TContentValue,TContentLength );
	offset += TContentLength;

	tmp4=htonl(TPrefixLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TPrefixValue,TPrefixLength );
	offset += TPrefixLength;

	memcpy( TContent+offset,Reserve,strlen(Reserve) );
	offset += 8;

	return offset;	
}	

//UMPP_SP_VOICE_DIAL_UP：IAP传给语音系统的用户拔号请求
int CSpDialUp(char *TContent,
			char *        TSessID,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve)
{
	int i;
	int offset = 0;
	UINT_2 tmp2;
	UINT_4 tmp4;
	
	tmp4 = htonl(13);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

	memcpy( TContent+offset,TSessID,56 );
	offset += 56;

	tmp4=htonl(TPrefixLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TPrefixValue,TPrefixLength );
	offset += TPrefixLength;

	memcpy( TContent+offset,Reserve,strlen(Reserve) );
	offset += 8;

	return offset;	
}	

//UMPP_COUPLE :对指定的两个用户进行连接
int CCouple(char *TContent,
			char *        TSessID,
            UINT_2   ChannelIDSource,
            UINT_2   ChannelIDCouple,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve)
{
	int i;
	int offset = 0;
	UINT_2 tmp2;
	UINT_4 tmp4;
	
	tmp4 = htonl(14);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

	memcpy( TContent+offset,TSessID,56 );
	offset += 56;

	tmp2=htons(ChannelIDSource);
	memcpy( TContent+offset,&tmp2,sizeof(UINT_2) );
	offset += sizeof(UINT_2);

	tmp2=htons(ChannelIDCouple);
	memcpy( TContent+offset,&tmp2,sizeof(UINT_2) );
	offset += sizeof(UINT_2);

	tmp4=htonl(TPrefixLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TPrefixValue,TPrefixLength );
	offset += TPrefixLength;

	memcpy( TContent+offset,Reserve,strlen(Reserve) );
	offset += 8;

	return offset;	
}

//UMPP_SP_COUPLE :对指定的两个用户进行连接
int CSpCouple(char *TContent,
			char *        TSessID,
            UINT_2   ChannelIDSource,
            char*   UserPhoneCouple,
            UINT_4        TPrefixLength,
            char *        TPrefixValue,
			char *Reserve)
{
	int i;
	int offset = 0;
	UINT_2 tmp2;
	UINT_4 tmp4;
	
	tmp4 = htonl(15);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

	memcpy( TContent+offset,TSessID,56 );
	offset += 56;

	tmp2=htons(ChannelIDSource);
	memcpy( TContent+offset,&tmp2,sizeof(UINT_2) );
	offset += sizeof(UINT_2);

	memcpy( TContent+offset,&UserPhoneCouple,strlen(UserPhoneCouple) );
	offset += 21;

	tmp4=htonl(TPrefixLength);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);
	
	memcpy( TContent+offset,TPrefixValue,TPrefixLength );
	offset += TPrefixLength;

	memcpy( TContent+offset,Reserve,strlen(Reserve) );
	offset += 8;

	return offset;	
}

//UMPP_PUSH_PLAY：语音通知
int CPushPlay(char *TContent,
			char *        TSessID,
				UINT_1 TContentNumber,
				VOICE_CONTENT TVoiceContent[5],
				char *Reserve)
{
	int i;
	int offset = 0;
	UINT_2 tmp2;
	UINT_4 tmp4;
	
	tmp4 = htonl(16);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

	memcpy( TContent+offset,TSessID,56 );
	offset += 56;

    memcpy( TContent+offset,&TContentNumber,1 );
    offset += 1;


	for( i=0;i<TContentNumber;i++ ){

		memcpy( TContent+offset,&(TVoiceContent[i].ContentType),1 );
		offset += 1;
	
		memcpy( TContent+offset,&(TVoiceContent[i].ContentFormat),1 );
		offset += 1;

		memcpy( TContent+offset,&(TVoiceContent[i].CodingType),1 );
		offset += 1;
		
		tmp4 = htonl(TVoiceContent[i].ContentLength);
		memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
		offset += sizeof(UINT_4);
		
		memcpy( TContent+offset,TVoiceContent[i].ContentValue,TVoiceContent[i].ContentLength );
		offset += TVoiceContent[i].ContentLength;		
	}

	memcpy( TContent+offset,Reserve,strlen(Reserve) );
	offset += 8;

	return offset;
}

//MPP_PUSH_FAX_SEND：发送传真通知
int CPushFaxSend(char *TContent,
			    char *        TSessID,
				UINT_1 TContentNumber,
				VOICE_CONTENT TVoiceContent[5],
				char *Reserve)
{
	int i;
	int offset = 0;
	UINT_2 tmp2;
	UINT_4 tmp4;
	
	tmp4 = htonl(17);
	memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
	offset += sizeof(UINT_4);

	memcpy( TContent+offset,TSessID,56 );
	offset += 56;

	for( i=0;i<TContentNumber;i++ ){

		memcpy( TContent+offset,&(TVoiceContent[i].ContentType),1 );
		offset += 1;
	
		memcpy( TContent+offset,&(TVoiceContent[i].ContentFormat),1 );
		offset += 1;

		memcpy( TContent+offset,&(TVoiceContent[i].CodingType),1 );
		offset += 1;
		
		tmp4 = htonl(TVoiceContent[i].ContentLength);
		memcpy( TContent+offset,&tmp4,sizeof(UINT_4) );
		offset += sizeof(UINT_4);
		
		memcpy( TContent+offset,TVoiceContent[i].ContentValue,TVoiceContent[i].ContentLength );
		offset += TVoiceContent[i].ContentLength;		
	}

	memcpy( TContent+offset,Reserve,strlen(Reserve) );
	offset += 8;

	return offset;
}
