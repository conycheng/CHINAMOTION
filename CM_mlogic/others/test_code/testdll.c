/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>
extern "C" {
#include <dlfcn.h>
}
void main()
{    ///打开Dll
    void  *pLibHandle = 0;  //Handle to shared lib file
   // double  (*pfun)(double);     //指向要执行的函数
    int  (*pfun)();     //指向要执行的函数
    char* pr;
    
    pLibHandle = dlopen("/home/devp/smmid/test/libdllfunc.so", RTLD_LAZY);
    pr = dlerror();
    if(pLibHandle == 0) {
       printf("dlopen error");
       return;
    }
    pfun = dlsym(pLibHandle, "int2string");
    pr = dlerror();
    if(pfun == 0) {
       printf("dlsym error:%s\n",pr);
       dlclose(pLibHandle);	
    }
    return;
}
