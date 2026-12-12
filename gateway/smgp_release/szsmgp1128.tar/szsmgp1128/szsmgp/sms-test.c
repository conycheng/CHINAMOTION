/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

/*****************************************************************
 *	SMS-TEST.C 	Create By Jeb		2002.05
 *
 *	TEST-SMS 
 *
 *****************************************************************/

#include <sys/socket.h>
#include <netinet/in.h>
#include <string.h>
#include <netdb.h>
#include <stdio.h>
#include <signal.h>
#include <fcntl.h>
#include <termio.h>
#include <termios.h>
#include <time.h>
#include <signal.h>
#include <errno.h>
#include <unistd.h>
#include <pthread.h>
#include <sys/time.h>
#include <sys/types.h>
#include <unistd.h>
#include <setjmp.h>

#include "sms_api.h"

static int system_exit, db_error;
static int Sock_Fd, Flag_Protocol, Sms_Pthread, S_L;
static int sms_pid, sms_udhi, sms_fmt;
static int serport,version, qrytime, trytime, gwid, priority, timeout;
static char protocol[10], logname[20], logpass[20], alias[50];
static char corpid[10], serip[20], questatus[32], mt_scrmem[10], MT_M;
static char srcid[25], gw[10], userid[40], countrycode[10], source_id[15]; 
static char db_user[32], db_passwd[32], db_name[32];
static char mt_monitor[256];

unsigned long long sourceid;

extern char	LogPath[128];
extern char errlog[128];
extern char mtlog[128];
extern char mocon[128];
extern char molog[128];

pthread_attr_t thread_attr;
pthread_t read_thread;


void 	init_sms();
int		bind_sms();
void 	sock_timeout();
void 	*read_smc(void *arg);
int 	submit_message(char *nsrc, char *ndest, char *nmsg);
int 	connect_sock(char *ServerIp, int ServerPort);
void 	write_log(char *strname, char *str);
extern unsigned long long str_sum(char* const str);

int res, seq_no, sp_return, iflen, binary_len;
int	msg_level, sgip_fee_type, tp_pid, fee;
int	gw_id, retry_times, mobile_vendor, data_failt;
int rseq_no, block_total, block_no, delivery, msglen, ifencode, mt_flag;
int	msg_length, fee_user_type, data_encode, data_type, tp_udhi, msg_fmt;
	
char src_mobile[25], givenvalue[10], mtbuf[256];
char status_list[10], src[25], dest[25], msg[2048], code[10], ifmsg[2048];
char user_type[3], fmt[3], w_type[3], v_time[20], a_time[20], mobile[5];
char msg_head[128], binary_str[64], msg_contt[512];
char service_id[12], fee_type[10], fee_code[10], fixed_fee[10], mo_flag[5]; 
char fee_terminal_id[25], msg_content[512], mobile_model[15]; 

void write_log(char *strname, char *str)
{
    char    temp[50];
	char    filen[80], ftime[30];
	int     Log_Fd;

	time_t clock;
	struct tm *tptr;
	time(&clock);
	tptr = localtime(&clock);
	sprintf(temp,"%s%04d%02d%02d", strname, tptr->tm_year+1900, tptr->tm_mon+1, tptr->tm_mday);
	sprintf(ftime,":::%02d:%02d:%02d ", tptr->tm_hour, tptr->tm_min, tptr->tm_sec);
	
   	if(( Log_Fd = open(strname, O_RDWR | O_CREAT, 0666)) < 0)
       	printf(" open log file error\n");

   	lseek(Log_Fd, 0L, SEEK_END);
  	write(Log_Fd, str, strlen(str));
   	write(Log_Fd, ftime, strlen(ftime));
	write(Log_Fd, "\n", 1);
	close(Log_Fd);
}

