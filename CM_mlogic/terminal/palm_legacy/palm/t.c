/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>
#include <stdlib.h>
#include <dlfcn.h>
int main(int argc,char **argv)
{
	printf("start \n");
	/*
	void *handle;
	int res = 0;
	char org[30] ={0,},msgone[200]={0,},msgtwo[200]={0,},result[3]={0,};
	int (*sendmsg)(char *ip,char *port,char *org,char *msgone,char *msgtwo,char *result);
	printf("start \n");
	if (argc != 5){
		printf("Usage:%s ip port cmd idcard\n",argv[0]);
		return -1;
	}
	handle = dlopen("libGetSbInfo.so",RTLD_NOW);
	if (handle == NULL){
		printf("Failed to load libGetSbInof.so:%s\n",dlerror());
		exit(EXIT_FAILURE);
	}
	dlerror();
	
	sendmsg = dlsym(handle,"SendMsg");
//	if (dlerror() ! = NULL){
//		printf("Didnt find SendMsg\n");
//		exit(EXIT_FAILURE);
//	}
	sprintf(org,"%s %s",argv[3],argv[4]);
	res = sendmsg (argv[1],argv[2],org,msgone,msgtwo,result);
	printf("res =%d\nmsgone=%s\nmsgtwo=%s\nresult=%s\n",res,msgone,msgtwo,result);
	*/
	return 0;
}
	
