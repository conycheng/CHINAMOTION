#include "msocket.h"
#include "printinfo.h"
#include "tty.h"
#include "md5.c"
#define _LIBRADIUS 1
#include "radius.c"
#include "attribute.c"

#define LOG_FILE 	"ERROR"			// default log file
#define LISTEN_IP	NULL			// default listen all local ip	
#define LISTEN_PORT	8888			// local default listen port
#define RADIUS_IP	"192.168.100.244"	// radius' default ip
#define RADIUS_PORT	1812			// radius' default port
#define RELAY_IP	"192.168.100.244"	// relay's default ip
#define RELAY_PORT	9999			// relay's default port
#define SECRET_KEY	"test"			// default secret key
#define OUT_TIME	10
#define MAX		1024*8
#define ALLOW_FILE      "allow.conf"
#define DENY_FILE	"deny.conf"

#define RADIUS_RETRANSFER_TIMES		2 
/*radius' packet head*/
typedef struct radiusd_packet_t{
	unsigned char code;
	unsigned char id;
	unsigned short int length;
	unsigned char auth[16];
	char	data[MAX/2];
}RADIUS_PACKET_T;

typedef struct user_info{
	unsigned char type;
	char	username[33];
	char	password[129];
}USER;
/*declare function prototype*/
extern int print_msg(char *content,int debug_flag,char *log_filename);
void display(char *str,int len);

void usage(char *application_name);
int strip_blank(char *str);
int read_configuration_file(char *configuration_filename);
int memory_copy(char *dest,char *src,int len);
int password_decode(char *decode_password,char *encode_password,int length);

int verify_client(char *client_ip);

int accept_client_request(int new_tcp_fd);

int nas_head_verification(char *nas_reply_head,char *nas_request_head,int nas_head_length);
int encapsulation_nas_reply_packet(char *nas_packet_buffer,char *nas_head,unsigned char return_code,char *attribute,int attribute_len);
int nas_request_packet_reply(int fd,char *nas_packet_buffer);

int authentication_request(char *radius_ip,unsigned short radius_port,char *nas_packet_buffer);
int authentication_reply(int fd, char *nas_packet_buffer);

int relay_request(int fd,char *relay_ip,unsigned short relay_port,char *nas_packet_buffer);
int relay_reply(int relay_tcp_fd,char *nas_packet_buffer);

int nas_test_request(char *nas_packet_buffer);
int nas_test_reply(int fd,char *nas_packet_buffer);
int SendMsg(int fd,char *head,unsigned char code,char *msg,int len);

/*
******************************
global variant
******************************
*/
unsigned short radius_port=RADIUS_PORT,relay_port=RELAY_PORT,listen_port=LISTEN_PORT;
int debug = 1,out_time=OUT_TIME;
char auth[AUTHENTICATOR_LENGTH+1] = {0,},configuration_file[80]={0,},log_file[200]={0,},listen_ip[80]={0,},radius_ip[80]={0,},relay_ip[80]={0,},secret_key[80]={0,},allow_ip[100][20]={0,},deny_ip[100][20]={0,},allow_file[100]={0,},deny_file[100]={0,};
/*SIGHUP signal function*/
void hupsig(int sig)
{
	char flag[10]={0,},str[1024]={0,};
	if (read_configuration_file(configuration_file)==SUCCESS)
		strcpy(flag,"SUCCESS");
	else
		strcpy(flag," FAILURE");
	sprintf(str,"RELOAD CONFIGURATION FILE %s %s\nCurrent configuration as follow:\n\tlog_file:%s\n\tlisten_port:%d\n\tradius_ip:%s\n\tradius_port:%d\n\trelay_ip:%s\n\trelay_port:%d\n\tsecret_key:%s\n\tout_time:%d(s)\n",log_file,flag,log_file,listen_port,radius_ip,radius_port,relay_ip,relay_port,secret_key,out_time);
	print_msg(str,debug,log_file);
	
	return ;
}

/*SIGCHLD signal function*/
void chldsig(int sig)
{
	int status;
	pid_t pid;
	pid=waitpid(-1,&status,WNOHANG);
	return ;
}

