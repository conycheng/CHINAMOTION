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
#define NASIP	"192.168.100.244"	
#define NASPORT	8888
#define RIP	"192.168.100.244"
#define RPORT	1812
#define OUTTIME	10
#define MAXPACKET 10240
#define MAX	  1024
#define TRYTIMES  1
pthread_mutex_t mutex=PTHREAD_MUTEX_INITIALIZER;
#define PCLOCK pthread_mutex_lock(&mutex)
#define PCUNLOCK pthread_mutex_unlock(&mutex)
char IP[25]={NASIP};
unsigned short PORT=NASPORT;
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
	int number;
	int total;
}PARA;

/*declare function prototype*/
//int SendToRadius(int fd,char *ip,unsigned short port);
void info(char *str,int len);
void * thread(void *para);
//int strNcpy(char *dest,char *src, int len);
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
	char str[200]={0,};
        PARA para={0,};
	if (argc!=7 && argc!=8){
		printf("Usage:%s nas_ip nas_port user password thread_count send_count [-auth|-test|-register|-modify|-query|-unregister]\n",argv[0]);
		exit (0);
	}
	signal(SIGCHLD,chldsig);
//	if (!DEBUG2){
//		go_daemon("Net Access Server",hupsig);
//	}
	strcpy(IP,argv[1]);
	PORT=atoi(argv[2]);
	thread_count=atoi(argv[5]);
	send_count=atoi(argv[6]);
	strcpy(para.username,argv[3]);
	strcpy(para.password,argv[4]);
	para.loop=send_count;
	if (argc==8)
		strcpy(para.key,argv[7]);
	else strcpy(para.key,"-auth");
	Logfile("BEGIN......",MSGLOG);
	para.number=getpid();
	para.total=thread_count*para.loop;
	sprintf(str,"PROCES %d begin ....\n",getpid());
	Logfile(str,"RESULT");
	for (i=0;i<thread_count;i++){
		pthread_create(&pthread[i],NULL,thread,(void *)&para);
	}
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
void * thread(void *para1)
{
	int type=0,i=0,tcpfd,udpfd,newtcpfd,port=0,rport=0,len=0,reuse=-1,sendtimes,s=0,f=0,n=0;
	unsigned short length=0;
	time_t b=0,e=0;
	char ip[25]={0,},rip[25]={0,},*p=NULL,msg[255]={0,};
        USER user={0,};
	PARA para;
	char recvbuff[MAX]={' ',},sendbuf[MAX]={0,},result[200]={0,};
	strNcpy((char *)&para,(char *)para1,sizeof(PARA));
	memset(&user,0,sizeof(USER));
	sendtimes=((PARA )para).loop;
	if (sendtimes<=0)
		sendtimes=1;
	b=time(NULL);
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
	strcpy(user.username,para.username);
	strcpy(user.password,para.password);
	for (i=0,p=(char *)&user;i<sizeof(USER);i++){
		if (*(p+i)==' ' || *(p+i)=='\n'|| *(p+i)=='\r')
		    *(p+i)=0;
	}
	length=10+4+strlen(user.username)+strlen(user.password);
	if (strcmp(para.key,"-auth")==0){
		length=14+strlen(user.username)+strlen(user.password);	
		sprintf(sendbuf,"%c%c%c%c%c%c%c%c%c%c%s%c%c%s%c%c",BEGIN_FLAG1,BEGIN_FLAG2,0,length,0,length,3,1,1,2+strlen(user.username),user.username,2,2+strlen(user.password),user.password,END_FLAG1,END_FLAG2);
	}
	else if  (strcmp(para.key,"-test")==0){
		length=10;	
		sprintf(sendbuf,"%c%c%c%c%c%c%c%c%c%c",BEGIN_FLAG1,BEGIN_FLAG2,0,length,0,length,10,1,END_FLAG1,END_FLAG2);
	}
	else {
		if (strcmp(para.key,"-register")==0)
			type=REGISTER;
		else if (strcmp(para.key,"-unregister")==0)
			type=UNREGISTER;
		else if (strcmp(para.key,"-query")==0)
			type=QUERY;
		length=14+strlen(user.username)+strlen(user.password);	
		sprintf(sendbuf,"%c%c%c%c%c%c%c%c%c%c%s%c%c%s%c%c",BEGIN_FLAG1,BEGIN_FLAG2,0,length,0,length,type,1,1,2+strlen(user.username),user.username,2,2+strlen(user.password),user.password,END_FLAG1,END_FLAG2);

		if (strcmp(para.key,"-modify")==0){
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
	if (len==0){
		printf("Deny\n");
		return NULL;
	}
	if (len>1)
	{
		memset(msg,0,sizeof(msg));
		strNcpy(msg,recvbuff+sizeof(NAS_HEAD_T)+3,(int)(unsigned char)recvbuff[sizeof(NAS_HEAD_T)+2]-2);
		printf("\n");
		printf(msg);
		printf("\n");
		if (*(recvbuff+sizeof(NAS_HEAD_T))==0)
			s++;
		else f++;
	}
	else n++;
	Close(tcpfd);
	//return NULL;
	}
	e=time(NULL);
	sprintf(result,"PROCESS %d thread%d deal with %d auth:Accept=%d,Reject=%d,NoResponse=%d,thread_total_time=%d(s),thread_average_time=%d.%d(ms),total_average_time=%d.%d(ms)\n",para.number,getpid(),para.loop,s,f,n,e-b,(e-b)*100/para.loop,(e-b)*100%para.loop,(e-b)*100/(para.total),(e-b)*100%para.total);
	Logfile(result,"RESULT");
	return NULL;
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
/*
 * int strNcpy(char *dest,char *src, int len)
{
	int i=0;
	while(len>0){
		*(dest +i)=*(src +i);
		i++;
		len--;
	}
	return i;

}
*/
