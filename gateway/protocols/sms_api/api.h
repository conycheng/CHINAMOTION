/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _API_H
#define _API_H

int GBK_UNI(unsigned char *InBuf, int nLen);
int UNI_GBK(unsigned char *InBuf, int nLen);

int BIG5_UNI(unsigned char *InBuf, int nLen);
int UNI_BIG5(unsigned char *InBuf, int nLen);

int GetInt(char *AppName, char *KeyName, char *FileName);
int GetString(char *AppName, char *KeyName, char *ReturnString, char *FileName);

#endif