/*SIGPIPE signal function*/
void pipesig(int sig)
{
	print_msg("Recv SIGPIPE signature!!",debug,log_file);
	return ;
}
/*
int main()
{
	char str[MAX]={0,};
	strcpy(log_file,"ERROR");
	
	debug=0;	
	read_configuration_file("./nas.conf");
	
	sprintf(str,"Current configuration parameter as follow:\n\tlog_file:%s\n\tlisten_port:%d\n\tradius_ip:%s\n\tradius_port:%d\n\trelay_ip:%s\n\trelay_port:%d\n\tsecret_key:%s\n\tout_time:%d(s)\n",log_file,listen_port,radius_ip,radius_port,relay_ip,relay_port,secret_key,out_time);
	print_msg(str,debug,log_file);
	go_daemon("testtest",hupsig);
	printf("ID=%d\n",getpid());
	return ;
}
*/
/*main function*/
int main(int argc,char **argv)
{
	unsigned short client_port=0;
	int listen_tcp_fd,new_tcp_fd,address_reuse=-1;
	char client_ip[25]={0,},str[MAX]={0,};
	/*
	***********************************
		set signal function
	***********************************
	*/
	signal(SIGCHLD,SIG_IGN);
	signal(SIGPIPE,pipesig);
	signal(SIGHUP,hupsig);

	/*
	***********************************
		initial parameter
	***********************************
	*/	
	strcpy(log_file,"ERROR");
	if (argc==2 && (strcmp(argv[1],"?")==0||strcmp(argv[1],"help")==0) || argc>8){
		usage(argv[0]);
		exit(0);
	}
	if (argc>2 && strcmp(argv[1],"-f")==0){
		strcpy(configuration_file,argv[2]);	
		if (argc<4 || argc>=4 && strcmp(argv[3],"fg")!=0){
			debug=0;
			go_daemon("Net Access Server",hupsig);
		}
		else debug=1;
		if (read_configuration_file(configuration_file)<0){
			print_msg("Read configuration file failure",debug,log_file);
			exit(-1);
		}
	}
	else
	{
		listen_port=LISTEN_PORT;
		strcpy(radius_ip,RADIUS_IP);
		radius_port=RADIUS_PORT;
		strcpy(relay_ip,RELAY_IP);
		relay_port=RELAY_PORT;
		strcpy(secret_key,SECRET_KEY);
		switch(argc){
			case 8:
				if (strcmp(argv[6],"fg")!=0){
					debug=0;
					go_daemon("Net Access Server",hupsig);
				}
				else debug=1;
			case 7:
				strcpy(secret_key,argv[6]);
			case 6:
				relay_port=atoi(argv[5]);
			case 5:
				strcpy(relay_ip,argv[4]);
			case 4:
				radius_port=atoi(argv[3]);
			case 3:
				strcpy(radius_ip,argv[2]);
			case 2:
				listen_port=atoi(argv[1]);
			case 1:	
				if (argc<8){
					debug=0;
					go_daemon("NetAccess Server",hupsig);
				}
				break;
			default:
				break;
		}	
		if (listen_port<=0)
			listen_port=LISTEN_PORT;
		if (radius_port<=0)
			radius_port=RADIUS_PORT;
		if (relay_port<=0)
			relay_port=RELAY_PORT;
	}

	/*
	***********************************
 		create listen socket
	***********************************
	*/
	if ((listen_tcp_fd=Create(AF_INET,SOCK_STREAM,0))<0){
		sprintf(str,"[TCP]Create tcp socket failed when create listen socket\n",LISTEN_PORT);
		print_msg(str,debug,log_file);
		return -1;
	}
  	address_reuse=1;
   	SetSocketOpt(listen_tcp_fd,SOL_SOCKET,SO_REUSEADDR,(void *)&address_reuse,sizeof(address_reuse));
	SetOutTime(listen_tcp_fd,out_time,0,0);
	SetOutTime(listen_tcp_fd,out_time,0,1);
	if (Bind(listen_tcp_fd,listen_ip,listen_port,AF_INET)<0){
		Close(listen_tcp_fd);
		listen_tcp_fd=-1;
		sprintf(str,"[TCP]Bind INADDR_ANY(%d) failure when create listen socket\n",LISTEN_PORT);
		print_msg(str,debug,log_file);
		return -2;
	}
	sprintf(str,"/*\n-----------------------------------------------\nCurrent configuration parameter as follow:\n\tlog_file:%s\n\tlisten_port:%d\n\tradius_ip:%s\n\tradius_port:%d\n\trelay_ip:%s\n\trelay_port:%d\n\tsecret_key:%s\n\tout_time:%d(s)\n------------------------------------------------\n*/\n",log_file,listen_port,radius_ip,radius_port,relay_ip,relay_port,secret_key,out_time);
	print_msg(str,debug,log_file);
	Listen(listen_tcp_fd,10);
	while(1){//Forks a process when a new tcp connects
		memset(client_ip,0,sizeof(client_ip));
		client_port=new_tcp_fd=-1;
	/*
	**************************************
 		accept new connection
	**************************************
	*/
		if ((new_tcp_fd=Accept(listen_tcp_fd,client_ip,&client_port))<=0)
			continue;
		if (verify_client(client_ip)<=0){
			Close(new_tcp_fd);
			sprintf(str,"Deny client's(%s) request",client_ip);
			print_msg(str,debug,log_file);
			continue;
		}
	/*
	***************************************
		create a new child process
	to deal with new connection.
	***************************************
	*/
		if (fork()>0)
			Close(new_tcp_fd);
		else{
			Close(listen_tcp_fd);
			accept_client_request(new_tcp_fd);
			exit(0);
		}
	}
}

int SendMsg(int fd,char *head,unsigned char code,char *msg,int len)
{
	char buffer[MAX]={0,};
/*	int head_length=sizeof(NAS_HEAD_T);
	memory_copy(buffer,head,head_length);
	buffer[head_length]=code;
	memory_copy(buffer+head_length+1,msg,len);
	
	buffer[head_length+1+len]=END_FLAG1;
	buffer[head_length+1+len+1]=END_FLAG2;
	((NAS_HEAD_T *)buffer)->length=htons(head_length+len+3);
	if ((unsigned char)buffer[0]!=BEGIN_FLAG1)
		(unsigned char)buffer[0]=BEGIN_FLAG1;
	if ((unsigned char)buffer[1]!=BEGIN_FLAG2)
		(unsigned char)buffer[1]=BEGIN_FLAG2;
*/
	len=encapsulation_nas_reply_packet(buffer,head,code,msg,len);
	return nas_request_packet_reply(fd,buffer);
//	return Send(fd,buffer,ntohs(((NAS_HEAD_T*)buffer)->length),0);
//	return Send(fd,buffer,len,0);
}

/*
*******************************************
*******************************************
*/
void display(char *str,int len)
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
**************************************
	usage specification
**************************************
*/
void usage(char *application_name)
{
		printf("Usage:%s [listen_port [radius_ip [radius_port [relay_ip [relay_port [secret_key [daemon]]]]]]]\n",application_name);
		printf("     :%s -f configuration_file [daemon]\n",application_name);
		printf("\tlisten_port >tcp listen port\n");
		printf("\tradius_ip   >radius server ip\n");
		printf("\tradius_port >radius server port\n");
		printf("\trelay_ip    >relay server ip\n");
		printf("\trelay_port  >relay server port\n");
		printf("\tsecret_key  >MD5's secret key\n");
		printf("\tdaemon      >if daemon==\"fg\" then run foreground\n");
		printf("\tconfiguration_file includes above parameter(s),\n");
}

