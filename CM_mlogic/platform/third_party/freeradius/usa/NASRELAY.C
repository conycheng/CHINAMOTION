#include "msocket.h"
#include "tty.h"
#include "md5.c"
#include "attribute.c"
#define _LIBRADIUS 1
#include "radius.c"
//#include "type.h"
#define MAXLENGTH 1024
#define STARTLOG "nastest_start"
#define MSGLOG   "nastest_msg"
#define ININAME "nastest.ini"
#define DEBUG2	1
#define IP	"192.168.100.244"	
#define PORT	8888
#define RIP	"192.168.100.244"
#define RPORT	1812
#define OUTTIME	10
#define MAXPACKET 10240
#define MAX	  1024
#define TRYTIMES  1
pthread_mutex_t mutex=PTHREAD_MUTEX_INITIALIZER;
#define PCLOCK pthread_mutex_lock(&mutex)
#define PCUNLOCK pthread_mutex_unlock(&mutex)
typedef struct packet_t{
	unsigned char code;
	unsigned char id;
	unsigned short int length;
	unsigned char auth[16];
	char	data[MAXPACKET/10];
}PACKET_T;

typedef struct USER{
	unsigned char type;
	char	username[33];
	char	password[129];
}USER;

typedef struct PARA{
	char username[33];
	char password[129];
	int  loop;
	char key[20];
}PARA;

/*declare function prototype*/
//int SendToRadius(int fd,char *ip,unsigned short port);
void info(char *str,int len);
void * thread(void *para);
/*SIGHUP signal function*/
void hupsig(int sig)
{
	return ;
}

