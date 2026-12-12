/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件外部扩充动态库
 *     Code: curber.     Date: 2002-08-11.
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
#include <unistd.h>
#include <fcntl.h>

#include <pthread.h>

#define onRETRY   2
#define onOK      1
#define onERROR   0

#define MAX_CONN 10
/*********************************************
 *             TCP/IP Server函数
 *
 *********************************************/
 
int sm_substr(char *src, int *posi, int *len,char *dest)
{
    int begin = *posi;
    int length = *len;
    
    if(length > 1024)
       return onERROR;

    if(begin > strlen(src) || length > (strlen(src)- begin))
       return onERROR;
       
    if(length == 0)
       strcpy(dest,&src[begin]);
    else   
       strncpy(dest,&src[begin],length); 
       
    return onOK;
}
 
pthread_t thd = 0; 
int server_sockfd = 0; 
int client_sockfd[MAX_CONN] = { 0 };

int sm_close(int *index)
{
   if(client_sockfd[*index] <= 0)
      return onOK;
      	      
   close(client_sockfd[*index] );
   client_sockfd[*index]  = 0;
   
   return onOK;   	
}

void break_close()
{
    int i = 0;	
    
    if(server_sockfd > 0){
    	close(server_sockfd);    
    	server_sockfd = 0;
    }
    for(i=0;i<MAX_CONN;i++){
    	sm_close(&i);
    }
    return;
}

void func_break()
{
	if(thd > 0)
		pthread_cancel(thd);
		
	//printf("in func_break()\n");
    break_close();    
        
    return;
}


void setnonblocking(int sock)
{
        int opts;

        opts = fcntl(sock,F_GETFL);
        if (opts < 0) {
	    return;
        }
        opts = (opts | O_NONBLOCK);
        if (fcntl(sock,F_SETFL,opts) < 0) {
            return;
        }
        return;
}

void*  accept_func(void *p)
{
       int client;	
       int have = 0;
       int i = 0;
       int idle_index = 0;
       //收到cancel立即终止
       pthread_setcancelstate(PTHREAD_CANCEL_ENABLE,0);
       pthread_setcanceltype(PTHREAD_CANCEL_ASYNCHRONOUS,0);
       
	   for(i=0; i<100; i++)
	   		client_sockfd[i] = 0;
	   		
       while(server_sockfd > 0){

       	   for(i=0; i<MAX_CONN; i++){
       	        if(client_sockfd[i] == 0){
       	            idle_index = i;
       	            have = 1;
       	            break;
       	        }    
       	   }	
       	   
       	   if(have == 0){
       	   	  usleep(100000);
       	   	  continue;       	   	
       	   }	
       	   
       	   client = accept(server_sockfd, NULL, NULL);
       	   if(client <= 0)
       	       continue;

       	   setnonblocking(client);       	    
       	   client_sockfd[idle_index] = client;    

       	   usleep(100000);
       }
	
       pthread_exit(NULL);
       return 0;
}
	
int sm_listen(int *port)
{	
        struct sockaddr_in server_address;	
        int reuse_addr = 1;	        
        int sock = 0;	
        
        int listen_port = *port;
		if(server_sockfd > 0)
	    	return onOK;
	               
        sock = socket(AF_INET, SOCK_STREAM, 0);
        if (sock < 0) {
            perror("socket error:");
            return onERROR;
        }
        /* So that we can re-bind to it without TIME_WAIT problems */
        setsockopt(sock, SOL_SOCKET, SO_REUSEADDR, &reuse_addr, sizeof(reuse_addr));

        /* Get the address information, and bind it to the socket */
        memset((char *) &server_address, 0, sizeof(server_address));
        server_address.sin_family = AF_INET;
        server_address.sin_addr.s_addr = htonl(INADDR_ANY);
        server_address.sin_port = htons(listen_port);
        if (bind(sock, (struct sockaddr *) &server_address, sizeof(server_address)) < 0 ) {    
               perror("bind error:");           
               close(sock);
               return onERROR;
        }

        /* Set up queue for incoming connections. */
        if(-1 == listen(sock,MAX_CONN)){ // 最多MAX_CONN个连接
            perror("listen error:"); 
            close(sock);            
            return onERROR;
        }
        
        server_sockfd = sock;
        
        pthread_create(&thd,NULL,accept_func,NULL);
        sleep(1);
        
	return onOK;	            	
}
	 
int sm_send(int *index,char *src,int *len)
{
  int rtn = 0;	
  int length = *len;
  if(*index > MAX_CONN)
      return onERROR;
      
  if(server_sockfd <= 0 )
      return onERROR;
          
  if(client_sockfd[*index] <= 0)
      return onERROR;
          
  rtn = write(client_sockfd[*index],src,length);	
  //if(rtn != length){
  //     close(client_sockfd[*index]);
  //     client_sockfd[*index] = 0;
  //     return onERROR;	
  //}
  write(client_sockfd[*index],"\n",1);	
  
  close(client_sockfd[*index]);
  client_sockfd[*index] = 0;
  
  return onOK;
  
}

int sm_recv(char *buf,int *len,int *index)
{
  int i = -1;	
  int rtn = 0;	
  
  if(server_sockfd <= 0 )
      return onERROR;
  
  while(1)
  {
 
     if(server_sockfd <= 0)
         return onERROR;	
         
     i++; 
     if(i>=MAX_CONN){ return onRETRY; } /* 没有Client的连接 */
     	    
     if( client_sockfd[i] <= 0)
        continue;
        
     rtn = read(client_sockfd[i], buf, 152);	
     if(rtn == 0){ //Error: 有Client的连接，但是没有数据
       close(client_sockfd[i]);
       client_sockfd[i] = 0;
       return onERROR;
     }
     
     if(rtn > 0){
     	 if(buf[rtn-1]==0x0a || buf[rtn-1]==0x0d){
     	    buf[rtn-1]=0x00;
     	    rtn--;
     	 }   
     	 
     	 if(buf[rtn-1]==0x0a || buf[rtn-1]==0x0d){
     	    buf[rtn-1]=0x00;
     	    rtn--;
     	 } 
     	 
     	 memcpy(index, (void*)&i,sizeof(int));
     	 memcpy(len, (void*)&rtn, sizeof(int));
     	 //close(client_sockfd[i]);
         //client_sockfd[i] = 0;
         break; 
     }            
  }//while. 
    
  return onOK;
  
} 

 