/*
******************************************
	strip blank of head & tail
******************************************
*/
int strip_blank(char *str)
{
	int len=0;
	char *p=str;
	if (!p)
		return 0;
	len=strlen(p);
	while(len>0){
		if (*(p+len-1)==' '|| *(p+len-1)=='\t'){
			*(p+len-1)=0;
			len--;
		}
	  	else
			break;
	}
	len=0;
	while(*p){
		if (*(p+len)!=' ' && *(p+len)!='\t'){
			strcpy(p,p+len);
			break;
		}
		len++;
	}
	return len;
}

/*
*****************************************
	set all parameters from conf-
iguration file.
*****************************************
*/
int read_configuration_file(char *configuration_filename)
{
	int count=0,success_flag=FAILURE;
	char record[101]={0,},keyword[81]={0,},value[81]={0,},err_str[201]={0,};
	FILE *file;
	sprintf(err_str,"Read configuration file %s  failure",configuration_filename);
	if (!configuration_filename)
		goto FAIL;
	file=fopen(configuration_filename,"r");
	if (file==NULL)
		goto FAIL;
	while(fgets(record,100,file)!=NULL){
		if (record[0]=='#' ||record[0]=='!')
			continue;
		sscanf(record,"%80[^=]=%80s",keyword,value);
		strip_blank(keyword);
		strip_blank(value);
		if (strcmp(keyword,"LOG_FILE")==0)
			strcpy(log_file,value);
		if (strcmp(keyword,"LISTEN_PORT")==0)
			listen_port=atoi(value);
		if (strcmp(keyword,"RADIUS_IP")==0)
			strcpy(radius_ip,value);
		if (strcmp(keyword,"RADIUS_PORT")==0)
			radius_port=atoi(value);
		if (strcmp(keyword,"RELAY_IP")==0)
			strcpy(relay_ip,value);
		if (strcmp(keyword,"RELAY_PORT")==0)
			relay_port=atoi(value);
		if (strcmp(keyword,"SECRET_KEY")==0)
			strcpy(secret_key,value);
		if (strcmp(keyword,"OUT_TIME")==0)
			out_time=atoi(value);
		if (strcmp(keyword,"ALLOW_FILE")==0)
			strcpy(allow_file,value);
		if (strcmp(keyword,"DENY_FILE")==0)
			strcpy(deny_file,value);
		memset(record,0,101);
		memset(keyword,0,21);
		memset(value,0,81);
	}
	if (strlen(log_file)==0)
		strcpy(log_file,LOG_FILE);
	if (strlen(radius_ip)==0)
		strcpy(radius_ip,RADIUS_IP);
	if (strlen(secret_key)==0)
		strcpy(secret_key,SECRET_KEY);
	if (strlen(relay_ip)==0)
		strcpy(relay_ip,RELAY_IP);
	if (listen_port<=0)
		listen_port=LISTEN_PORT;
	if (radius_port<=0)
		radius_port=RADIUS_PORT;
	if (relay_ip<=0)
		relay_port=RELAY_PORT;
	if (out_time<=0)
		out_time=OUT_TIME;
	if (strlen(allow_file)==0)
		strcpy(allow_file,ALLOW_FILE);
	if (strlen(deny_file)==0)
		strcpy(deny_file,DENY_FILE);
	fclose(file);

	sprintf(err_str,"Read allow file %s  failure",allow_file);
	success_flag=SUCCESS;
	file=fopen(allow_file,"r");
	if (file==NULL)
		goto FAIL;
	memset(record,0,sizeof(record));
	memset(allow_ip[0],0,sizeof(allow_ip));
	while(fgets(record,100,file)!=NULL){
		if (record[0]=='#' ||record[0]=='!')
			continue;
		strip_blank(record);
		if (strlen(record)>0){
			strncpy(allow_ip[count],record,19);
			count++;
		}
		if (count>=200)
			break;
	}
	fclose(file);
	
	sprintf(err_str,"Read deny file %s  failure",deny_file);
	file=fopen(deny_file,"r");
	count=0;
	if (file==NULL)
		goto FAIL;
	memset(deny_ip[0],0,sizeof(deny_ip));
	memset(record,0,sizeof(record));
	while(fgets(record,100,file)!=NULL){
		if (record[0]=='#' ||record[0]=='!')
			continue;
		strip_blank(record);
		if (strlen(record)>0){
			strncpy(deny_ip[count],record,19);
			count++;
		}
		if (count>=200)
			break;
	}
	fclose(file);
	return (SUCCESS);
FAIL:
	print_msg(err_str,debug,log_file);
	return success_flag;
}

/*
*******************************************
	copy all char from src to dest
include NULL.
*******************************************
*/
int memory_copy(char *dest,char *src,int len)
{
	int index=0;
	if (!dest||!src||len<=0)
		return -1;
	for (;index<len;index++){
		*(dest+index)=*(src+index);
	}
	return len;
}

/*
********************************************
	decode password
********************************************
*/
int password_decode(char *decode_password,char *encode_password,int length)
{
	if (!decode_password||!encode_password||length<=0)
		return -1;
	memory_copy(decode_password,encode_password,length);
	return length;	
}

