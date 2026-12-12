#include "msocket.h"
#include "tty.h"
#include "md5.c"
#include "attribute.c"
#define _LIBRADIUS 1
#include "radius.c"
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
}PARA;

/*declare function prototype*/
int SendToRadius(int fd,char *ip,unsigned short port);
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
	int send_count=0,i;
	pthread_t pthread[20000];
        PARA para={0,};
	if (argc!=3 && argc!=4 && argc!=5){
		printf("Usage:%s user password [thread_count] [send_count]\n",argv[0]);
		exit (0);
	}
	signal(SIGCHLD,chldsig);
	if (!DEBUG2){
		go_daemon("Net Access Server",hupsig);
	}
	thread_count=atoi(argv[3]);
	send_count=atoi(argv[4]);
	strcpy(para.username,argv[1]);
	strcpy(para.password,argv[2]);
	para.loop=send_count;
	Logfile("BEGIN......",MSGLOG);
	for (i=0;i<thread_count;i++)
		pthread_create(&pthread[i],NULL,thread,(void *)&para);
	/*pthread_create(&pthread,NULL,thread,(void *)&para);
	pthread_create(&pthread,NULL,thread,(void *)&para);
	pthread_create(&pthread,NULL,thread,(void *)&para);
	for (;i<thread_count;i++){
		if (fork()==0)
			thread(&para);
		else
		exit (0);
	}
*/
	while(1)
	{
/*		PCLOCK;
		if (thread_count<=0){
			PCUNLOCK;
			break;
		}
		PCUNLOCK;
*/		usleep(3);
	}

	return 1;
}
void * thread(void *para)
{
	int i=0,tcpfd,udpfd,newtcpfd,port=0,rport=0,len=0,reuse=-1,sendtimes,s=0,f=0,n=0;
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
	//length=32;
	sprintf(sendbuf,"%c%c%c%c%c%c%c%c%c%c%s%c%c%s%c%c",BEGIN_FLAG1,BEGIN_FLAG2,0,length,0,length,1,1,1,2+strlen(user.username),user.username,2,2+strlen(user.password),user.password,END_FLAG1,END_FLAG2);
//	len=Send(tcpfd,(char *)&user,sizeof(USER),0);
//	printf("len=%d,user=%s,password=%s\n",len,user.username,user.password);
	printf("----------------------------------------\nBeign send packet:");
	len=Send(tcpfd,(char *)sendbuf,length,0);
	info(sendbuf,len);
	len=Recv(tcpfd,recvbuff,MAX-1,0);
	printf("\n\nBegin receive packet:");
	info(recvbuff,len);
	if (len>1)
	{
		if (recvbuff[sizeof(DATA_PACKET_T)]==AUTH_SUCCESS){
		//if (recvbuff[0]=='0' && recvbuff[1]=='0'){
			s++;
			memset(msg,0,sizeof(msg));
			strNcpy(msg,recvbuff+sizeof(DATA_PACKET_T)+3,(int)(unsigned char)recvbuff[sizeof(DATA_PACKET_T)+2]-2);
			printf("\n");
			printf(msg);
			printf("\n");
			//printf("Authenticate user success!\n");
		}
		else {
			f++;
			memset(msg,0,sizeof(msg));
			strNcpy(msg,recvbuff+sizeof(DATA_PACKET_T)+3,(int)(unsigned char)recvbuff[sizeof(DATA_PACKET_T)+2]-2);
			printf("\n");
			printf(msg);
			printf("\n");
			//printf("!!!Authenticate user failed!!!\n");
		}
	}
	else {
		n++;
		printf("!!!Authenticate user failed because of no data!!!\n");
	}
	Close(tcpfd);
	}
	printf("RESULT:ACCEPT count=%d,REJECT count=%d,NO RESPOND=%d\n",s,f,n);
	sprintf(recvbuff,"ACCEPT count=%d,REJECT count=%d,No RESPONDE=%d",s,f,n);
	printf("-------------------------------------------\n");
	Logfile(recvbuff,MSGLOG);
	PCLOCK;
	thread_count--;
	PCUNLOCK;
	return NULL;
	while(1){/*Forks a process when a new tcp connects*/
		memset(rip,0,sizeof(rip));
		rport=newtcpfd=-1;
		if ((newtcpfd=Accept(tcpfd,rip,(unsigned short *)&rport))<=0)
			continue;
		if (fork()>0)
			Close(newtcpfd);
		else{
			SendToRadius(newtcpfd,rip,rport);
			exit(0);
		}
	}
}

