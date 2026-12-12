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
#define IP	"192.168.100.244"	
#define PORT	8888
#define RIP	"192.168.100.244"
#define RPORT	1812
#define OUTTIME	10
#define MAXPACKET 10240
#define MAX	  1024
#define TRYTIMES  1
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
int SendToRadius(int fd,char *ip,unsigned short port);
void info(char *str,int len);
char auth[17]={0,};
static unsigned char counter;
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

/*main function*/
int main()
{
	int tcpfd,udpfd,newtcpfd,port=0,rport=0,len=0,reuse=-1,counts=0,ret;
	char ip[25]={0,},rip[25]={0,};
/*
	char buff[1024]={1,0,0,0x38,0x0f,0x40,0x3f,0x94,
			0x73,0x97,0x80,0x57,0x0bd,0x83,0x0d5,0x0cb,
			0x98,0x0f4,0x22,0x7a,0x01,0x06,0x6e,0x65,
			0x6d,0x6f,0x02,0x12,0x0d,0x0be,0x70,0x8d,
			0x93,0x0d4,0x13,0x0ce,0x31,0x96,0x0e4,0x3f,
			0x78,0x2a,0x0a,0x0ee,0x04,0x06,0x0c0,0x0a8,
			1,0x10,5,6,0,0,0,3};
	len=56;
*/
	signal(SIGCHLD,chldsig);
	if (!DEBUG2){
		go_daemon("Net Access Server",hupsig);
	}

	if ((tcpfd=Create(AF_INET,SOCK_STREAM,0))<0){
		if (DEBUG2){
			printf("Create tcp socket failed\n");
		}
		return -1;
	}
        reuse=1;
        SetSocketOpt(tcpfd,SOL_SOCKET,SO_REUSEADDR,(void *)&reuse,sizeof(reuse));
	if (Bind(tcpfd,IP,PORT,AF_INET)<0){
		Close(tcpfd);
		tcpfd=-1;
		if (DEBUG2){
			printf("Bind tcp ip & port failed\n");
		}
		return -2;
	}
	Listen(tcpfd,10);
	SetOutTime(tcpfd,OUTTIME,0,0);
	SetOutTime(tcpfd,OUTTIME,0,1);

	while(1){/*Forks a process when a new tcp connects*/
		memset(rip,0,sizeof(rip));
		rport=newtcpfd=-1;
		if ((newtcpfd=Accept(tcpfd,rip,(unsigned short *)&rport))<=0)
			continue;
		if (fork()>0)
			Close(newtcpfd);
		else{
			Close(tcpfd);
			counts++;
			//Logfile("Begin...",MSGLOG);
			ret=SendToRadius(newtcpfd,rip,rport);
			//if (ret>=0)
			//	Logfile("SUCCESS...",MSGLOG);
			//else Logfile("FAILURE...",MSGLOG);
			exit(0);
		}
	}
}

/*
send  to RADIUS
*/
int SendToRadius(int fd,char *ip,unsigned short port)
{
	int udpfd=-1,length=-1,len=0,ret=-1,minport=4000,maxport=9999,i=0;
//	static unsigned char count=0;
	long rand1,rand2,rand3,rand4;
	char *p=NULL,recvbuff[MAX]={0,},sendbuff[MAX]={0,},tmpauth[17]={0,},tmppasswd[255]={0,},*width=NULL,password[129]={0,};
	fd_set rset;
	struct timeval tv;
	time_t times;
	PACKET_T packet={0,};
	USER	user={0,};
	memset((char *)&user,0,sizeof(USER));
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

	rand1=random();
	rand2=random();
	rand3=random();
	rand4=random();
	time(&times);
	rand1+=times;
	rand2+=times;
	rand3+=times;
	rand4+=times;
	rand4+=getpid();
	i=TRYTIMES+2;
	while(1){
loop:
		rand1+=getpid();
		rand2+=getpid();
		rand3+=getpid();
		rand4+=getpid();
		strncpy(auth,(char *)&rand1,4);
		strncpy(auth+4,(char *)&rand2,4);
		strncpy(auth+8,(char *)&rand3,4);
		strncpy(auth+12,(char *)&rand4,4);
		
	//	memset(auth,0,sizeof(auth));
		librad_md5_calc(auth,auth,16);
		if (auth[15]!=0)
//			strncpy(auth,"2143658709123456",16);
		break;
	}
	strncpy(tmpauth,auth,16);
	strncpy(password,user.password,sizeof(user.password));
	Logfile(password,MSGLOG);
	for (i=1;i<10;i++){	
		rad_pwencode(user.password,&len,"test",tmpauth);
		if (user.password[9]==0 && user.password[10]==0){
			strncpy(user.password,password,sizeof(user.password));
			goto loop;
			strncpy(tmpauth,"2134567809865432",16);
			continue;
		}
		break;
	}
	length=20+strlen(user.username)+len+4;
	i=htons(length);
	width=(char *)&i;	
	packet.code=1;
/*	packet.id=(unsigned char)((rand1+rand2+rand3+rand4)%(255));
	if (packet.id==counter)
		packet.id=(packet.id+)%255;
	counter=packet.id;
*/
	packet.id=getpid()%255;
	packet.length=i;
	strncpy(packet.auth,auth,16);
	packet.data[0]=1;
	packet.data[1]=2+strlen(user.username);
	strncpy(&packet.data[2],user.username,strlen(user.username));
	packet.data[strlen(user.username)+2]=2;
	packet.data[strlen(user.username)+3]=2+len;
	strncpy(&packet.data[strlen(user.username)+4],user.password,len);
	if (DEBUG2){
		printf("Recv packet ..............\n");
		info((char *)&packet,length);
		printf("\n\n");
	}
	/*
	sprintf(sendbuff,"%c%c%c%c%s%c%c%s%c%c",1,(unsigned char)(time(NULL)%(255)),*width,*(width+1),auth,1,2+strlen(user.username),user.username,2,2+len);
	strncpy(sendbuff+length-len+1,user.password,len);
	*/
//	strncpy(sendbuff,(char *)&packet,length);
/*	if (DEBUG2)
		printf("code=1\nid=%d\nlength=%d\nauth=%s\nuser=%s\npassword=%s\n",(unsigned char)(*(sendbuff+1)),length,auth,user.username,user.password);
	if (DEBUG2)
		info(sendbuff,length);
*/
	for (i=0;i<TRYTIMES;i++){
		ret=Sendto(udpfd,(char *)&packet,length,0,RIP,RPORT,AF_INET);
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