/*
********************************************
	verify valid of ip
********************************************
*/
int verify_client(char *client_ip)
{
	int index=0,i=0,j=0;
	char first[11]={0,},second[11]={0,},third[11]={0,},fourth[11]={0,},
	     one[11]={0,},two[11]={0,},three[11]={0,},four[11]={0,};
	sscanf(client_ip,"%10[^.].%10[^.].%10[^.].%10s",one,two,three,four);
	while(index<200 && strlen(allow_ip[index])>0){
	
		sscanf(allow_ip[index],"%10[^.].%10[^.].%10[^.].%10s",first,second,third,fourth);
		index++;
		if (strcmp(first,"*")!=0)
			if (strcmp(first,one)!=0)
				continue;

		if (strcmp(second,"*")!=0)
			if (strcmp(second,two)!=0)
				continue;
		if (strcmp(third,"*")!=0)
			if (strcmp(third,three)!=0)
				continue;
		if (strcmp(fourth,"*")!=0)
			if (strcmp(fourth,four)!=0)
				continue;
		return 1;
	}
	index=0;
	while(index<200 && strlen(deny_ip[index])>0){
	
		sscanf(deny_ip[index],"%10[^.].%10[^.].%10[^.].%10s",first,second,third,fourth);
		index++;
		if (strcmp(first,"*")!=0)
			if (strcmp(first,one)!=0)
				continue;

		if (strcmp(second,"*")!=0)
			if (strcmp(second,two)!=0)
				continue;
		if (strcmp(third,"*")!=0)
			if (strcmp(third,three)!=0)
				continue;
		if (strcmp(fourth,"*")!=0)
			if (strcmp(fourth,four)!=0)
				continue;
		return -1;
	}
	return 1;
}
/*
***************************************
	receive request packet from
client,then further deal with it.
***************************************
*/
int accept_client_request(int new_tcp_fd)
{
	int 	return_code=0,total_length=0;
	char 	str[MAX]={0,},recv_buffer[MAX]={0,},nas_packet_buffer[MAX]={0,},err[255]={0,};
	fd_set 		read_set;
	NAS_HEAD_T	*p_nas_packet_head=NULL;
	ATTRIBUTE_T 	return_pair={0,};

//	SetOutTime(new_tcp_fd,out_time,0,0);
//	SetOutTime(new_tcp_fd,out_time,0,1);
	while(return_code>=0){
		FD_ZERO(&read_set);
		FD_SET(new_tcp_fd,&read_set);
		return_code=Select(new_tcp_fd+1,&read_set,NULL,NULL,out_time);
		if (return_code<=0)
			break;
		return_code=Recv(new_tcp_fd,recv_buffer,MAX-1,0);
		if (return_code<=0)
			break;
		total_length+=return_code;
		if (total_length>=MAX){
			strcpy(err,"Error:PACKET TOO LONG FROM CLIENT");
			goto EXIT;
		}
		memory_copy(nas_packet_buffer+total_length-return_code,recv_buffer,return_code);
		if (total_length>=10 &&(unsigned char)nas_packet_buffer[0]==BEGIN_FLAG1 && (unsigned char)nas_packet_buffer[1]==BEGIN_FLAG2 && (unsigned char)nas_packet_buffer[total_length-1]==END_FLAG2 &&(unsigned char)nas_packet_buffer[total_length-2]==END_FLAG1 && ntohs(*((unsigned short *)&nas_packet_buffer[2]))==total_length){
			break;
		}
		if (!((unsigned char )nas_packet_buffer[0]==BEGIN_FLAG1 &&(unsigned char) nas_packet_buffer[1]==BEGIN_FLAG2)){
			strcpy(err,"Error:PACKET BEGIN-FLAG ERROR FROM CLIENT");
			goto EXIT;
		}
		if (total_length>=10){
			if (ntohs(*((unsigned short*)(&nas_packet_buffer[2])))<total_length){
				strcpy(err,"Error:PACKET LENGTH ERROR FROM CLIENT");
				goto EXIT;
			}
		}
	}
	if (return_code<=0){
		strcpy(err,"Error:RECEIVE PACKET OUTTIME FROM CLIENT");
		goto EXIT;
	}
	p_nas_packet_head=(NAS_HEAD_T*)nas_packet_buffer;
	switch(p_nas_packet_head->operation){
		case AUTHENTICATION:
			authentication_request(radius_ip,radius_port,(char *)nas_packet_buffer);
			authentication_reply(new_tcp_fd,nas_packet_buffer);
			break;
		case NAS_TEST:
			nas_test_request(nas_packet_buffer);
			nas_test_reply(new_tcp_fd,nas_packet_buffer);	
			break;
		case REGISTER:
		case MODIFY:
		case QUERY:
		case UNREGISTER:
		case PWD_QUERY:
		case FEE_TRANSFER_IN:
		case APPLY_PWD_PROTECT:
		case GET_PWD_PROTECT_QUESTION:
		case PWD_PROTECT_FETCH:
			relay_request(new_tcp_fd,relay_ip,relay_port,(char *)nas_packet_buffer);
			relay_reply(new_tcp_fd,nas_packet_buffer);
			break;
		default:
			strcpy(err,"Error:THIS OPERATION-TYPE UNDEFINE\n");
			goto EXIT;
	}
	Close(new_tcp_fd);
	exit(0);
EXIT:
	strcat(str,"(UNKNOWN)--");
	strcat(str,err);
	print_msg(str,debug,log_file);
	return_pair.type=RETURN_STRING;
	return_pair.length=2+strlen(err);
	memory_copy(return_pair.value,err,strlen(err));
	//SendMsg(fd,recv_buffer,AUTH_DATA_ERROR,(char *)&return_pair,strlen(err)+2);
	encapsulation_nas_reply_packet(nas_packet_buffer,nas_packet_buffer,AUTH_DATA_ERROR,(char *)&return_pair,strlen(err)+2);
	nas_request_packet_reply(new_tcp_fd,nas_packet_buffer);
	Close(new_tcp_fd);
	exit(-1);
}