/*
send datas to RADIUS
*/
int SendToRadius(int fd,char *ip,unsigned short port)
{
	int udpfd=-1,length=-1,len=0,ret=-1,minport=4000,maxport=9999,i=0;
	static unsigned char count=0;
	char *p=NULL,recvbuff[MAX]={0,},sendbuff[MAX]={0,},auth[17]={0,},tmppasswd[255]={0,},*width=NULL;
	fd_set rset;
	struct timeval tv;
	PACKET_T packet={0,};
	USER	user={0,};
	ret=Recv(fd,recvbuff,MAX,0)	;
	if (ret<=0){
		if (DEBUG2){
			printf("Recv data failed from %s[%d]\n",ip,port);
		}
		Close(fd);
		fd=-1;
		return -1;
	}
	if (DEBUG2){
		printf("Recv data from %s[%d]:%s\n",ip,port,recvbuff);
	}
	strncpy((char *)&user,recvbuff,sizeof(USER));
	for (i=0,p=(char *)&user;i<sizeof(USER);i++){
		if (*(p+i)==' ' || *(p+i)=='\n'|| *(p+i)=='\r')
		    *(p+i)=0;
	}

	udpfd=Create(AF_INET,SOCK_DGRAM,0);
	for (i=minport;i<=maxport;i=i+1)
		if (Bind(udpfd,RIP,i,AF_INET)<0)
			continue;
		else break;
	if (i==maxport+1){
		if (DEBUG2)
			printf("Bind udp ip & port failed\n");
		Close(udpfd);
		udpfd=0;
		Send(fd,"10",2,0);
		Close(fd);
		return -4;
	}

	strcpy(auth,"1234567890123111");
	librad_md5_calc(auth,auth,16);
	rad_pwencode(user.password,&len,"test",auth);
	length=20+strlen(user.username)+len+4;
	i=htons(length);
	width=(char *)&i;	
	count++;
	sprintf(sendbuff,"%c%c%c%c%s%c%c%s%c%c%s",1,count,*width,*(width+1),auth,1,2+strlen(user.username),user.username,2,2+len,user.password);
	if (DEBUG2)
		printf("code=1\nid=0\nlength=%d\nauth=%s\nuser=%s\npassword=%s\n",length,auth,user.username,user.password);
	if (DEBUG2)
		info(sendbuff,length);
	for (i=0;i<TRYTIMES;i++){
		ret=Sendto(udpfd,sendbuff,length,0,RIP,RPORT,AF_INET);
		if (ret>0){
			memset(recvbuff,0,MAX);
			FD_ZERO(&rset);
			FD_SET(udpfd,&rset);
			ret=Select(udpfd+1,&rset,NULL,NULL,OUTTIME);
			if (ret<=0)
				continue;
			ret=Recvfrom(udpfd,recvbuff,MAX-1,0,ip,&port);
			if (ret>0){
				if (recvbuff[0]==2){
					if (DEBUG2)
						printf("ACCEPT!!\n");
					Send(fd,"00",2,0);
				}
				else if (recvbuff[0]==3){
					if (DEBUG2)
						printf("Reject\n");
					Send(fd,"01",2,0);
				}
				
			}
		}
		if (ret>=0)
			break;
	}
	Close(udpfd);
	udpfd=0;
	if (ret>=0)
		return 1;
	return -5;
}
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
