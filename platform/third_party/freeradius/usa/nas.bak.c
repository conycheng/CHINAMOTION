#include "msocket.h"
#include "tty.h"
#include "md5.c"
#define _LIBRADIUS 1
#include "radius.c"
#define MAXLENGTH 1024
#define STARTLOG "nas_start"
#define MSGLOG   "nas_msg"
#define ININAME "nas.ini"
#define DEBUG2	1
#define IP	NULL//"192.168.100.244"	
#define PORT	8888
#define RIP	"192.168.100.244"
#define RPORT	1812
#define OUTTIME	10
#define MAXPACKET 10240
#define MAX	  1024
#define TRYTIMES 2 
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
/*declare function prototype*/
inline int SendToRadius(int fd,char *ip,unsigned short port);
void info(char *str,int len);
inline void strNcpy(char *dest,char *src,int len);

char auth[17]={0,};
static unsigned char counter;
char strRIP[25]={0,};
unsigned short intRPORT=0;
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

/*SIGPIPE signal function*/
void pipesig(int sig)
{
	Logfile("Recv SIGPIPE signature!!",MSGLOG);
	if (DEBUG2)
		printf("Recv SIGPIPE signature!!\n");
	return ;
}

/*main function*/
int main(int argc,char **argv)
{
	int tcpfd,udpfd,newtcpfd,port=0,rport=0,len=0,reuse=-1,counts=0,ret,intPORT;
	char ip[25]={0,},rip[25]={0,};
/*	
	signal(SIGCHLD,chldsig);
*/
	signal(SIGCHLD,SIG_IGN);
	signal(SIGPIPE,pipesig);
	if (argc>4){
		printf("Usage:%s [radius_ip [radius_port [daemo]]]\n",argv[0]);
		exit(0);
	}
	if (argc==2 && (strcmp(argv[1],"?")==0||strcmp(argv[1],"help")==0)){
		printf("Usage:%s [radius_ip [radius_port [tcp_port [daemo]]]]\n",argv[0]);
		exit(0);
	}
	if (argc>3)	
	if (strcmp(argv[3],"bg")==0){
		go_daemon("Net Access Server",hupsig);
	}
	if (argc==2){
		strcpy(strRIP,argv[1]);
		intRPORT=RPORT;
	}
	else if (argc>=3){
		strcpy(strRIP,argv[1]);
		intRPORT=atoi(argv[2]);
	}
	else if (argc==1){
		strcpy(strRIP,RIP);
		intRPORT=RPORT;
	}
	if (argc>=4){
		intPORT=atoi(argv[3]);
	}
	else    intPORT=PORT;	
	if ((tcpfd=Create(AF_INET,SOCK_STREAM,0))<0){
		if (DEBUG2){
			printf("Create tcp socket failed\n");
		}
		return -1;
	}
        reuse=1;
        SetSocketOpt(tcpfd,SOL_SOCKET,SO_REUSEADDR,(void *)&reuse,sizeof(reuse));
	if (Bind(tcpfd,IP,intPORT,AF_INET)<0){
		Close(tcpfd);
		tcpfd=-1;
		if (DEBUG2){
			printf("Bind tcp ip & port failed\n");
		}
		return -2;
	}
	if (DEBUG2){
		printf("/*\n-----------------------------------------------\n");
		printf("Listen ip=INADDR_ANY,port=%d........\n",intPORT);
		printf("Radius ip=%s,port=%d........\n",strRIP,intRPORT);
		printf("-----------------------------------------------\n*/\n");
	}
	Listen(tcpfd,10);
	SetOutTime(tcpfd,OUTTIME,0,0);
	SetOutTime(tcpfd,OUTTIME,0,1);
	while(1){/*Forks a process when a new tcp connects*/
		memset(rip,0,sizeof(rip));
		rport=newtcpfd=-1;
		if (DEBUG2)
			printf("Begin listen ......\n");
		if ((newtcpfd=Accept(tcpfd,rip,(unsigned short *)&rport))<=0)
			continue;
		if (fork()>0)
			Close(newtcpfd);
		else{
			Close(tcpfd);
			counts++;
			ret=SendToRadius(newtcpfd,rip,rport);
			//kill(getpid(),9);
			exit(0);
		}
	}
}

/*
send  to RADIUS
*/
inline int  SendToRadius(int fd,char *ip,unsigned short port)
{
	int udpfd=-1,length=-1,len=0,ret=-1,minport=4000,maxport=9999,i=0,pid;
	long rand;
	char *p=NULL,recvbuff[MAX]={0,},sendbuff[MAX]={0,};
	fd_set rset;
	struct timeval tv;
	time_t times;
	PACKET_T packet={0,};
	USER	user={0,};
	pid=getpid();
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
		printf("Recv %d byte(s) data from %s[%d]:%s\n",ret,ip,port,recvbuff);
	}
	strNcpy((char *)&user,recvbuff,sizeof(USER));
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

	rand=random();
	time(&times);
	strNcpy(auth,(char *)&rand,4);
	rand+=times;
	strNcpy(auth+4,(char *)&rand,4);
	rand+=pid;
	strNcpy(auth+8,(char *)&rand,4);
	rand+=pid;
	strNcpy(auth+12,(char *)&rand,4);
	librad_md5_calc(auth,auth,16);
	len=strlen(user.password);
	rad_pwencode(user.password,&len,"test",auth);
	if (DEBUG2) printf("encode:%s\n",user.password);
	length=20+strlen(user.username)+len+4;
	packet.code=1;
	packet.id=pid%255;
	packet.length=htons(length);
	strNcpy(packet.auth,auth,16);
	packet.data[0]=1;
	packet.data[1]=2+strlen(user.username);
	strNcpy(&packet.data[2],user.username,strlen(user.username));
	packet.data[strlen(user.username)+2]=2;
	packet.data[strlen(user.username)+3]=2+len;
	strNcpy(&packet.data[strlen(user.username)+4],user.password,len);
	if (DEBUG2){
		printf("Recv packet ..............\n");
		info((char *)&packet,length);
		printf("\n\n");
	}
	for (i=0;i<TRYTIMES;i++){
		ret=Sendto(udpfd,(char *)&packet,length,0,strRIP,intRPORT,AF_INET);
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
inline void strNcpy(char *dest,char *src,int len)
{
	int i=0;
	for (;i<len;i++){
		*(dest+i)=*(src+i);
	}
}