/*
********************************************
	verify nas's head in terms of ID
********************************************
*/
int nas_head_verification(char *nas_reply_head,char *nas_request_head,int nas_head_length)
{
	NAS_HEAD_T *d=(NAS_HEAD_T *)nas_reply_head,*s=(NAS_HEAD_T *)nas_request_head;
	if (!d ||!s)
		return -1;
	if (nas_head_length<=0)
		nas_head_length=sizeof(NAS_HEAD_T);
	if (d->id!=s->id ||d->operation!=s->operation ||d->encode!=s->encode)
		return -1;
	return 0;
}

/*
***********************************************
	make nas's reply packet
***********************************************
*/
int encapsulation_nas_reply_packet(char *nas_packet_buffer,char *nas_head,unsigned char return_code,char *attribute,int attribute_len)
{
//	char buffer[MAX]={0,};
	int nas_head_length=sizeof(NAS_HEAD_T);
	memory_copy(nas_packet_buffer,nas_head,nas_head_length);
	*(nas_packet_buffer+nas_head_length)=return_code;
	memory_copy(nas_packet_buffer+nas_head_length+1,attribute,attribute_len);
	
	*(nas_packet_buffer+nas_head_length+1+attribute_len)=END_FLAG1;
	*(nas_packet_buffer+nas_head_length+1+attribute_len+1)=END_FLAG2;
	((NAS_HEAD_T *)nas_packet_buffer)->length=htons(nas_head_length+attribute_len+3);
	if (*(unsigned char*)nas_packet_buffer!=BEGIN_FLAG1)
		*(unsigned char*)nas_packet_buffer=BEGIN_FLAG1;
	if (*(unsigned char*)((nas_packet_buffer+1))!=BEGIN_FLAG2)
		*(unsigned char *)((nas_packet_buffer+1))=BEGIN_FLAG2;
	return ntohs(((NAS_HEAD_T *)nas_packet_buffer)->length);//head_length+len+3;
}

/*
*****************************************
	return nas-reply-packt to client
*****************************************
*/
int nas_request_packet_reply(int fd,char *nas_packet_buffer)
{
	if (fd<0 ||!nas_packet_buffer)
		return -1;
	return Send(fd,nas_packet_buffer,ntohs(((NAS_HEAD_T*)nas_packet_buffer)->length),0);
}