void init_sms()
{
	int		i, initsms, pos;
	char	buf[256];
	
	initsms = 0;

  	initsms = GetString(gw, "Protocol", protocol, "gw.ini");
	if( initsms!=0 )
    {
	 	sprintf(buf, "INIT_SMS : The Section [%s] Is Not Exist", gw);
		printf(" %s!\n", buf);
	 	exit(1);
	}

  	GetString(gw, "GateWay", alias, "gw.ini");
    GetString(gw, "IcpId", logname, "gw.ini");
	GetString(gw, "IcpPass", logpass, "gw.ini");
	GetString(gw, "CorpId", corpid, "gw.ini");
	GetString(gw, "SrcId", srcid, "gw.ini");
	GetString(gw, "ServerIp", serip, "gw.ini");
	GetString(gw, "UserName", db_user, "gw.ini");
	GetString(gw, "PassWord", db_passwd, "gw.ini");
	GetString(gw, "DbSid", db_name, "gw.ini");
	GetString(gw, "SourceId", source_id, "gw.ini");
	GetString(gw, "CountryCode", countrycode, "gw.ini");
	GetString(gw, "QueStatus", questatus, "gw.ini");
	GetString(gw, "MonitorPage", mt_scrmem, "gw.ini");
	GetString(gw, "LogPath", LogPath, "gw.ini");
	
	gwid=GetInt(gw, "GwId", "gw.ini");
	serport=GetInt(gw, "ServerPort", "gw.ini");
	version=GetInt(gw, "Version", "gw.ini");
	qrytime=GetInt(gw, "QryTime", "gw.ini");
	trytime=GetInt(gw, "TryTime", "gw.ini");
	priority=GetInt(gw, "Priority", "gw.ini");
	timeout=GetInt(gw, "TimeOut", "gw.ini");
 	Sms_Pthread=GetInt(gw, "SmsPthread", "gw.ini");
    S_L=GetInt(gw, "MonitorLine", "gw.ini");
	sms_pid=GetInt(gw, "SmsPid", "gw.ini");
	sms_udhi=GetInt(gw, "SmsUdhi", "gw.ini");
	sms_fmt=GetInt(gw, "SmsFmt", "gw.ini");

	sourceid = str_sum(source_id);
	
	if( trytime>10 )
		trytime = 3;
	
	if( priority>9 )
		priority = 3;

	if( Sms_Pthread>3 )
	    Sms_Pthread = 3;

	#ifdef DEBUG
	printf(" protocol = %s!\n", protocol);
	printf(" logname = %s!\n", logname);
	printf(" logpass = %s!\n", logpass);
	printf(" CorpId = %s!\n", corpid);
	printf(" SrcId = %s!\n", srcid);
	printf(" serip = %s!\n", serip);
	printf(" serport = %d--\n", serport);
	printf(" version = %d--\n", version);
	printf(" qrytime = %d--\n", qrytime);
	printf(" priority = %d--\n", priority);
	printf(" timeout = %d--\n", timeout);
	printf(" source_id = %s!\n", source_id);
	printf(" sourceid = %llu--\n", sourceid);	
	printf(" countrycode = %s!\n", countrycode);
	printf(" sms_pid = %d--\n", sms_pid);
	printf(" sms_udhi = %d--\n", sms_udhi);
	printf(" sms_fmt = %d--\n", sms_fmt);

	printf(" gwid = %d!\n", gwid);
	printf(" questatus = %s!\n", questatus);
	printf(" trytime = %d--\n", trytime);

	printf(" username = %s!\n", db_user);
	printf(" password = %s!\n", db_passwd);
	printf(" db_name = %s!\n", db_name);

	#endif

	if( strcmp(protocol, "smpp")==0 ) 
		Flag_Protocol = 1;
	else if( strcmp(protocol, "cmpp")==0 )
		Flag_Protocol = 2;
	else if( strcmp(protocol, "sgip")==0 )
		Flag_Protocol = 3;
	else if( strcmp(protocol, "smgp")==0 )
		Flag_Protocol = 4;
	else
		Flag_Protocol = 0;
	
	if( !Flag_Protocol )
		exit(1);
}

void sock_timeout()
{
	printf("Connect Socket Timeout");
	exit(3);
}

int connect_sock(char *ServerIp, int ServerPort)
{
	int		sock_fd;
	char	msg[300];

    struct sockaddr_in Serv_Addr;

	bzero((char *)&Serv_Addr, sizeof(Serv_Addr));
	Serv_Addr.sin_family = AF_INET;
	Serv_Addr.sin_addr.s_addr=inet_addr(ServerIp);
	Serv_Addr.sin_port = htons(ServerPort);

	if((sock_fd=socket(AF_INET,SOCK_STREAM,0))<0)
		return -2;

	signal(SIGALRM, sock_timeout);
	alarm(30);

	if( connect(sock_fd, (struct sockaddr *)&Serv_Addr,sizeof(Serv_Addr))<0 )
	{
		sprintf(msg, "Socket Connect Error: %d == %s", errno, strerror(errno));
		printf(msg);
		alarm(0);
		return -2;
	}
  	
	alarm(0);
    signal(SIGALRM, SIG_IGN);

	return sock_fd;
}