/*SIGCHLD signal function*/
void chldsig(int sig)
{
	int status;
	pid_t pid;
	pid=waitpid(-1,&status,WNOHANG);
	if (DEBUG2)
		printf("Process ID %d exited\n",pid);
	return ;
}
int thread_count=0;
inline void strNcpy(char *dest,char *src,int len)
{
	int i=0;
	for (;i<len;i++){
		*(dest+i)=*(src+i);
	}
}
/*main function*/
int main(int argc,char **argv)
{
	int fd=0,newfd=0,i,reuse=0;
	char ip[25]={0,},buffer[MAX]={0,};
	unsigned short port=0,RELAY_PORT=8008,relay_port;
	signal(SIGCHLD,chldsig);
	printf("Usage: %s [relay_listen_port]\n",argv[0]);
	if (argc>=2){
		relay_port=atoi(argv[1]);
	}
	else
		relay_port=RELAY_PORT;
	fd=Create(AF_INET,SOCK_STREAM,0);
        reuse=1;
        SetSocketOpt(fd,SOL_SOCKET,SO_REUSEADDR,(void *)&reuse,sizeof(reuse));
	Bind(fd,NULL,relay_port,AF_INET);
	Listen(fd,2);
	SetOutTime(fd,OUTTIME,0,0);
	SetOutTime(fd,OUTTIME,0,1);
	printf("Begin listen port %d\n",relay_port);
	while(1){
		newfd=Accept(fd,ip,&port);
		if (newfd<=0)
			continue;
		if (fork()==0){
			Close(fd);
			printf("connect socket=%d,ip=%s,port=%d\n",newfd,ip,port);
			count=Recv(newfd,buffer,MAX-1,0);
			if (count>0){
				printf("Recv data packet:\n");
				info(buffer,count);
				count=sizeof(NAS_HEAD_T);
				((NAS_HEAD_T *)buffer)->length=htons(12+count);
				buffer[count]=0;
				(unsigned char )(buffer[count+1])=128;
				buffer[count+2]=9;
				strcpy(buffer+3+count,"SUCCESS");
				(unsigned char)(buffer[10+count])=0xFE;
				(unsigned char)(buffer[11+count])=0xFF;
				//sleep(20);
				count=Send(newfd,buffer,12+count,0);
				if (count>0){
					printf("Send data packt:\n");
					info(buffer,count);
				}
			}
			Close(newfd);
			exit(0);
		}
		else{
			Close(newfd);
		}
	}
	return 1;
}
/*void * thread(void *para)
{
	int type=0,i=0,tcpfd,udpfd,newtcpfd,port=0,rport=0,len=0,reuse=-1,sendtimes,s=0,f=0,n=0;
	unsigned short length=0;
	char ip[25]={0,},rip[25]={0,},*p=NULL,msg[255]={0,};
        USER user={0,};
	char recvbuff[MAX]={' ',},sendbuf[MAX]={0,};
	
	memset(&user,0,sizeof(USER));
	sendtimes=((PARA *)para)->loop;
	if (sendtimes<=0)
		sendtimes=1;
	while(sendtimes-->0){
	if ((tcpfd=Create(AF_INET,SOCK_STREAM,0))<0){
		if (DEBUG2){
			printf("Create tcp socket failed\n");
		}
		PCLOCK;
		thread_count--;
		PCUNLOCK;
		return NULL;
	}
        reuse=1;
        SetSocketOpt(tcpfd,SOL_SOCKET,SO_REUSEADDR,(void *)&reuse,sizeof(reuse));
	Connect(tcpfd,IP,PORT,AF_INET);
	SetOutTime(tcpfd,OUTTIME,0,0);
	SetOutTime(tcpfd,OUTTIME,0,1);
	memset(&user,' ',sizeof(USER));
	user.type='1';
	strcpy(user.username,((PARA *)para)->username);
	strcpy(user.password,((PARA *)para)->password);
	for (i=0,p=(char *)&user;i<sizeof(USER);i++){
		if (*(p+i)==' ' || *(p+i)=='\n'|| *(p+i)=='\r')
		    *(p+i)=0;
	}
	length=10+4+strlen(user.username)+strlen(user.password);
	if (strcmp(((PARA *)para)->key,"-auth")==0){
		length=14+strlen(user.username)+strlen(user.password);	
		sprintf(sendbuf,"%c%c%c%c%c%c%c%c%c%c%s%c%c%s%c%c",BEGIN_FLAG1,BEGIN_FLAG2,0,length,0,length,1,1,1,2+strlen(user.username),user.username,2,2+strlen(user.password),user.password,END_FLAG1,END_FLAG2);
	}
	else if  (strcmp(((PARA *)para)->key,"-test")==0){
		length=10;	
		sprintf(sendbuf,"%c%c%c%c%c%c%c%c%c%c",BEGIN_FLAG1,BEGIN_FLAG2,0,length,0,length,0,1,END_FLAG1,END_FLAG2);
	}
	else {
		if (strcmp(((PARA *)para)->key,"-register")==0)
			type=REGISTER;
		else if (strcmp(((PARA *)para)->key,"-unregister")==0)
			type=UNREGISTER;
		else if (strcmp(((PARA *)para)->key,"-query")==0)
			type=QUERY;
		length=14+strlen(user.username)+strlen(user.password);	
		sprintf(sendbuf,"%c%c%c%c%c%c%c%c%c%c%s%c%c%s%c%c",BEGIN_FLAG1,BEGIN_FLAG2,0,length,0,length,type,1,1,2+strlen(user.username),user.username,2,2+strlen(user.password),user.password,END_FLAG1,END_FLAG2);

		if (strcmp(((PARA *)para)->key,"-modify")==0){
			type=MODIFY;
			length=16+strlen(user.username)+2*strlen(user.password);	
			sprintf(sendbuf,"%c%c%c%c%c%c%c%c%c%c%s%c%c%s%c%c%s%c%c",BEGIN_FLAG1,BEGIN_FLAG2,0,length,0,length,type,1,1,2+strlen(user.username),user.username,2,2+strlen(user.password),user.password,2,2+strlen(user.password),user.password,END_FLAG1,END_FLAG2);
		}
	}
	printf("----------------------------------------\nBeign send packet:");
	len=Send(tcpfd,(char *)sendbuf,length,0);
	info(sendbuf,len);
	len=Recv(tcpfd,recvbuff,MAX-1,0);
	printf("\n\nBegin receive packet:");
	info(recvbuff,len);
	if (len>1)
	{
		memset(msg,0,sizeof(msg));
		strNcpy(msg,recvbuff+sizeof(NAS_HEAD_T)+3,(int)(unsigned char)recvbuff[sizeof(NAS_HEAD_T)+2]-2);
		printf("\n");
		printf(msg);
		printf("\n");
	}
	return NULL;
	}
}*/
void info(char *str,int len)
{
	int i=0,j=0;
	for (;i<len;i++){
		if (i%16==0)
			printf("\n");
		printf("%u ",*((unsigned char *)(str+i)));
	}
	if (i%16==0)
		printf("\n");
}
