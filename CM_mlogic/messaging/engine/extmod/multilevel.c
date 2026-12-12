/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件外部扩充动态库
 *     Code: curber.     Date: 2003-09-30.
 *     Note
 *
 *
 *****************************************************************/
#include <stdlib.h>
#include <stdio.h>
#include <string.h>
#include <sys/types.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <arpa/inet.h>
#include <sys/ioctl.h>
#include <unistd.h>
#include <time.h>

#define onOK      1
#define onERROR   0

typedef struct {
	char servicenum[21];
	char path[256];
	char node[32];
	char type; //'0':message =message,  '1': message = sp name
	char message[256];
}SYSDATA;


typedef struct {
	char flag; //'0': no-used, '1': reading, '2': used
	char servicenum[21];
	char time[15];
    char srcno[21];
    char destno[21];
    char curpath[256];
    char note[512-1-21-15-21-21-256];
}SESSIONDATA;

#define SESSION_SIZE 	  sizeof(SESSIONDATA)
#define TOPCHAR           "%"
#define SEPCHAR           "^"
#define ANYCHAR           "+"

#define RTNCHAR           "0"        //输入'0'返回上一级菜单
#define SESSION_MAX       2000 

/******************************
全局变量
*******************************/
FILE *g_sysfp = NULL;
FILE *g_datafp = NULL;
int   g_timeout = 5*60; //5分钟

//辅助函数
typedef int POSITION;

int      session_timeout(SESSIONDATA *sdata);
char *   get_current_time();                                           /* 取当前时间,返回时间串 */		
POSITION get_free_slot();                                              /* 返回free_slot的位置,没有空闲的就返回-1*/
int      get_top_node(char *destno, char *topcmd, char *servicenum);   /* 根据用户发往的目标号码查询该接入好的根命令字和接入号 */
int      get_parent_lists(char *destno, char *path, SYSDATA nodelist[]);/* 根据用户发往的目标号码和当前路径查询父亲接点 */
int      get_child_lists(char *destno, char *path, SYSDATA nodelist[]);/* 根据用户发往的目标号码和父接点路径查询所有子接点 */
int      get_sys_line(SYSDATA *sysdata);		                       /* 读sysdatafile一行数据 */
POSITION get_user_data(char *srcno, char *destno, SESSIONDATA *psdata);/*取用户数据,成功返回用户数据posi,失败返回-1 */

//DLL函数
int ml_init(char *sysdatafile, char *sessiondatafile, int *timeout)
{
	if(g_sysfp == NULL) 
		g_sysfp = fopen(sysdatafile,"r");
	if(g_sysfp == NULL)
		return onERROR;
			
	if(g_datafp == NULL) g_datafp = fopen(sessiondatafile, "r+");
	if(g_datafp == NULL){
		//把sessiondatafile全部置为空
		g_datafp = fopen(sessiondatafile, "w+"); //创立文件
    	rewind(g_datafp);
    	SESSIONDATA sdata;
    	memset(&sdata, 0x00, sizeof(SESSIONDATA));
    	sdata.flag = '0';
		for(int i=0; i<SESSION_MAX; i++){
    		fwrite(&sdata, 1, SESSION_SIZE, g_datafp);
			fflush(g_datafp);
		}
	}
    	
	g_timeout = *timeout;	
	return onOK;

}