int	bind_sms()
{
	int		res, len0, bind_flag, system_type;

	res = -1;
	system_type = 0;

  	Sock_Fd = connect_sock(serip, serport);
	
	if( Sock_Fd<0 )
		return Sock_Fd;

	switch( Flag_Protocol )
	{
		case 1:   //smpp
			bind_flag = 2; 	//1:BNDRCV 2:BNDTRN
			res = smpp_bind(Sock_Fd, logname, logpass, bind_flag, system_type, version);
			break;

		case 2:   //cmpp
			len0 = 9;
			res = cmpp_bind(Sock_Fd, logname, logpass, version, len0);
			break;

		case 3:   //sgip
			res = sgip_bind(Sock_Fd, logname, logpass, sourceid);
			break;

		case 4:	  //smgp
			bind_flag = 2;	//0:only send 1:only recv 2:send and recv
			len0 = 7;
			res = smgp_bind(Sock_Fd, logname, logpass, bind_flag, version, len0);
			break;

		default:
			res = -1;
			break;

	}

	return res;

}

/*
	A	状态:流水号:smcmsg_id				//SUBMIT回应
	B	content								//普通上行
	C	submit_time:do_time:stat:smcmsg_id	//状态报告
*/


int read_smcmsg(int sock_fd)
{
	
	int		i, res;
	char	st[3], src[22], dest[22], o_msg[512], msg[512];
	
	switch( Flag_Protocol)
	{
		case 1:
			res=smpp_deliver(sock_fd, st, src, dest, o_msg, msg, timeout);
			if( res<0 )
				return -1;
			break;

		case 2:
			res=cmpp_deliver(sock_fd, st, src, dest, o_msg, msg, timeout);
			if( res<0 )
				return -1;
			break;

		case 3:
			res=sgip_read(sock_fd, st, msg, timeout);
			if( res<0 )
				return -1;
			break;
		case 4:
			res=smgp_deliver(sock_fd, st, src, dest, o_msg, msg, timeout);
			if( res<0 )
				return -1;
			break;
			
		default:
			return -1;
			break;


	}
	
	printf(" read msg st = %s!\n", st);

	switch( st[0] )
	{
		case 'A':	//提交应答
			res = 1;
			printf(" msg = %s!\n", msg);
			printf(" o_msg= %s!\n", o_msg);
			break;

		case 'B':	//普通上行
			printf(" src = %s!\n", src);
			printf(" dest = %s!\n", dest);
			printf(" msg = %s!\n", msg);
			printf(" o_msg= %s!\n", o_msg);
			res = 1;
			break;

		case 'C':	//状态报告
			res = 1;
			printf(" msg = %s!\n", msg);
			printf(" o_msg= %s!\n", o_msg);
			break;
		
		case 'E':
			res = 1;
			printf(" Test ....\n");
			break;

		default:
			res = -1;
			break;

	}	

	return res;

}



int main(int argc, char **argv)
{
	int		i, res, flag_bind;
	long 	curr_clock, prev_clock;
	char	buf[128], lineid[10];

	system_exit = 0;
	db_error = 0;

  	prev_clock = time(0) - qrytime;
	
	if( argc!=2 && && argc!=3 && argc!=5 )
	{
    	printf("    Format : %s 1[2...] src dest message \n", argv[0]);
    	exit(1);
    } else {
		if( atoi(argv[1])>99 )
		{
			printf("    Format : %s 1[2...] src dest message \n", argv[0]);
			exit(1);
		}

        strcpy(gw, "GW");
        strcat(gw, argv[1]);
    }
	
	signal(SIGINT,SIG_IGN);
    signal(SIGHUP,SIG_IGN);
	signal(SIGQUIT,SIG_IGN);
	signal(SIGPIPE,SIG_IGN);
	signal(SIGTTOU,SIG_IGN);
	signal(SIGTTIN,SIG_IGN);
	signal(SIGTERM,SIG_IGN);

	init_sms();
	
	res = bind_sms();
	
	printf(" bind_sms res = %d!\n", res);
	
	if( argc==2 )
	{
		printf(" bind_sms test ok\n");
		exit(1);
	}

	if( res!=0 )
	{
	    printf("***Connect Short Message GateWay Fail***");
		exit(1);
	} else 
	    printf("Connect Short Message GateWay Ok");
	
	if( argc==5 )
	{
		res = submit_message(argv[2], argv[3], argv[4]);
		printf(" submit_message res = %d!\n", res);
		pthread_create(&read_thread, NULL, read_smc, NULL);
	}

	if( argc==3 )
		pthread_create(&read_thread, NULL, read_smc, NULL);
	
	for(;;)
	{
		res = 0;
		curr_clock = time(0);

    	if(	(curr_clock-prev_clock) > qrytime ) 
		{	
			switch( Flag_Protocol )
			{
				case 1:
					res = smpp_enquire(Sock_Fd);
					break;

				case 2:
					res = cmpp_enquire(Sock_Fd);
					break; 

				case 3:
					res = sgip_enquire(Sock_Fd);
					break; 

				case 4:
					res = smgp_enquire(Sock_Fd);
					break;

				default:
					res = -1;
					break;
			}

          	prev_clock = curr_clock;

			#ifdef DEBUG
				printf(" qry res = %d!\n", res);
				printf(" system_exit = %d!\n", system_exit);
			#endif

    	}

		if( res<0 || system_exit>0 ) 
		{
			system_exit = 1;
			sleep(10);
			exit(1);
		}

		sleep(3);

	}
	
	system_exit = 1;

	return 0;
	
}

