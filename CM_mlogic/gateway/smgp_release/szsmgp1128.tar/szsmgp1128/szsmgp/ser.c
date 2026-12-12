/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>
#include <fcntl.h>
#include <sys/wait.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <string.h>
#include <signal.h>
#include <time.h>
#include <setjmp.h>

#define NULL_STR  "                                                                              "
#define	SERVER_PORT	1234
#define MAX_SIZE   1024
#define MaxUser	100

static  int sock_id,D_Log, en_no=0, in_port, curuser=0;
static  char tmp[80], msg[80], in_buf[MAX_SIZE];
static  char in_que[1024], out_msg[128];
static	char log_name[80];
static  in_file[1024];

char *strsub(char *dest, const char *src, size_t n, size_t m)
{
        char *tmp=dest;
        size_t len, i;

        if( (n<0)||(n>strlen(src)) ){
                *dest = '\0';
                return tmp;
        }

        while( n-- )
                src++;

        while(m-- && (*dest++ = *src++) != '\0')
        /* nothing */;
        *dest = '\0';

        return tmp;
}

void daemoninit()
{ 
	if (setsid() == -1)
   	{ 
		perror("set new group-id fail\n");
     	exit(1);
   	}
  	chdir("/");
  	umask(0);
  	return;
}

     
void alarm_handle() 
{ 
	alarm(0);
  	return;
}

void sig_child()
{ 
	int pid;
  	int status;
  	while((pid=wait3(&status, WNOHANG, (struct rusage *) 0))>0);
	;

}
        
int read_sock_pack(char *buf, int num, int timeout)
{  int i=0, j=0, k;
   long initial, current;
   j = 0;
   i = 0;
   initial = time(0);
   alarm(timeout);
   do { i = 0;
        if ((i = read(sock_id, buf+j,MAX_SIZE))<=0 )
         { if (i==0)
              j = -1;
           break;
         }
        current = time(0);
        j += i;
   } while (j < num && (current - initial) < timeout);
   alarm(0);
   return j;
}

int write_sock_time(char *buf, int num, int timeout)
{  int i=0, j=0, k;
   long initial, current;
   i=0;
   j=0;
   k = num;
   initial = time(0);
   do { alarm(timeout);
        if ((i = write(sock_id,buf+j,k))<0)
         { perror("Send Data Error\n");
           return -1;
         }
        current = time(0);
        if (i)
           initial = current;
        k -= i;
        j += i; 
      } while (j < num && (current - initial) < timeout);
   alarm(0);
   return j;
}
   
void process_rec()
{ 
	int  i, len;

  	while(1)
   	{  
      	memset(in_buf,'\0', sizeof(in_buf));

      	if ((len=read_sock_pack(in_buf, 5,99999))<5)
			return;
		printf("\n");

		for(i=0; i<len; i++)
			printf(" in_buf[%d] = 0x%02X\n", i, (unsigned char)in_buf[i]);
		
		in_buf[3] = 33;
		in_buf[4] = 0x80;
		in_buf[12] = 0;
		in_buf[13] = 0;
		in_buf[14] = 0;
		in_buf[15] = 0;
		if( in_buf[7]==0x01 )
			in_buf[32] = 0x01;

		if( in_buf[7]==0x06 )
			return;

		write_sock_time(in_buf, 33, 30);

		for(i=0; i<33; i++)
			printf(" .. in_buf[%d] = 0x%02X\n", i, (unsigned char)in_buf[i]);
   	}

	return;
}

int main(int argc, char **argu)
{ 
	struct sockaddr_in name, p_name;
  	int child, s, len, n, m, log_flag=0;
  	char *inp;
 
  	signal(SIGALRM, alarm_handle); 
  	signal(SIGINT,SIG_IGN);
  	signal(SIGHUP,SIG_IGN);
  	signal(SIGQUIT,SIG_IGN);
  	signal(SIGPIPE,SIG_IGN);
  	signal(SIGTTOU,SIG_IGN);
  	signal(SIGTTIN,SIG_IGN);
  	signal(SIGCHLD,sig_child); 
  	signal(SIGTERM,SIG_IGN); 

  	if (fork())
     	exit(0);

  	daemoninit(); 

  	if ((s=socket(AF_INET,SOCK_STREAM,0))<0)
    { 
		perror("socket error\n");
       	exit(1);
    }
	
  	memset(&name,0,sizeof(struct sockaddr_in));
  	name.sin_family = AF_INET;
  	name.sin_port = htons(SERVER_PORT);
  	len = sizeof(struct sockaddr_in);

  	n = INADDR_ANY;
  	memcpy(&name.sin_addr,&n, sizeof(long));

  	m=1;
  	setsockopt(s,SOL_SOCKET,SO_REUSEADDR,&m,sizeof(int));

  	if (bind(s, (struct sockaddr *) &name, len) <0) 
   	{ 
		perror("bind error\n");
     	exit(1);
   	}

	for (;;)
	{
		if (listen(s,1)<0) 
   		{ 
     		exit(1);
   		}

   		if ((sock_id = accept(s, (struct sockaddr *)&name,&len))<0)
     		continue;  

   		if ((child=fork())<0)
    	{ 
      		exit(1);
    	}

   		if (child==0)
    	{ 
			close(s);
      		process_rec();
      		close(sock_id);
      		exit(0);
    	} 
 	}

 	close(s);
}
	  	    	  