/*
*****************************************
	deal with authentication-re-
quest packet.
*****************************************
*/
int authentication_request(char *radius_ip,unsigned short radius_port,char *nas_packet_buffer)
{
	unsigned short 	port=0;
	int 		radius_udp_fd=-1,radius_packet_length=-1,return_code=-1,min_radius_port=4000,max_radius_port=65000,index=0,pid=0,total_length=0,attribute_total_length=0,address_reuse=0,password_length=0,user_length=0;
	long 		random_number=0;
	char 		*attribute_head=NULL,err_no=AUTH_SUCCESS,err[255]={0,},str[MAX]={0,},ip[25]={0,};
	time_t 		current_time;
	fd_set 		read_set;
	NAS_HEAD_T	*p_nas_packet_head=NULL,nas_packet_head={0,};
	ATTRIBUTE_T 	tmp_pair={0,},user_pair={0,},password_pair={0,},return_pair={0,};
	RADIUS_PACKET_T radius_packet={0,};
	USER		user={0,};

	pid=getpid();
	p_nas_packet_head=(NAS_HEAD_T*)nas_packet_buffer;
//	if (p_nas_packet_head->operation==AUTHENTICATION){
		attribute_head=(char *)(nas_packet_buffer+sizeof(NAS_HEAD_T));
		attribute_total_length=ntohs(p_nas_packet_head->length)-sizeof(NAS_HEAD_T);
		while(1){
			memset(&tmp_pair,0,sizeof(ATTRIBUTE_T));
			tmp_pair=get_attribute_pair(&attribute_head,&attribute_total_length);
			if (tmp_pair.type==NONE)
				break;
			switch (tmp_pair.type){
				case USER_NAME:
					memory_copy((char *)&user_pair,(char *)&tmp_pair,tmp_pair.length);
					break;
				case USER_PASSWORD:
					switch(p_nas_packet_head->encode)
					{
						case UNKNOWN_ENCODE:
						case NOT_ENCODE:
							
							memory_copy((char *)&password_pair,(char *)&tmp_pair,tmp_pair.length);
							break;
						case MD5_ENCODE:
							password_pair.length=2+password_decode((char *)&password_pair,(char *)&tmp_pair,tmp_pair.length);
							password_pair.type=USER_PASSWORD;						break;
						default:
							break;
					}
					break;
				case 80:
					break;
				default:
					break;
			}
			if (attribute_total_length<=0)
				break;
		}
//	}
	if (user_pair.type==USER_NAME){
		memory_copy(user.username,user_pair.value,user_pair.length-2);
	}
	else{
		strcpy(err,"Error:NOT USER_NAME");
		err_no=AUTH_DATA_ERROR;
		goto EXIT;
	}
	if (password_pair.type==USER_PASSWORD){
		memory_copy(user.password,password_pair.value,password_pair.length-2);
	}
	else{
		strcpy(err,"Error:NOT USER_PASSWORD");
		err_no=AUTH_DATA_ERROR;
		goto EXIT;
	}
	memory_copy((char *)&nas_packet_head,nas_packet_buffer,sizeof(NAS_HEAD_T));
	sprintf(str,"(AUTHENTICATION)--[%s/%s]",user.username,user.password);
	radius_udp_fd=Create(AF_INET,SOCK_DGRAM,0);
	address_reuse=1;
 //       SetSocketOpt(radius_udp_fd,SOL_SOCKET,SO_REUSEADDR,(void *)&address_reuse,sizeof(address_reuse));
	
	for (index=min_radius_port+pid%60000;index<=max_radius_port;index=index+1)
		if (Bind(radius_udp_fd,NULL,index,AF_INET)<0)
			continue;
		else break;
	if (index==max_radius_port+1){
		for (index=min_radius_port;index<min_radius_port+pid%60000;index=index+1)
			if (Bind(radius_udp_fd,NULL,index,AF_INET)<0)
				continue;
			else break;
		if (index==min_radius_port+pid%60000){
			Close(radius_udp_fd);
			radius_udp_fd=0;
			strcpy(err,"Error:BIND UDP PORT FAILURE");
			err_no=AUTH_FAILURE;
			goto EXIT;
		}
	}

	random_number=random();
	time(&current_time);
	*(long *)auth=random_number;
	random_number+=current_time;
	*(long*)(auth+4)=random_number;
	random_number-=pid;
	*(long *)(auth+8)=random_number;
	random_number-=pid;
	*(long *)(auth+12)=random_number;
	librad_md5_calc(auth,auth,AUTHENTICATOR_LENGTH);
	password_length=strlen(user.password);
	user_length=strlen(user.username);
	rad_pwencode(user.password,&password_length,secret_key,auth);
	radius_packet_length=RADIUS_HEAD_LENGTH+2+user_length+2+password_length;
	radius_packet.code=AUTHENTICATION_REQUEST;
	radius_packet.id=pid%255;
	radius_packet.length=htons(radius_packet_length);
	memory_copy(radius_packet.auth,auth,AUTHENTICATOR_LENGTH);
	radius_packet.data[0]=AUTHENTICATION_USER_NAME;
	radius_packet.data[1]=2+user_length;
	memory_copy(&radius_packet.data[2],user.username,user_length);
	radius_packet.data[2+user_length]=AUTHENTICATION_USER_PASSWORD;
	radius_packet.data[2+user_length+1]=2+password_length;
	memory_copy(&radius_packet.data[2+user_length+2],user.password,password_length);
	for (index=0;index<RADIUS_RETRANSFER_TIMES;index++){
		return_code=Sendto(radius_udp_fd,(char *)&radius_packet,radius_packet_length,0,radius_ip,radius_port,AF_INET);
		if (return_code>0){
			memset(nas_packet_buffer,0,MAX);
			FD_ZERO(&read_set);
			FD_SET(radius_udp_fd,&read_set);
			return_code=Select(radius_udp_fd+1,&read_set,NULL,NULL,out_time);
			if (return_code<=0)
				continue;
			return_code=Recvfrom(radius_udp_fd,nas_packet_buffer,MAX-1,0,ip,&port);
			if (return_code>0 ){
				err_no=AUTH_FAILURE;
				if (return_code<20 ){
		
					strcpy(err,"Error:RESPONSE PACKET TOO SHORT FROM RADIUS");
					break;
				}
				else if (radius_packet.id!=((RADIUS_PACKET_T *)nas_packet_buffer)->id){
					strcpy(err,"Error:RESPONSE ID ERROR FROM RADIUS");
					break;
				}		
				else if (strcmp(ip,radius_ip)!=0 ){
					strcpy(err,"Error:RESPONSE IP OR PORT ERROR FROM RADIUS");
					break;
				}
				else if(port!=radius_port){
					strcpy(err,"Error:RESPONSE PORT ERROR FROM RADIUS");
					break;
				}
				if (*nas_packet_buffer==AUTHENTICATION_ACCEPT){
					strcpy(err,"AUTHENTICATION SUCCESS");
					err_no=AUTH_SUCCESS;
						
				}
				else if (*nas_packet_buffer==AUTHENTICATION_REJECT){
					strcpy(err,"AUTHENTICATION FAILURE");
					err_no=AUTH_FAILURE;
				}
				else {
					strcpy(err,"RADIUS RETURNS INVALID CODE");
					err_no=	AUTH_FAILURE;
				}
				
			}
		}
		if (return_code>=0)
			break;
	}
	if (return_code<0){
		strcpy(err,"Error:RADIUS NO RESPONSE");
		err_no=AUTH_NO_RESPONSE;
	}
	strcat(str,err);
	print_msg(str,debug,log_file);
	return_pair.type=RETURN_STRING;
	return_pair.length=2+strlen(err);
	memory_copy(return_pair.value,err,strlen(err));
	Close(radius_udp_fd);
	radius_udp_fd=0;
EXIT:
	return encapsulation_nas_reply_packet(nas_packet_buffer,(char *)&nas_packet_head,err_no,(char *)&return_pair,2+strlen(err));
}

/*
****************************************
	return authentication result
to client.
****************************************
*/
int authentication_reply(int fd, char *nas_packet_buffer)
{
	return nas_request_packet_reply(fd,nas_packet_buffer);
}