int submit_message(char *nsrc, char *ndest, char *nmsg)
{
	int	
	msg_level = priority;
	seq_no = 10000;
	msglen = 0;
	tp_udhi = 0;
	tp_pid = 0;
	delivery = 1;
	
	strcpy(service_id, "9999");
	strcpy(v_time, "00");
	strcpy(a_time, "00");

	strcpy(src, nsrc);
	strcpy(dest, ndest);

	msg_fmt = 8;
	strcpy(msg_content, nmsg);
	msg_length = GBK_UNI(msg_content, strlen(msg_content));

	switch (Flag_Protocol) 
	{
		case 1: //smpp
			res = smpp_submit(
				Sock_Fd,
				seq_no,
				delivery,
				service_id,
 				srcid,	
 				dest,
				tp_udhi,			
				tp_pid,
				msg_level,
				v_time,
				a_time,
				msg_fmt, 		
				msg_length, 	
				msg_content);
			break;

		case 2: //cmpp

			fee_user_type = 2;
			strcpy(fee_terminal_id, "  ");
			strcpy(fee_type, "01");
			strcpy(fee_code, "000000");

			res = cmpp_submit(
				Sock_Fd,
				seq_no,
 				delivery, 
 				msg_level,   
 				service_id,  
 				fee_user_type, 	
 				fee_terminal_id,
				tp_pid,
 				tp_udhi,	
 				msg_fmt,
 				corpid,   
 				fee_type,    
 				fee_code,   
				v_time,
				a_time,
 				src,      
 				dest,     
 				msg_length,   	
 				msg_content);
			break;

		case 3: //sgip

			strcpy(fee_terminal_id, "  ");
			sgip_fee_type = 1;
			strcpy(fee_code, "000000");
			strcpy(givenvalue, "000000");
			mt_flag = 2;

			res = sgip_submit(
				Sock_Fd,
				seq_no,
				sourceid,
				srcid,
				fee_terminal_id,
				dest, 
				corpid,     
				service_id,	
				sgip_fee_type, 
				fee_code, 
				givenvalue,
				mt_flag,
				msg_level,
				v_time,
				a_time,
				delivery,
				tp_pid,
				tp_udhi,
				msg_fmt,
				msg_length,
				msg_content);
			break;
			
		case 4:	 //smgp

			fee_user_type = 7;
			strcpy(fee_type, "00");
			strcpy(fee_code, "000000");
			strcpy(fixed_fee, "000000");
			strcpy(fee_terminal_id, srcid);

			res = smgp_submit(
					Sock_Fd,
					seq_no,
 					fee_user_type, 	
 					delivery, 
 					msg_level,   
 					service_id,  
 					fee_type,    
 					fee_code,   
 					fixed_fee,   
 					msg_fmt,
					v_time,
					a_time,
 					src,      
 					fee_terminal_id,
 					dest,     
 					msg_length,   	
 					msg_content);
				break;

			default:
				res = -1;
				break;

	}
		
	printf(" submit res = %d!\n", res);
	sleep(15);
	system_exit = 1;

	return res;
}

void *read_smc(void *arg)
{
	int		res;
	
	pthread_detach(pthread_self());

	for(;;)
	{
		res = read_smcmsg(Sock_Fd);

		#ifdef DEBUG
			printf(" read_smcmsg res = %d!\n", res);
		#endif

		if( res<0 || system_exit>0  )
		{
			system_exit = 1;
			break;
		}

		usleep(10000);
	}
	
	system_exit = 1;

	pthread_exit(0);
	return NULL;
}

/* End */

