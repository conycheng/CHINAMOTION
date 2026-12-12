/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>
#include <string.h>

#define onOK    1
#define onERROR 0

int g_flag = 0;

int int2string(int* a, char* b)
{
    char tmp[32];
    memset(tmp,0x00,sizeof(tmp));
    sprintf(tmp,"%d", *a);
    strcpy(b,tmp);
    g_flag = 1;
    return onOK;
}

int getflag(int *a)
{
    memcpy(a,&g_flag,sizeof(int));
    return onOK;
}