//DLL函数
int ml_do(char *srcno, char *destno, char* msg, char *out, char *ind)
{
	POSITION posi = 0;	
	SESSIONDATA sdata;
	
	char buf[64];
	memset(buf,0x00,sizeof(buf));
	
	char topcmd[64];
	memset(topcmd,0x00,sizeof(topcmd));
	char servicenum[64];
	memset(servicenum,0x00,sizeof(servicenum));
	if(0!=get_top_node(destno, topcmd,servicenum)) //不可能没有root结点.
		return onERROR; 	
	
	if(strcmp(msg, topcmd) == 0){ //用户发送的是root结点指令
			//是"入口"命令. 
			//清除该用户的sessiondata.
			posi = 0;		
			memset(&sdata, 0x00,sizeof(SESSIONDATA));
			posi = get_user_data(srcno, destno, &sdata);
			if(posi == -1){
				posi = get_free_slot();
				if(posi == -1) return onERROR; 												
			}
			memset(&sdata, 0x00,sizeof(SESSIONDATA));
			sdata.flag = '2';
			strcpy(sdata.servicenum, servicenum);
			memcpy(sdata.time,get_current_time(),14);
			strcpy(sdata.srcno, srcno);
			strcpy(sdata.destno, destno);
			strcpy(sdata.curpath,TOPCHAR);			
			fseek(g_datafp, posi, SEEK_SET);
			//int lll = ftell(g_datafp);
			fwrite(&sdata, 1, SESSION_SIZE, g_datafp);	
			fflush(g_datafp);
			//fclose(g_datafp);
	}
	
	
	//重置用户的sessiondata.
	posi = 0;		
	memset(&sdata, 0x00,sizeof(SESSIONDATA));
	posi = get_user_data(srcno, destno, &sdata);
	if(posi == -1){
		sprintf(out,"不能识别你输入的指令,请发短信'%s'进入系统!",topcmd);
		memcpy(ind,"0", 1);
		//return onERROR;
		return onOK;
	}
	
	//找到用户数据,看看是否超时. 超时就返回
	if(session_timeout(&sdata)){
		    sprintf(out,"你输入的指令超时,请发短信'%s'重新进入系统!",topcmd);
			memcpy(ind,"0", 1);
			//清空该用户session数据
			memset(&sdata, 0x00,sizeof(SESSIONDATA));
			sdata.flag = '0';
			fseek(g_datafp,posi,SEEK_SET);
			fwrite(&sdata,1,sizeof(SESSIONDATA),g_datafp);
			fflush(g_datafp);
			return onOK;	
	}

	//没有超时, 

	/*	结构如下:
	char flag; //'0': no-used, '1': reading, '2': used
	char servicenum[21];
	char time[15];
    char srcno[21];
    char destno[21];
    char curpath[256];
    char note[512-1-21-15-21-21-256];
	*/ 
	SYSDATA nodelist[10]; //理论上父接点只有一个,子接点有多个
	int nodecounts = 0;
	memset(nodelist,0x00,sizeof(SYSDATA)*10);
	//用户输入的是否是RTNCHAR,如果是,就返回上一级菜单.
	if(strcmp(msg,RTNCHAR) == 0){		
		nodecounts = get_parent_lists(destno, sdata.curpath, nodelist);
		if(nodecounts < 1){
			sprintf(out,"不能回到上一级菜单,请发短信'%s'重新进入系统!",topcmd);
			memcpy(ind,"0", 1);
			//清空该用户session数据
			memset(&sdata, 0x00,sizeof(SESSIONDATA));
			sdata.flag = '0';
			fseek(g_datafp,posi,SEEK_SET);
			fwrite(&sdata,1,sizeof(SESSIONDATA),g_datafp);
			fflush(g_datafp);
			return onOK;	
		}
		strcpy(out, nodelist[0].message);
		memcpy(ind, &nodelist[0].type,1);	
		
		//修改sessiondata,并返回.
		memcpy(sdata.time,get_current_time(),14);

		memset(sdata.destno,0x00,sizeof(sdata.destno));
		memcpy(sdata.destno, destno, strlen(destno));

		char curpath[256];
		memset(curpath,0x00,sizeof(curpath));
		strcpy(curpath,nodelist[0].path);
		strcat(curpath,SEPCHAR);
		strcat(curpath,nodelist[0].node);
		memset(sdata.curpath, 0x00, sizeof(sdata.curpath));
		strcpy(sdata.curpath, curpath);
	}else{
		//不是RTNCHAR,那么从sysdata中找出session.path所有的子node.		
		nodecounts = get_child_lists(destno, sdata.curpath, nodelist);	
		//用msg匹配所有的node,是否匹配.
		int found = 0;
		if(nodecounts >= 1){
			for(int i=0; i<nodecounts; i++){
				if(strcmp(nodelist[i].node,msg) == 0){
					strcpy(out, nodelist[i].message);
					memcpy(ind, &nodelist[i].type,1);	
					found  = 1;						
				}
			}
		}
				
		if( nodecounts == 1 && strcmp(nodelist[0].node, ANYCHAR) == 0){ //注意,对于子结点是'&'的只可能有1个.
			strcpy(out, nodelist[0].message);
			memcpy(ind, &nodelist[0].type,1);	
			found = 1;		
		}
		
		//没有匹配的子node,提示用户输入错误
		if(found == 0 || nodecounts <= 0){
			strcpy(out,"你输入错误,请重新输入!");
			memcpy(ind,"0", 1);
			return onOK;		
		}
	
		//修改sessiondata,并返回.   
		memset(sdata.time,0x00,sizeof(sdata.time));
		memcpy(sdata.time,get_current_time(),14);

		memset(sdata.destno,0x00,sizeof(sdata.destno));
		memcpy(sdata.destno, destno, strlen(destno));

		char curpath[256];
		memset(curpath,0x00,sizeof(curpath));
		strcpy(curpath,sdata.curpath);
		if( nodecounts == 1 && strcmp(nodelist[0].node,ANYCHAR) == 0){
			strcat(curpath,SEPCHAR); //SEPCHAR+&
		    strcat(curpath,ANYCHAR);
		}else if(found == 1){
		    strcat(curpath,SEPCHAR);	//SEPCHAR
			strcat(curpath,msg);   
		}
		memcpy(sdata.curpath, curpath, sizeof(sdata.curpath));
	} //end if 

	fseek(g_datafp,posi,SEEK_SET); //文件头开始到posi位置.
	fwrite(&sdata, 1,SESSION_SIZE, g_datafp);
	fflush(g_datafp);
	return onOK;
		
}