/*
*****************************************
	deal with relay-request packet.
*****************************************
*/
int relay_request(int fd,char *relay_ip,unsigned short relay_port,char *nas_packet_buffer)
{
	int relay_tcp_fd=-1,err_no=-1,response_flag=0,ret=0,address_reuse=0;
	char err[255]={0,},str[MAX]={0,};
	fd_set read_set;
	NAS_HEAD_T	nas_packet_head={0,};
	ATTRIBUTE_T 	return_pair={0,};
	
	memory_copy((char *)&nas_packet_head,nas_packet_buffer,sizeof(NAS_HEAD_T));
	if ((relay_tcp_fd=Create(AF_INET,SOCK_STREAM,0))<0){
		print_msg("Error:CREATE RELAY TCP SOCKET FAILURE\n",debug,log_file);	
		goto EXIT;
	}   
	address_reuse=1;
   	SetSocketOpt(relay_tcp_fd,SOL_SOCKET,SO_REUSEADDR,(void *)&address_reuse,sizeof(address_reuse));
//	SetOutTime(relay_tcp_fd,out_time,0,0);
//	SetOutTime(relay_tcp_fd,out_time,0,1);
	alarm(2);
	err_no=Connect(relay_tcp_fd,relay_ip,relay_port,AF_INET);
	alarm(0);
	if (err_no!=0){
		strcpy(err,"Error:CONNECT RELAY SERVER FAILURE");
	}
	if (err_no==0){
		response_flag=1;
		err_no=nas_request_packet_reply(relay_tcp_fd,nas_packet_buffer);
		if (err_no>0){
			while(err_no>0){
				FD_ZERO(&read_set);
				FD_SET(relay_tcp_fd,&read_set);
				ret=Select(relay_tcp_fd+1,&read_set,NULL,NULL,out_time);
				if (ret<=0)
					break;
				ret=Recv(relay_tcp_fd,nas_packet_buffer,MAX-1,0);
				if (ret<=0)
					break;
				err_no=Send(fd,nas_packet_buffer,err_no,0);
				if (err_no<=0 ||err_no>=2 &&(unsigned char) nas_packet_buffer[err_no-2]==END_FLAG1 && (unsigned char )nas_packet_buffer[err_no-1]==END_FLAG2){
					print_msg("(RELAY)--SUCCESS\n",debug,log_file);
				        return 0;
				}
			}
			strcpy(err,"Error:RELAY FAILURE SINCE WAIT RELAY-RESPONSE OUTTIME");
		}
		else
			strcpy(err,"Error:RELAY FAILURE SINCE SEND FAILURE");
		Close(relay_tcp_fd);
	}
	
	switch(nas_packet_head.operation){
		case REGISTER:
			err_no=REGISTER_NO_RESPONSE;
			break;
		case MODIFY:
			err_no=MODIFY_NO_RESPONSE;
			break;
		case QUERY:
			err_no=QUERY_NO_RESPONSE;
			break;
		case UNREGISTER:
			err_no=UNREGISTER_NO_RESPONSE;
			break;
		default:
			err_no=REGISTER_NO_RESPONSE;
			break;
	}
EXIT:
	return_pair.type=RETURN_STRING;
	return_pair.length=2+strlen(err);
	strcpy(return_pair.value,err);
	encapsulation_nas_reply_packet(nas_packet_buffer,(char *)&nas_packet_head,err_no,(char *)&return_pair,strlen(err)+2);
	if(relay_reply(fd,nas_packet_buffer)<=0)
	{
		print_msg("(RELAY)--Error:REPLY CLIENT FAILURE\n",debug,log_file);
	}
	else
	{
		strcat(str,"(RELAY)--");
		strcat(str,err);
		print_msg(str,debug,log_file);
	}
	return 0;
}
/*
****************************************
	return relay result
to client.
****************************************
*/
int relay_reply(int fd,char *nas_packet_buffer)
{
	return nas_request_packet_reply(fd,nas_packet_buffer);
}

