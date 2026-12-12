/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件外部扩充动态库
 *     Code: curber.     Date: 2003-01-17.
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

#define onOK      1
#define onERROR   0


/*********************************************
 *             发送信息到桌面函数
 *
 *********************************************/
int search_ip(char *surname, char *ipaddr);
int my_connect(char *ip, int port);
int smsqq_send(char *surname, char *msg)
{ 
	int  sockfd = 0; 
	char dest_ip[256] = { 0 };
	int  dest_port = 8899;
	
	if(strlen(surname) == 0 || strlen(msg) == 0)
		return onERROR;
		
	//读配置文件，找到surname对应的IP
	if(search_ip(surname, dest_ip) == 0)
		return onERROR;
	
	//连接
	sockfd = my_connect(dest_ip, dest_port);
	if(sockfd <= 0)
		return onERROR;
	//发送
	write(sockfd,msg,strlen(msg));	
	//Close
	close(sockfd);
	return onOK;
}

int search_ip(char *surname, char *ipaddr)
{
	char  line[256] = { 0 };
	char  name[128] = { 0 };
	char  ip[128] = { 0 };
	int   i=0;
	int   j=0;
	
	FILE *pf = 0;
	pf = fopen("/home/smrun/smmid/extmod/smsqq.conf","r");
	if(pf == NULL){
		return 0;
	}
	//boolean found = false;
	while(1){
		memset(line,0x00,sizeof(line));
		memset(name,0x00,sizeof(name));
		memset(ip,0x00,sizeof(ip));
		if(NULL == fgets(line,sizeof(line)-1,pf))
			return 0;
			
		for(i=0; i<120;i++){
			if(line[i] != ' ' && line[i] != '\0' && line[i] != 0x0d && line[i] != 0x0a)
			   name[i] = line[i];
			else
			   break;	
		}
		
		while(line[i] == ' ' && (line[i] != '\0' && line[i] != 0x0d && line[i] != 0x0a ))
		  i++;
		  
		for(j=i; j<120; j++){
			if(line[j] != '\0' && line[j] != 0x0d && line[j] != 0x0a)
			   ip[j-i] = line[j];
			else
			   break;				
		}  
		
		if(strlen(name) == 0 || strlen(ip) == 0)
			continue;
				
		if(strcmp(surname,name) == 0){ //found.
			strcpy(ipaddr,ip);
			return 1;
		}				
	}
	return 0;
}

int my_connect(char *ip, int port)
{
  struct sockaddr_in sockaddr;	
  int opt_val = 1;
  int rtn = 0;	
        	
  int sockfd = socket(AF_INET, SOCK_STREAM, 0);
  if(sockfd == -1) {      
      return 0;
  }
    
  bzero(&sockaddr, sizeof(sockaddr));
  sockaddr.sin_family=AF_INET;
  sockaddr.sin_port=htons(port);
  sockaddr.sin_addr.s_addr=inet_addr(ip);

  rtn= connect(sockfd, (struct sockaddr *)&sockaddr, sizeof(sockaddr));
  if(rtn == -1) {
  	close(sockfd);  	
	return 0;
  }
  
  ioctl(sockfd,FIONBIO,(void *)&opt_val);     /* non-block */
      
  return sockfd;	
} 	