int get_top_node(char *destno, char *topcmd, char *servicenum)
{
	//把文件指针复位到头.
	rewind(g_sysfp);
	
	SYSDATA data;
	while(!feof(g_sysfp)){
		memset(&data, 0x00,sizeof(SYSDATA));		
		if(0 == get_sys_line(&data)){
			if(strcmp(data.path,TOPCHAR) == 0){
				if(strncmp(data.servicenum,destno,strlen(data.servicenum)) == 0){
					strcpy(topcmd, data.node);
					strcpy(servicenum, data.servicenum);
					return 0;
				}
			}
		}
	}//while
	
	return -1;
}
int get_parent_lists(char *destno, char *path, SYSDATA nodelist[])
{
	int nodecounts = 0;

	//从path中分离出父接点路径. eg: path="%^CL^1"
	//从后往前找到第一个^符号
	char *epos = strrchr(path, '^');
	if(epos == 0) return 0;

	//found
	char parentpath[256];
	memset(parentpath,0x00,sizeof(parentpath));
	memcpy(parentpath, path, epos-path);

	epos = strrchr(parentpath,'^');
	if(epos == 0) return 0;

	char ppath[256];
	char pcmd[256];
	memset(ppath,0x00,sizeof(ppath));
	memset(pcmd,0x00,sizeof(pcmd));
	memcpy(ppath, path, epos-parentpath);
	strcpy(pcmd, epos+1);
    		
	//把文件指针复位到头.
	rewind(g_sysfp);
		
	SYSDATA data;
	while(!feof(g_sysfp)){
		memset(&data, 0x00,sizeof(SYSDATA));
		if(0 == get_sys_line(&data)){
			if(strncmp(data.servicenum, destno, strlen(data.servicenum)) ==0 ) 
			{ 
				if(strcmp(data.path, ppath) == 0 && strcmp(data.node, pcmd) == 0 ){			 	
			 		memcpy(&nodelist[nodecounts], &data,sizeof(SYSDATA));					
					nodecounts++;
					break; //只有一个parent接点
				}
			}
		}
	}//while
	
	return nodecounts;
}
int get_child_lists(char *destno, char *path, SYSDATA nodelist[])
{
	int nodecounts = 0;
	//把文件指针复位到头.
	rewind(g_sysfp);
		
	SYSDATA data;
	while(!feof(g_sysfp)){
		memset(&data, 0x00,sizeof(SYSDATA));		
		if(0 == get_sys_line(&data)){
			if(strncmp(data.servicenum, destno, strlen(data.servicenum)) == 0 &&
			   strcmp(data.path, path) == 0)
			{			 	
			 	memcpy(&nodelist[nodecounts], &data,sizeof(SYSDATA));					
				nodecounts++;								
			}
		}
	}//while
	
	return nodecounts;
}

POSITION get_user_data(char *srcno, char *destno, SESSIONDATA *psdata)
{
	rewind(g_datafp);
	
	SESSIONDATA data;
	while(1){
		memset(&data, 0x00,sizeof(SESSIONDATA));		
		if(fread(&data,1,sizeof(SESSIONDATA), g_datafp) != sizeof(SESSIONDATA))
			break;
		
		if(strncmp(data.servicenum, destno, strlen(data.servicenum)) == 0 &&
			   strcmp(data.srcno, srcno) == 0)
		{			 	
			 	memcpy(psdata, &data,sizeof(SESSIONDATA));					
				return ftell(g_datafp) - sizeof(SESSIONDATA);							
		}
		
	}//while		
	
	return -1;
}