/*
*****************************************
	deal with nas-test-request packet.
*****************************************
*/
int nas_test_request(char *nas_packet_buffer)
{
	unsigned short 	port;
	int 		min_radius_port=4000,max_radius_port=60000,i=0,pid,length=0,ret=0,total_length=0,address_reuse=0,test_relay_tcp_fd=0,test_udp_fd=0,relay_flag=0,radius_flag=0;
	long 		random_number;
	char 		err[255]={0,},err_no=AUTH_SUCCESS,str[MAX]={0,},ip[25]={0,},nas_test_packet_buffer[MAX]={0,};
	fd_set 		read_set;
	NAS_HEAD_T 	nas_packet_head={0,};
	ATTRIBUTE_T 	return_pair={0,};
	RADIUS_PACKET_T radius_packet={0,};

	memory_copy((char *)&nas_packet_head,nas_packet_buffer,sizeof(NAS_HEAD_T));
	if ((test_relay_tcp_fd=Create(AF_INET,SOCK_STREAM,0))<0){
		print_msg("Error:CREATE TEST RELAY TCP SOCKET FAILURE\n",debug,log_file);	
		goto FAIL;
	}
	address_reuse=1;
   	SetSocketOpt(test_relay_tcp_fd,SOL_SOCKET,SO_REUSEADDR,(void *)&address_reuse,sizeof(address_reuse));
//	SetOutTime(test_relay_tcp_fd,out_time,0,0);
//	SetOutTime(test_relay_tcp_fd,out_time,0,1);
	alarm(2);
	err_no=Connect(test_relay_tcp_fd,relay_ip,relay_port,AF_INET);
	alarm(0);
	strcpy(err,"Error:RELAY TEST FAILURE SINCE CANNOT CONNECT SERVER ");
	if (err_no==0){
		relay_flag=0;
		err_no=nas_request_packet_reply(test_relay_tcp_fd,nas_packet_buffer);
		if (err_no>0){
				
			while(ret>=0){
				FD_SET(test_relay_tcp_fd,&read_set);
				ret=Select(test_relay_tcp_fd+1,&read_set,NULL,NULL,out_time);
				if (ret<=0)
					break;
				ret=Recv(test_relay_tcp_fd,nas_packet_buffer,MAX-1,0);
				if (ret<=0)
					break;
				total_length+=ret;
				if (total_length>=MAX){
					strcpy(err,"Error:RELAY TEST FAILURE SINCE PACKET HAS NOT END-FLAG ");
					goto FAIL;
				}
				memory_copy(nas_test_packet_buffer+total_length-ret,nas_packet_buffer,ret);
				if (total_length>=10 &&(unsigned char)nas_test_packet_buffer[0]==BEGIN_FLAG1 && (unsigned char)nas_test_packet_buffer[1]==BEGIN_FLAG2 && (unsigned char)nas_test_packet_buffer[total_length-1]==END_FLAG2 &&(unsigned char)nas_test_packet_buffer[total_length-2]==END_FLAG1 && ntohs(*((unsigned short *)&nas_test_packet_buffer[2]))==total_length){
					break;
				}
				if (!((unsigned char )nas_test_packet_buffer[0]==BEGIN_FLAG1 &&(unsigned char) nas_test_packet_buffer[1]==BEGIN_FLAG2)){
					strcpy(err,"Error:RELAY TEST FAILURE SINCE PACKET HAS NOT BEGIN-FLAG ");
					goto FAIL;
				}
			//	if (total_length>=10 && (unsigned char)nas_test_packet_buffer[total_length-1]==END_FLAG2 &&(unsigned char)nas_test_packet_buffer[total_length-2]==END_FLAG1){
			//		break;
			//	}
				if (total_length>=10){
					if (ntohs(*((unsigned short*)(&nas_test_packet_buffer[2]))<total_length)){
						strcpy(err,"Error:RELAY TEST FAILURE SINCE PACKET LENGTH ERROR ");
						goto FAIL;
					}
				}
			}
			if (total_length<=0){
				if (total_length==0)
					strcpy(err,"Error:RELAY TEST FAILURE SINCE WAIT RELAY-RESPONSE OUTTIME ");
				else
					strcpy(err,"Error:RELAY TEST FAILURE SINCE HAS NOT END-FLAG ");
				goto FAIL;
			}
			if (total_length>=10 && nas_test_packet_buffer[sizeof(NAS_HEAD_T)]==TEST_SUCCESS){
				if (nas_head_verification((char *)&nas_packet_head,nas_test_packet_buffer,0)==0){
					relay_flag=1;
					strcpy(err,"RELAY TEST SUCCESS ");
				}
				else{
					strcpy(err,"Error:RELAY TEST FAILURE SINCE SEND AND RECV PACKET NOT CONSIST ");
				}
			}
		}
		else
		{
			strcpy(err,"Error:RELAY TEST FAILURE SINCE FORWORD DATA FAILURE ");
		}
	}
FAIL:
	Shutdown(test_relay_tcp_fd,2);
	Close(test_relay_tcp_fd);
	test_udp_fd=Create(AF_INET,SOCK_DGRAM,0);
	address_reuse=1;
   	SetSocketOpt(test_udp_fd,SOL_SOCKET,SO_REUSEADDR,(void *)&address_reuse,sizeof(address_reuse));
	for (i=min_radius_port;i<=max_radius_port;i=i+1)
		if (Bind(test_udp_fd,NULL,i,AF_INET)<0)
			continue;
		else break;
	if (i==max_radius_port+1){
		print_msg("Error:BIND UDP IP & PORT FAILURE\n",debug,log_file);
		Close(test_udp_fd);
		test_udp_fd=0;
		goto EXIT;
	}

	random_number=random();
	pid=getpid();
	length=47;
	radius_packet.code=AUTHENTICATION_REQUEST;
	radius_packet.id=pid%255;
	radius_packet.length=htons(length);
	*(long *)radius_packet.auth=random_number;
	*(long *)(radius_packet.auth+4)=random_number-pid;
	*(long *)(radius_packet.auth+8)=random_number-2*pid;
	*(long *)(radius_packet.auth+12)=random_number-3*pid;
	radius_packet.data[0]=1;
	radius_packet.data[1]=9;
	memory_copy(&radius_packet.data[2],"nastest",4);
	radius_packet.data[2+7]=2;
	radius_packet.data[2+7+1]=18;
	memset(&radius_packet.data[2+7+2],'A',AUTHENTICATOR_LENGTH);
//	print_msg("Recv packet ..............\n",debug,log_file);
//	display((char *)&packet,length);//
	for (i=0;i<RADIUS_RETRANSFER_TIMES;i++){
		ret=Sendto(test_udp_fd,(char *)&radius_packet,length,0,radius_ip,radius_port,AF_INET);
		if (ret>0){
			memset(nas_packet_buffer,0,MAX);
			FD_ZERO(&read_set);
			FD_SET(test_udp_fd,&read_set);
			ret=Select(test_udp_fd+1,&read_set,NULL,NULL,out_time);
			if (ret<=0)
				continue;
			ret=Recvfrom(test_udp_fd,nas_packet_buffer,MAX-1,0,ip,&port);
			if (ret>=20){
				if (radius_packet.id==((RADIUS_PACKET_T *)nas_packet_buffer)->id && strcmp(ip,radius_ip)==0 && port==radius_port){
					radius_flag=1;
					break;
				}
			}
		}
	}
	Close(test_udp_fd);
	test_udp_fd=0;
EXIT:
	if (relay_flag==1 && radius_flag==1){
		strcpy(err,"RADIUS & RELAY TEST SUCCESS");
		err_no=TEST_SUCCESS;
	}
	else if (relay_flag!=1 && radius_flag==1){
		strcat(err,"BUT RADIUS TEST SUCCESS");
		err_no=RELAY_TEST_FAILURE;
	}
	else if (relay_flag==1 && radius_flag!=1){
		strcpy(err,"Error:RADIUS TEST FAILURE BUT RELAY TEST SUCCESS");
		err_no=RADIUS_TEST_FAILURE;
	}
	else{
		strcat(err,"&RADIUS TEST FAILURE");
		err_no=TEST_FAILURE;
	}
	strcpy(str,"(NAS TEST)--");
	strcat(str,err);
	print_msg(str,debug,log_file);
	return_pair.type=RETURN_STRING;
	return_pair.length=2+strlen(err);
	memory_copy(return_pair.value,err,strlen(err));
	return encapsulation_nas_reply_packet(nas_packet_buffer,(char *)&nas_packet_head,err_no,(char *)&return_pair,strlen(err)+2);

}

/*
****************************************
	return nas-test result
to client.
****************************************
*/
int nas_test_reply(int fd,char *nas_packet_buffer)
{
	return nas_request_packet_reply(fd,nas_packet_buffer);
}