POSITION get_free_slot()
{
	int size;
	SESSIONDATA sdata;
	rewind(g_datafp);
	for(int i=0; i<SESSION_MAX; i++){
		//if(feof(g_datafp))
		//	return -1;
		size = fread(&sdata,1, sizeof(SESSIONDATA), g_datafp);
		if(size < sizeof(SESSIONDATA))
			return -1;
		
		if(sdata.flag == '0'){
			return ftell(g_datafp) - sizeof(SESSIONDATA);			
		}						
		
		//不是空闲的,看看是否是超时的
		if(sdata.flag == '2'){ 
			if(session_timeout(&sdata)) 
				return ftell(g_datafp) - sizeof(SESSIONDATA);
			
		}
		
	}
	
	return -1;	

}

int get_sys_line(SYSDATA *sysdata)
{
	SYSDATA data;
	char buf[512];
	memset(buf,0x00,sizeof(buf));
	fgets(buf,sizeof(buf),g_sysfp);
	
	//[servicenum][path][node][type][message]\n	
	if(strlen(buf) < 5)
		return -1; 
	
	char *bpos = 0;
	char *epos = 0;
	memset(&data,0x00,sizeof(SYSDATA));	
	
	int lch = '[';
	int rch = ']';
	//取servicenum
	bpos = strchr(buf, lch); if(bpos == 0) return -1;
	epos = strchr(bpos,rch); if(epos == 0) return -1;	
	memcpy(data.servicenum, bpos+1, epos-bpos-1);
	
	//取path
	bpos = strchr(epos,lch); if(bpos == 0) return -1;
	epos = strchr(bpos,rch); if(epos == 0) return -1;	
	memcpy(data.path, bpos+1, epos-bpos-1);
	
	//node
	bpos = strchr(epos,lch); if(bpos == 0) return -1;
	epos = strchr(bpos,rch); if(epos == 0) return -1;	
	memcpy(data.node, bpos+1, epos-bpos-1);
	
	//type
	bpos = strchr(epos,lch); if(bpos == 0) return -1;
	epos = strchr(bpos,rch); if(epos == 0) return -1;	
	memcpy(&data.type, bpos+1, 1); //epos-bpos);
	
	//message
	bpos = strchr(epos,lch); if(bpos == 0) return -1;
	epos = strchr(bpos,rch); if(epos == 0) return -1;	
	memcpy(data.message, bpos+1, epos-bpos-1);	
	
	memcpy(sysdata, &data, sizeof(SYSDATA));
	return 0;
}

char *get_current_time()
{
	static char buf[32];
	memset(buf,0x00,sizeof(buf));
	
	//size_t strftime(char *str,size_t max,char *fmt,struct tm *tp);  
	
	time_t curtime;
	time(&curtime);	
	struct tm *loctime = localtime(&curtime);
	
	strftime(buf, sizeof(buf), "%Y%m%d%H%M%S", loctime);
	
	return buf;
}

int session_timeout(SESSIONDATA *sdata)
{
	
			char curtime[32];
			strcpy(curtime,get_current_time());
			char lasttime[32];
			strcpy(lasttime,sdata->time);
			
			struct tm curtm;
			strptime(curtime, "%Y%m%d%H%M%S", &curtm);

			struct tm lsttm;
			strptime(lasttime, "%Y%m%d%H%M%S", &lsttm);
			
			if(mktime(&curtm) - mktime(&lsttm) > g_timeout) 
				return 1;
	
			return 0;	
	
}
	
//#define _DEBUG_
#ifdef  _DEBUG_

int main(int argc, char* argv[])
{
	int rtncode = 0;
	char *sessionfile = "/home/devp/release2/extmod/session.dat";
	char *sysdatafile = "/home/devp/release2/extmod/mtree.dat";
	int  timeout = 60;
	rtncode = ml_init(sysdatafile,sessionfile, &timeout);
	printf("ml_init: %d\n", rtncode);
	
	
	char *srcno = "13809881100";
	char *destno= "9988";	
	
	char msg[1024] = { 0 };
	char out[1024] = { 0 };	
	char outind = 0;
	
	strcpy(msg,"0");
	rtncode = ml_do(srcno, destno, msg, out, &outind);
	
	printf("ml_do: %d\n", rtncode);
	printf("  -->: out:%s, outind:%c\n", out, outind);
	getchar();
	return 0;
}

#endif
