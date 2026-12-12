/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

/*****************************************************************
 *	SMS-MT.C 	Create By Jeb		2002.05
 *
 *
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

#define Max_Thread	10
#define NULL_STR	"                                                                                "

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
pthread_t send_thread[Max_Thread];
pthread_t read_thread;


void 	init_sms();
int		bind_sms();
void 	sock_timeout();
void 	*send_smcmsg(void *arg);
void 	*read_smc(void *arg);
void 	disp_clock(int row, int col);
int 	connect_sock(char *ServerIp, int ServerPort);
void 	write_log(char *strname, char *str);
extern unsigned long long str_sum(char* const str);

struct SendSmcData
{
	int res, sequ_no, sp_return, iflen, binary_len;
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

} send_smc[Max_Thread];

void disp_clock(int row, int col)
{
	static time_t clock;
	static struct tm *tptr;

	time(&clock);
	tptr = localtime(&clock);
	sprintf(mt_monitor, "--->%02d-%02d %02d:%02d:%02d ", tptr->tm_mon+1, tptr->tm_mday,tptr->tm_hour, tptr->tm_min, tptr->tm_sec);

	put_scr_mem(row, col, mt_monitor);
}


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
	
	if( strlen(LogPath)<4 )
	{
		getcwd(LogPath, 128);
		strcpy(filen, LogPath);
		strcat(filen, "/");
	}else
		strcpy(filen, LogPath);

	strcat(filen, temp);

   	if(( Log_Fd = open(filen, O_RDWR | O_CREAT, 0666)) < 0)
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
		write_log(errlog, buf);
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
	MT_M = mt_scrmem[0];
	
	if( trytime>10 )
		trytime = 10;
	
	if( priority>9 )
		priority = 9;

	if( Sms_Pthread>3 )
	    Sms_Pthread = 2;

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

	open_scr_mem(MT_M);

	for(i=0; i<=7; i++)
		put_scr_mem(S_L+i, 0, NULL_STR);

	put_scr_mem(S_L, 20,"*** Short Message GateWay(MT) Monitor ***");
 	sprintf(mt_monitor, "GateWay:%s  Ip:%s  Port:%d", alias, serip, serport);
	
	pos = 40-strlen(mt_monitor)/2;

	put_scr_mem(S_L+1, pos, mt_monitor);
	put_scr_mem(S_L+3, 0, "Send : ");
	put_scr_mem(S_L+4, 0, "Recv : ");
	put_scr_mem(S_L+5, 0, "Msg  : ");


}

void sock_timeout()
{
	write_log(errlog, "Connect Socket Timeout");
	put_scr_mem(S_L+5, 8, NULL_STR);
	put_scr_mem(S_L+5, 8, "Connect Socket Timeout");
	disp_clock(S_L+5, 60);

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

	put_scr_mem(S_L+5, 8, NULL_STR);
	put_scr_mem(S_L+5, 8, "Connect Short Message GateWay ...");

	if( connect(sock_fd, (struct sockaddr *)&Serv_Addr,sizeof(Serv_Addr))<0 )
	{
		sprintf(msg, "Socket Connect Error: %d == %s", errno, strerror(errno));
		put_scr_mem(S_L+5, 8, NULL_STR);
		put_scr_mem(S_L+5, 8, msg);
		disp_clock(S_L+5, 60);
		write_log(errlog, msg);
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
			bind_flag = 0;	//0:only send 1:only recv 2:send and recv
			len0 = 7;		
			res = smgp_bind(Sock_Fd, logname, logpass, bind_flag, version, len0);
			break;

		default:
			res = -1;
			break;

	}

 	strcpy(mt_monitor, "Len:0037  Id:0001  Status:0000  Seq:0001"); 
    put_scr_mem(S_L+3, 8, NULL_STR);
	put_scr_mem(S_L+3, 8, mt_monitor);

 	sprintf(mt_monitor, "Len:0025  Id:8001  Status:%04d  Seq:0001", res); 
    put_scr_mem(S_L+4, 8, NULL_STR);
	put_scr_mem(S_L+4, 8, mt_monitor);

	return res;

}

/*
	A	状态:流水号:smcmsg_id				//SUBMIT回应
	B	content								//普通上行
	C	submit_time:do_time:stat:smcmsg_id	//状态报告
*/


int read_smcmsg(int sock_fd)
{
	
	int		i, res, len, seq_no;
	int		sp_gwid, sp_seq_no1, sp_block_no, sp_status, sp_code, sp_return;
	char	st[3], src[22], dest[22], o_msg[512];
	char	sp_rcode[10], sp_smcmsg_id[25], seqno[15];
	char	stat[5], status[15], buf[512], msg[512];

 	int 	sp_bodylen, sp_conlen, sp_msglen;
    int 	sp_delivrecp, sp_msg_type, sp_ifencode;

	char 	sp_seq_no[21], sp_submit_time[18], sp_do_time[18];
	char	sp_bodymsg[512], sp_content[512];


	sp_gwid = gwid;
    sp_status = 11;
	
	memset(msg, '\0', sizeof(msg));
	memset(buf, '\0', sizeof(buf));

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
	
	switch( st[0] )
	{
		case 'A':	//提交应答

			getsubparam(msg, 1, status, ':');
			getsubparam(msg, 2, seqno, ':');
			getsubparam(msg, 3, sp_smcmsg_id, ':');
		
			sp_code = atoi(status);
		
			if( sp_code ) {
				sp_status = 11;
				write_log(errlog, msg);
			} else	
				sp_status = 10;
		
			seq_no = atoi(seqno);

			sp_seq_no1 = seq_no/100;
			sp_block_no = seq_no%100;
			
			sprintf(mt_monitor, "Len:%04d  Id:8004  Status:%04d  Seq:%d", res, sp_code, seq_no);

			put_scr_mem(S_L+4, 8, NULL_STR);
			put_scr_mem(S_L+4, 8, mt_monitor);

  			sp_return=sms_update_send_queue_state(sp_gwid, sp_seq_no1, sp_block_no, sp_smcmsg_id, sp_status, sp_code, sp_rcode);
			
			#ifdef DEBUG
				printf(" seq_no = %d!\n", sp_seq_no1);
				printf(" block_no = %d!\n", sp_block_no);
				printf(" sp_smcmsg_id = %s!\n", sp_smcmsg_id);
				printf(" MO A update send res = %d!\n", sp_return);
			#endif
			
			sprintf(buf, "[%d]A:%d:%d:%d:%s:%d", sp_return, sp_gwid, sp_seq_no1, sp_block_no, sp_smcmsg_id, sp_status);

			if( sp_return!=0 )
				write_log(molog, buf);
			
			res = 1;

			break;

		case 'B':	//普通上行
	 		sp_msg_type = 7;
	    	sp_delivrecp = 0;
			sp_ifencode = 0;

			cut_str(src, countrycode);
			cut_str(dest, countrycode);

			sp_bodylen = strlen(o_msg);

			sprintf(mt_monitor, "Len:%04d  Id:0005  Status:0000  Seq:0000", res);

			put_scr_mem(S_L+4, 8, NULL_STR);
			put_scr_mem(S_L+4, 8, mt_monitor);

			sprintf(mt_monitor, "Len:%04d  Id:8005  Status:0000  Seq:0000", res);

			put_scr_mem(S_L+3, 8, NULL_STR);
			put_scr_mem(S_L+3, 8, mt_monitor);

			put_scr_mem(S_L+5, 8, NULL_STR);
			sprintf(mt_monitor, "%s ->%s : %s", src, dest, msg);

			#ifdef DEBUG
				write_log(mocon, mt_monitor);
			#endif

			put_scr_mem(S_L+5, 8, mt_monitor);
			disp_clock(S_L+5, 60);

 			sp_return=sms_save_smc_original_msg(sp_gwid, sp_msg_type, src, dest, sp_delivrecp, sp_bodylen, o_msg, msg, sp_seq_no, sp_rcode);
			
			#ifdef DEBUG
				printf(" MO B save original res = %d!\n", sp_return);
				printf(" sp_seq_no = %s!\n", sp_seq_no);
			#endif

			if( sp_return )
			{
       			sprintf(buf, "[%d]B:%d:%d:%s:%s:%s", sp_return, sp_gwid, sp_msg_type, src, dest, msg);
				write_log(molog, buf);
			}

			if( sp_return==0 )
			{
        	
				strcpy(sp_bodymsg, msg);
				sp_bodylen = strlen(sp_bodymsg);

				sp_return = sms_save_mo_msg(sp_seq_no, sp_gwid, sp_msg_type, src, dest, sp_delivrecp,  sp_bodylen, sp_bodymsg, sp_ifencode, sp_rcode);
				
				#ifdef DEBUG
					printf(" MO B save mo res = %d!\n", sp_return);
				#endif

				if( sp_return )
				{
       				sprintf(buf, "[%d]B:%d:%d:%s:%s:%s", sp_return, sp_gwid, sp_msg_type, src, dest, msg);
					write_log(molog, buf);
				}

			}
			
			res = 1;

			break;

		case 'C':	//状态报告
	 		sp_msg_type = 5;
	    	sp_delivrecp = 1;
			sp_ifencode = 1;
			
			cut_str(src, countrycode);
			cut_str(dest, countrycode);

			getsubparam(msg, 1, sp_submit_time, ':');
			getsubparam(msg, 2, sp_do_time, ':');
			getsubparam(msg, 3, status, ':');
			getsubparam(msg, 4, sp_smcmsg_id, ':');
			
			cut_hl(sp_smcmsg_id);
			msg_stat(status);
			sp_bodylen = strlen(o_msg);

			put_scr_mem(S_L+5, 8, NULL_STR);
			put_scr_mem(S_L+5, 8, msg);
			disp_clock(S_L+5, 60);

 			sp_return=sms_save_smc_original_msg(sp_gwid, sp_msg_type, src, dest, sp_delivrecp, sp_bodylen, o_msg, msg, sp_seq_no, sp_rcode);
			
			#ifdef DEBUG
				printf(" MO C save original res = %d!\n", sp_return);
				printf(" sp_seq_no = %s!\n", sp_seq_no);
			#endif

			if( sp_return )
			{
       			sprintf(buf, "[%d]C:%d:%d:%s:%s:%s", sp_return, sp_gwid, sp_msg_type, src, dest, msg);
				write_log(molog, buf);
			}

			if( sp_return==0 )
			{
         		memset(sp_content, '\0', sizeof(sp_content));

				sp_msglen=ToString(sp_content, 0, 18, strlen(sp_do_time), sp_do_time);
				sp_msglen=ToString(sp_content, sp_msglen, 19, strlen(sp_submit_time), sp_submit_time);
				sp_msglen=ToString(sp_content, sp_msglen, 15, strlen(status), status);
				sp_msglen=ToString(sp_content, sp_msglen, 24, strlen(sp_smcmsg_id), sp_smcmsg_id);

				sp_bodylen=base64encode(sp_content, sp_bodymsg, sp_msglen);
				
				sp_return=sms_save_deliver_msg(sp_seq_no, sp_gwid, sp_msg_type,sp_smcmsg_id, src, dest, sp_delivrecp, sp_bodylen, sp_bodymsg, sp_ifencode, status, sp_rcode);
				#ifdef DEBUG		
					printf(" MO C save deliver res = %d\n", sp_return);
				#endif

				if( sp_return )
				{
       				sprintf(buf, "[%d]C:%d:%d:%s:%s:%s", sp_return, sp_gwid, sp_msg_type, src, dest, msg);
					write_log(molog, buf);
				}

			}
			
			res = 1;

			break;
		
		case 'E':
			res = 1;

			#ifdef DEBUG
				printf(" st = E\n");
			#endif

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
	
	if( argc!=2 )
	{
    	printf("    Format : %s 1[2, 3, 4, ...]\n", argv[0]);
    	exit(1);
    } else {
		if( atoi(argv[1])>99 )
		{
			printf("    Format : %s 1[2, 3, 4, ...]\n", argv[0]);
			exit(1);
		}

        strcpy(gw, "GW");
        strcat(gw, argv[1]);
		sprintf(errlog, "%s_err_", gw);
		sprintf(mtlog, "%s_mt_", gw);
		sprintf(mocon, "%s_con_", gw);
		sprintf(molog, "%s_mo_", gw);
    }
	
	//getcwd(LogPath, 128);

	signal(SIGINT,SIG_IGN);
    signal(SIGHUP,SIG_IGN);
	signal(SIGQUIT,SIG_IGN);
	signal(SIGPIPE,SIG_IGN);
	signal(SIGTTOU,SIG_IGN);
	signal(SIGTTIN,SIG_IGN);
	signal(SIGTERM,SIG_IGN);

	init_sms();
	
	if( db_connect(db_user, db_passwd, db_name) )
	{
		write_log(errlog, "Db_Connect Error");
		printf(" DB_Connect Error\n");
		exit(1);	
	}


	res = bind_sms();
	if( res!=0 )
	{
    	put_scr_mem(S_L+5, 8, NULL_STR);
	    put_scr_mem(S_L+5, 8, "***Connect Short Message GateWay Fail***");
		disp_clock(S_L+5, 60);
		sprintf(buf, "Bind SMS Error Code : %d", res);
		write_log(errlog, buf);
		exit(1);
	} else {

    	put_scr_mem(S_L+5, 8, NULL_STR);
	    put_scr_mem(S_L+5, 8, "Connect Short Message GateWay Ok");
		disp_clock(S_L+5, 60);
	}

 	if( pthread_attr_init(&thread_attr) != 0) 
	{
    	fprintf(stderr, "pthread Attrb\n");
    	exit(1);
    }

  	if( pthread_attr_setdetachstate(&thread_attr, PTHREAD_CREATE_DETACHED) != 0)
 	{
	    fprintf(stderr, "pthread Attrb\n");
		exit(1);
	}


	pthread_create(&read_thread, &thread_attr, read_smc, NULL);

	for(i=0; i<Sms_Pthread; i++)
	{
		sprintf(lineid, "%d", i);
		pthread_create(&send_thread[i], &thread_attr, send_smcmsg, (void *)lineid);
		sleep(2);
	}
	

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

void *send_smcmsg(void *arg)
{
	int		yy;
	
	yy = atoi((char *)arg);
	
	send_smc[yy].gw_id = gwid;
	send_smc[yy].msg_level = priority;
	strcpy(send_smc[yy].status_list, questatus);
	send_smc[yy].retry_times = trytime;

	pthread_detach(pthread_self());
	

	for (;;)
	{
		
		if (system_exit)
		{
			sleep(3);
			break;
		}

		memset(send_smc[yy].service_id, '\0', sizeof(send_smc[yy].service_id));
		memset(send_smc[yy].fee_type, '\0', sizeof(send_smc[yy].fee_type));
		memset(send_smc[yy].fee_code, '\0', sizeof(send_smc[yy].fee_code));
		memset(send_smc[yy].fee_terminal_id, '\0', sizeof(send_smc[yy].fee_terminal_id));
		memset(send_smc[yy].msg, '\0', sizeof(send_smc[yy].msg));
		memset(send_smc[yy].src, '\0', sizeof(send_smc[yy].src));
		memset(send_smc[yy].dest, '\0', sizeof(send_smc[yy].dest));
		memset(send_smc[yy].fee_type, '\0', sizeof(send_smc[yy].fee_type));
		memset(send_smc[yy].code, '\0', sizeof(send_smc[yy].fee_type));
		
		send_smc[yy].iflen = 0;
		send_smc[yy].msglen = 0;
		send_smc[yy].mt_flag = 2;
		send_smc[yy].tp_pid = 0;
		send_smc[yy].delivery = 0;
		send_smc[yy].data_failt = 0;
		send_smc[yy].data_encode = 0;
		send_smc[yy].fee_user_type = 0;
		
		#ifdef DEBUG
			printf(" \n");
			printf(" %d scan_send_queue ...\n\n", yy);
		#endif

		send_smc[yy].sp_return = sms_scan_send_queue(
								send_smc[yy].gw_id, \
								send_smc[yy].status_list, \
								send_smc[yy].retry_times, \
								&send_smc[yy].rseq_no, \
								&send_smc[yy].block_total,\
								&send_smc[yy].block_no, \
								send_smc[yy].src, \
								send_smc[yy].dest, \
								send_smc[yy].service_id, \
								&send_smc[yy].delivery, \
								&send_smc[yy].msglen, \
								send_smc[yy].msg, \
								&send_smc[yy].ifencode, \
								send_smc[yy].fee_type, \
								send_smc[yy].code);
		
		if (send_smc[yy].sp_return!=0 && send_smc[yy].sp_return!=1 && send_smc[yy].sp_return!=9)
		{
			/* 红色 */
			printf(" ***%s数据库返回异常%s***\n", "\033[1;31m", "\033[0;00m");

			system_exit = 1;
			write_log(errlog, "SMS_SCAN_SEND_QUEUE ERROR");
			sleep(10);
		}


		if (send_smc[yy].sp_return==0)
		{
			db_error = 0;
		
			#ifdef DEBUG

			printf(" ***%s原始数据%s***\n", "\033[1;36m", "\033[0;00m");
			printf(" scan sp_return = %d!\n", send_smc[yy].sp_return);
			printf(" rseq_no = %d!\n", send_smc[yy].rseq_no);
			printf(" block_total = %d!\n", send_smc[yy].block_total);
			printf(" block_no = %d!\n", send_smc[yy].block_no);
			printf(" src = %s!\n", send_smc[yy].src);
			printf(" dest = %s!\n",send_smc[yy].dest);
			printf(" delivery = %d!\n", send_smc[yy].delivery);
			printf(" msglen = %d!\n", send_smc[yy].msglen);
			printf(" msg = %s!\n", send_smc[yy].msg);
			printf(" ifencode = %d!\n", send_smc[yy].ifencode);
			printf(" fee_type = %s!\n", send_smc[yy].fee_type);
			
			#endif
		}

		if (send_smc[yy].sp_return==9)
		{
			db_error = 0;

			//put_scr_mem(S_L+5, 60, NULL_STR);
			//disp_clock(S_L+5, 60);

			/* 黄色 */
			printf(" ***%s没有数据 delay 3%s***\n","\033[1;33m","\033[0;00m");
			usleep(500000);
			continue;
		}
		
		if (send_smc[yy].sp_return==1)
		{
			db_error++;

			put_scr_mem(S_L+5, 8, NULL_STR);
			put_scr_mem(S_L+5, 8, "Database Is Abnormity");
			disp_clock(S_L+5, 60);
			
			/* 红色 */
			printf(" ***%s数据库返回异常%s***\n", "\033[1;31m", "\033[0;00m");

			if( db_error>10 )
			{
				system_exit = 1;
				write_log(errlog, "SMS_SCAN_SEND_QUEUE RETUEN 1 OVER 10 TIMES");
			}	
			sleep(10);
			continue;
		}

		if (send_smc[yy].sp_return==0)
		{
			cutsp(send_smc[yy].src);
			cutsp(send_smc[yy].dest);
			cutsp(send_smc[yy].msg);

			cut_str(send_smc[yy].dest, countrycode);

			send_smc[yy].sequ_no = send_smc[yy].rseq_no*100+send_smc[yy].block_no;
			
			if (strlen(send_smc[yy].msg)!=send_smc[yy].msglen)
			{
				#ifdef DEBUG
				printf(" ***%MsgLen Error%s***\n", "\033[1;33m","\033[0;00m"); 
				printf(" msglen = %d!\n", send_smc[yy].msglen);
				printf(" msg_len = %d!\n", strlen(send_smc[yy].msg));
				#endif
				continue;
			}
			

			if (send_smc[yy].ifencode)
				send_smc[yy].iflen = base64decode(send_smc[yy].msg, send_smc[yy].ifmsg, send_smc[yy].msglen);
			else
				send_smc[yy].iflen = send_smc[yy].msglen;
			
			/* 业务类型 */
		/*
			if (!FindString(send_smc[yy].ifmsg, send_smc[yy].iflen, send_smc[yy].service_id, 6))
				strcpy(send_smc[yy].service_id, "9999");
		*/

			/* 计费用户类型 */
			if (!FindString(send_smc[yy].ifmsg, send_smc[yy].iflen, send_smc[yy].user_type, 7))
			{
				send_smc[yy].user_type[0] = 0;
				send_smc[yy].user_type[1] = 0;
			}

			/* 资费类别 */
			if (send_smc[yy].fee_type[0]!='0')
				strcpy(send_smc[yy].fee_type, "02");
			
			/* 费率 */
			if (!FindString(send_smc[yy].ifmsg, send_smc[yy].iflen, send_smc[yy].fee_code, 9))
				strcpy(send_smc[yy].fee_code, "000010");
			
			/* 被计费号码 */
			if (!FindString(send_smc[yy].ifmsg, send_smc[yy].iflen, send_smc[yy].fee_terminal_id, 10))
				send_smc[yy].fee_terminal_id[0] = 0;

			/* 数据类型 */
			if (!FindString(send_smc[yy].ifmsg, send_smc[yy].iflen, send_smc[yy].w_type, 12))
			{
				send_smc[yy].w_type[0] = 0;
				send_smc[yy].w_type[1] = 0;
			}

			/* 数据编码 */	
			if (!FindString(send_smc[yy].ifmsg, send_smc[yy].iflen, send_smc[yy].fmt, 13))
			{
				send_smc[yy].fmt[0] = 2;
				send_smc[yy].fmt[1] = 0;
			}
			
			/* 保留时间 */
			if (!FindString(send_smc[yy].ifmsg, send_smc[yy].iflen, send_smc[yy].v_time, 16))
				strcpy(send_smc[yy].v_time, "00");

			/* 发送时间 */
			if (!FindString(send_smc[yy].ifmsg, send_smc[yy].iflen, send_smc[yy].a_time, 17))
				strcpy(send_smc[yy].a_time, "00");
			
			/* 手机类型 */
			if (!FindString(send_smc[yy].ifmsg, send_smc[yy].iflen,  send_smc[yy].mobile, 23))
				send_smc[yy].mobile[0] = 0;

			/* 手机型号 */
			if (!FindString(send_smc[yy].ifmsg, send_smc[yy].iflen,  send_smc[yy].mobile_model, 26))
				strcpy(send_smc[yy].mobile_model, "0000");

			/* 短信息类型  */
			if (!FindString(send_smc[yy].ifmsg, send_smc[yy].iflen,  send_smc[yy].mo_flag, 27))
				send_smc[yy].mo_flag[0] = 2;

			/* 短信内容 */
			send_smc[yy].msg_length = FindString(send_smc[yy].ifmsg, send_smc[yy].iflen, send_smc[yy].msg_content, 20);

			if (send_smc[yy].msg_length==0)
			{
				write_log(errlog, "The msg_length=0");
				continue;
			}

			memcpy(send_smc[yy].msg_contt, send_smc[yy].msg_content, send_smc[yy].msg_length);

			cut_time(send_smc[yy].v_time);
			cut_time(send_smc[yy].a_time);
			cutsp(send_smc[yy].user_type);
			cutsp(send_smc[yy].w_type);
			cutsp(send_smc[yy].fmt);
			cutsp(send_smc[yy].mobile);
			cutsp(send_smc[yy].mo_flag);

			send_smc[yy].fee_user_type = (unsigned char)send_smc[yy].user_type[0];
			send_smc[yy].data_type = (unsigned char)send_smc[yy].w_type[0];
			send_smc[yy].data_encode = (unsigned char)send_smc[yy].fmt[0];
			send_smc[yy].mobile_vendor = (unsigned char)send_smc[yy].mobile[0];
			send_smc[yy].mt_flag = (unsigned char)send_smc[yy].mo_flag[0];

			switch (send_smc[yy].data_type)
			{
				case 0:	//文本

					#ifdef DEBUG
					printf(" content[%d] = %s!\n", send_smc[yy].msg_length, send_smc[yy].msg_content);
					#endif
				  	
					memset(send_smc[yy].mtbuf, 0, sizeof(send_smc[yy].mtbuf)); 
					sprintf(send_smc[yy].mtbuf, "%s: %s",  send_smc[yy].dest, send_smc[yy].msg_content);
					#ifdef DEBUG
		 				write_log(mtlog, send_smc[yy].mtbuf);
					#endif

					put_scr_mem(S_L+5, 8, NULL_STR);
					put_scr_mem(S_L+5, 8, send_smc[yy].mtbuf);
				  	disp_clock(S_L+5, 60);

					send_smc[yy].tp_udhi = 0;
					switch (send_smc[yy].data_encode)
					{
						case 0: //默认字母
						case 1:	//英文文本
							send_smc[yy].msg_fmt = 0;
							break;

						case 2:	//GBK文本
							send_smc[yy].msg_fmt = 8;
							send_smc[yy].msg_length = GBK_UNI(send_smc[yy].msg_content, send_smc[yy].msg_length);
							break;

						case 3: //BIG5文本
							send_smc[yy].msg_fmt = 8;
							send_smc[yy].msg_length = BIG5_UNI(send_smc[yy].msg_content, send_smc[yy].msg_length);
							break;
							
						case 4: //其他UCS2文本
							send_smc[yy].msg_fmt = 8;
							break;

						default:
							send_smc[yy].msg_fmt = 8;
							send_smc[yy].msg_length = GBK_UNI(send_smc[yy].msg_content, send_smc[yy].msg_length);
							break;

					}
					break;

				case 1:	//OTA
					send_smc[yy].data_failt = 1;
					break;

				case 2: //image logo

					send_smc[yy].tp_udhi = sms_udhi;
					send_smc[yy].msg_fmt = sms_fmt;

					switch( send_smc[yy].mobile_vendor )
					{
						case 0: //reserved
							send_smc[yy].data_failt = 1;
							break;

						case 1: //nokia
							switch (send_smc[yy].data_encode)
							{
								case 65: //标准待机图 72*14
									if( send_smc[yy].block_total==1 )
									{
										if( Flag_Protocol==2 )
											sprintf(send_smc[yy].msg_head, "0605041582000064F000");
										if( Flag_Protocol==3 )
											sprintf(send_smc[yy].msg_head, "0605041582000064F010");
											
										send_smc[yy].binary_len = str2binary(send_smc[yy].msg_head, send_smc[yy].binary_str, strlen(send_smc[yy].msg_head));
										memcpy(send_smc[yy].msg_content, send_smc[yy].binary_str, send_smc[yy].binary_len);
										memcpy(send_smc[yy].msg_content+send_smc[yy].binary_len, send_smc[yy].msg_contt, send_smc[yy].msg_length);

										send_smc[yy].msg_length += send_smc[yy].binary_len;

									} else {
										
										if (send_smc[yy].block_no==1)
										{
											if( Flag_Protocol==2 )
												sprintf(send_smc[yy].msg_head, "0B050415820000000301%02d%02d3064F0000A", send_smc[yy].block_total, send_smc[yy].block_no);
											if( Flag_Protocol==3 )
												sprintf(send_smc[yy].msg_head, "0B050415820000000301%02d%02d3064F0100A", send_smc[yy].block_total, send_smc[yy].block_no);
											
										}else
											sprintf(send_smc[yy].msg_head, "0B050415820000000301%02d%02d", send_smc[yy].block_total, send_smc[yy].block_no);
											
										send_smc[yy].binary_len = str2binary(send_smc[yy].msg_head, send_smc[yy].binary_str, strlen(send_smc[yy].msg_head));
										memcpy(send_smc[yy].msg_content, send_smc[yy].binary_str, send_smc[yy].binary_len);
										memcpy(send_smc[yy].msg_content+send_smc[yy].binary_len, send_smc[yy].msg_contt, send_smc[yy].msg_length);

										send_smc[yy].msg_length += send_smc[yy].binary_len;
									}

									break;

								case 66: //大待机图 72*21
									if( send_smc[yy].block_total==1 )
									{
										sprintf(send_smc[yy].msg_head, "0605041582000064F000");
										send_smc[yy].binary_len = str2binary(send_smc[yy].msg_head, send_smc[yy].binary_str, strlen(send_smc[yy].msg_head));
										memcpy(send_smc[yy].msg_content, send_smc[yy].binary_str, send_smc[yy].binary_len);
										memcpy(send_smc[yy].msg_content+send_smc[yy].binary_len, send_smc[yy].msg_contt, send_smc[yy].msg_length);

										send_smc[yy].msg_length += send_smc[yy].binary_len;

									} else {

										if (send_smc[yy].block_no==1)
											sprintf(send_smc[yy].msg_head, "0B050415820000000301%02d%02d3064F0000A", send_smc[yy].block_total, send_smc[yy].block_no);
										else
											sprintf(send_smc[yy].msg_head, "0B050415820000000301%02d%02d", send_smc[yy].block_total, send_smc[yy].block_no);


										send_smc[yy].binary_len = str2binary(send_smc[yy].msg_head, send_smc[yy].binary_str, strlen(send_smc[yy].msg_head));
										memcpy(send_smc[yy].msg_content, send_smc[yy].binary_str, send_smc[yy].binary_len);
										memcpy(send_smc[yy].msg_content+send_smc[yy].binary_len, send_smc[yy].msg_contt, send_smc[yy].msg_length);

										send_smc[yy].msg_length += send_smc[yy].binary_len;
									}
									break;

								case 67: //分组图标 72*14
									if( send_smc[yy].block_total==1 )
									{
										sprintf(send_smc[yy].msg_head, "06050415830000");
										send_smc[yy].binary_len = str2binary(send_smc[yy].msg_head, send_smc[yy].binary_str, strlen(send_smc[yy].msg_head));
										memcpy(send_smc[yy].msg_content, send_smc[yy].binary_str, send_smc[yy].binary_len);
										memcpy(send_smc[yy].msg_content+send_smc[yy].binary_len, send_smc[yy].msg_contt, send_smc[yy].msg_length);

										send_smc[yy].msg_length += send_smc[yy].binary_len;

									} else {

										sprintf(send_smc[yy].msg_head, "0B050415830000000301%02d%02d", send_smc[yy].block_total, send_smc[yy].block_no);
										send_smc[yy].binary_len = str2binary(send_smc[yy].msg_head, send_smc[yy].binary_str, strlen(send_smc[yy].msg_head));
										memcpy(send_smc[yy].msg_content, send_smc[yy].binary_str, send_smc[yy].binary_len);
										memcpy(send_smc[yy].msg_content+send_smc[yy].binary_len, send_smc[yy].msg_contt, send_smc[yy].msg_length);

										send_smc[yy].msg_length += send_smc[yy].binary_len;
									}
									break;

								case 68: //手机屏保 72*28
									if (send_smc[yy].block_no==1)
									{
										sprintf(send_smc[yy].msg_head, "0B0504158A0000000301%02d%02d3000000002010000481C01", send_smc[yy].block_total, send_smc[yy].block_no);
										send_smc[yy].binary_len = str2binary(send_smc[yy].msg_head, send_smc[yy].binary_str, strlen(send_smc[yy].msg_head));
										memcpy(send_smc[yy].msg_content, send_smc[yy].binary_str, send_smc[yy].binary_len);
										memcpy(send_smc[yy].msg_content+send_smc[yy].binary_len, send_smc[yy].msg_contt, send_smc[yy].msg_length);

									} else {
										
										sprintf(send_smc[yy].msg_head, "0B0504158A0000000301%02d%02d", send_smc[yy].block_total, send_smc[yy].block_no);
										send_smc[yy].binary_len = str2binary(send_smc[yy].msg_head, send_smc[yy].binary_str, strlen(send_smc[yy].msg_head));
										memcpy(send_smc[yy].msg_content, send_smc[yy].binary_str, send_smc[yy].binary_len);
										memcpy(send_smc[yy].msg_content+send_smc[yy].binary_len, send_smc[yy].msg_contt, send_smc[yy].msg_length);

										}

									send_smc[yy].msg_length += send_smc[yy].binary_len;
									break;

								default:
									send_smc[yy].data_failt = 1;
									break;

							}
							break;

						case 2: //motorola
						case 3: //ericsson
						case 4: //sumsung
						case 5: //sony
						case 6: //siemens
						case 7: //alcatel
						case 8: //panasonic
						default:
							send_smc[yy].data_failt = 1;
							break;

					}
					break;

				case 3: //ringtone

					send_smc[yy].tp_udhi = sms_udhi;
					send_smc[yy].msg_fmt = sms_fmt;

					switch( send_smc[yy].mobile_vendor )
					{
						case 0: //reserved
							send_smc[yy].data_failt = 1;
							break;

						case 1: //nokia
							if( send_smc[yy].block_total==1 )
							{
								sprintf(send_smc[yy].msg_head, "06050415810000");
								send_smc[yy].binary_len = str2binary(send_smc[yy].msg_head, send_smc[yy].binary_str, strlen(send_smc[yy].msg_head));
								memcpy(send_smc[yy].msg_content, send_smc[yy].binary_str, send_smc[yy].binary_len);
								memcpy(send_smc[yy].msg_content+send_smc[yy].binary_len, send_smc[yy].msg_contt, send_smc[yy].msg_length);

								send_smc[yy].msg_length += send_smc[yy].binary_len;

							} else {

								sprintf(send_smc[yy].msg_head, "0B050415810000000301%02d%02d", send_smc[yy].block_total, send_smc[yy].block_no);
								send_smc[yy].binary_len = str2binary(send_smc[yy].msg_head, send_smc[yy].binary_str, strlen(send_smc[yy].msg_head));
								memcpy(send_smc[yy].msg_content, send_smc[yy].binary_str, send_smc[yy].binary_len);
								memcpy(send_smc[yy].msg_content+send_smc[yy].binary_len, send_smc[yy].msg_contt, send_smc[yy].msg_length);

								send_smc[yy].msg_length += send_smc[yy].binary_len;
							}
							break;

						case 2: //motorola
						case 3: //ericsson
						case 4: //sumsung
						case 5: //sony
						case 6: //siemens
						case 7: //alcatel
						case 8: //panasonic
						default:
							send_smc[yy].data_failt = 1;
							break;
					}
					break;

				case 4: //other binary string
					send_smc[yy].tp_udhi = 0;
					send_smc[yy].msg_fmt = 0;
					break;

				default:
					send_smc[yy].data_failt = 1;
					break;

			}
			
			/* 在目标号码前加国家代码 */
			if (strcmp(countrycode, "00")!=0)
				add_str(send_smc[yy].dest, countrycode);
		
		#ifdef DEBUG
			printf(" ***%s最终数据%s***\n", "\033[1;36m", "\033[0;00m");
			printf(" seq_no = %d!\n", send_smc[yy].sequ_no);
			printf(" src = %s!\n", send_smc[yy].src);
			printf(" srcid = %s!\n", srcid);
			printf(" dest = %s!\n",send_smc[yy].dest);
			printf(" msg_level = %d!\n", send_smc[yy].msg_level);
			printf(" delivery = %d!\n", send_smc[yy].delivery);
			printf(" service_id = %s!\n", send_smc[yy].service_id);
			printf(" msg_length = %d!\n", send_smc[yy].msg_length);
			printf(" msg_fmt = %d!\n", send_smc[yy].msg_fmt);
			printf(" v_time = %s!\n", send_smc[yy].v_time);
			printf(" a_time = %s!\n", send_smc[yy].a_time);
			printf(" fee_user_type = %d!\n", send_smc[yy].fee_user_type);
			printf(" corpid = %s!\n", corpid);
			printf(" tp_pid = %d!\n", send_smc[yy].tp_pid);
			printf(" tp_udhi = %d!\n", send_smc[yy].tp_udhi);
			printf(" fee_user_type = %d!\n", send_smc[yy].fee_user_type);
            printf(" fee_terminal_id = %s!\n", send_smc[yy].fee_terminal_id);
 			printf(" fee_type = %s!\n", send_smc[yy].fee_type);
            printf(" fee_code = %s!\n", send_smc[yy].fee_code);
			printf(" mt_flag = %d!\n", send_smc[yy].mt_flag);
		#endif

		}
		
		if (send_smc[yy].data_failt)
		{
			write_log(errlog, "The Data Is Failt");
			continue;
		}

		switch (Flag_Protocol) 
		{
			case 1: //smpp
				send_smc[yy].res = smpp_submit(
								  Sock_Fd,
								  send_smc[yy].sequ_no,
								  send_smc[yy].delivery,
								  send_smc[yy].service_id,
 								  srcid,	
 								  send_smc[yy].dest,
								  send_smc[yy].tp_udhi,			
								  send_smc[yy].tp_pid,
								  send_smc[yy].msg_level,
								  send_smc[yy].v_time,
								  send_smc[yy].a_time,
								  send_smc[yy].msg_fmt, 		
								  send_smc[yy].msg_length, 	
								  send_smc[yy].msg_content);
				break;

			case 2: //cmpp

				if( send_smc[yy].delivery>1 )
					send_smc[yy].delivery = 1;
				else
					send_smc[yy].delivery = 0;
					
				switch (send_smc[yy].fee_user_type)
				{
					case 0:	//for dest
					case 1:	//for src
					case 2:	//for sp
						memset(send_smc[yy].fee_terminal_id, '\0', sizeof(send_smc[yy].fee_terminal_id));
						break;

					case 3:	//for chargenumber
						if( strlen(send_smc[yy].fee_terminal_id)<11 )
						{
							send_smc[yy].fee_user_type = 0;
							memset(send_smc[yy].fee_terminal_id, '\0', sizeof(send_smc[yy].fee_terminal_id));
						} else 
							add_str(send_smc[yy].fee_terminal_id, countrycode);
						break;

					default: //for dest	
						send_smc[yy].fee_user_type = 0;
						memset(send_smc[yy].fee_terminal_id, '\0', sizeof(send_smc[yy].fee_terminal_id));
						break;

				}

				switch( atoi(send_smc[yy].fee_type) )
				{
					case 1:
						strcpy(send_smc[yy].fee_code, "000000");
						break;

					case 2:
						if( atoi(send_smc[yy].fee_code)==0 )
							strcpy(send_smc[yy].fee_code, "000010");
						break;

					case 3:
						if( atoi(send_smc[yy].fee_code)==0 )
							strcpy(send_smc[yy].fee_code, "050000");
						break;

					case 4:
						if( atoi(send_smc[yy].fee_code)==0 )
							strcpy(send_smc[yy].fee_code, "050000");
						break;

					case 5:
						strcpy(send_smc[yy].fee_code, "000000");
						break;

					default:
						strcpy(send_smc[yy].fee_type, "02");
						strcpy(send_smc[yy].fee_code, "000010");
						send_smc[yy].fee_user_type = 0;
						break;
				}


				cutsp(send_smc[yy].fee_code);
				send_smc[yy].fee = atoi(send_smc[yy].fee_code);
				sprintf(send_smc[yy].fee_code, "%06d", send_smc[yy].fee);

				strcpy(send_smc[yy].src_mobile, srcid);

				if( send_smc[yy].fee_user_type==1 )
				{
					/*
					if( strlen(send_smc[yy].src)<11 )
						send_smc[yy].fee_user_type = 0;
					else {
						strcat(send_smc[yy].src_mobile, "86");
						strcat(send_smc[yy].src_mobile, send_smc[yy].src);
					}
					*/

					send_smc[yy].fee_user_type = 3;

					if( strlen(send_smc[yy].src)>10 )
					{
						strcat(send_smc[yy].src_mobile, "86");
						strcat(send_smc[yy].src_mobile, send_smc[yy].src);
						strcpy(send_smc[yy].fee_terminal_id, "86");
						strcat(send_smc[yy].fee_terminal_id, send_smc[yy].src);
					}
				}

				send_smc[yy].res = cmpp_submit(
								  Sock_Fd,
								  send_smc[yy].sequ_no,
 								  send_smc[yy].delivery, 
 								  send_smc[yy].msg_level,   
 								  send_smc[yy].service_id,  
 								  send_smc[yy].fee_user_type, 	
 								  send_smc[yy].fee_terminal_id,
								  send_smc[yy].tp_pid,
 								  send_smc[yy].tp_udhi,	
 								  send_smc[yy].msg_fmt,
 								  corpid,   
 								  send_smc[yy].fee_type,    
 								  send_smc[yy].fee_code,   
								  send_smc[yy].v_time,
								  send_smc[yy].a_time,
 								  send_smc[yy].src_mobile,      
 								  send_smc[yy].dest,     
 								  send_smc[yy].msg_length,   	
 								  send_smc[yy].msg_content);
				break;

			case 3: //sgip
				
				if (send_smc[yy].delivery)
					send_smc[yy].delivery = 1;
				else
					send_smc[yy].delivery = 2;

				if( send_smc[yy].mt_flag>3 )
					send_smc[yy].mt_flag = 2;

				/* 计费用户类型 确定收费号码 */
				switch (send_smc[yy].fee_user_type)
				{
					case 0:	//for dest
						memset(send_smc[yy].fee_terminal_id, '\0', sizeof(send_smc[yy].fee_terminal_id));
						break;

					case 1:	//for src
						if( strlen(send_smc[yy].src)<11 )
							memset(send_smc[yy].fee_terminal_id, '\0', sizeof(send_smc[yy].fee_terminal_id));
						else {
							strcpy(send_smc[yy].fee_terminal_id, "86");
							strcat(send_smc[yy].fee_terminal_id, send_smc[yy].src);
						}

						break;

					case 2:	//for sp
						strcpy(send_smc[yy].fee_terminal_id, "000000000000000000000");
						break;

					case 3:	//for chargenumber
						if( strlen(send_smc[yy].fee_terminal_id)<11 )
							memset(send_smc[yy].fee_terminal_id, '\0', sizeof(send_smc[yy].fee_terminal_id));
						else
							add_str(send_smc[yy].fee_terminal_id, countrycode);
						break;

					default: //for dest	
						memset(send_smc[yy].fee_terminal_id, '\0', sizeof(send_smc[yy].fee_terminal_id));
						break;

				}

				cutsp(send_smc[yy].fee_type);
				send_smc[yy].sgip_fee_type = atoi(send_smc[yy].fee_type);
				
				switch( send_smc[yy].sgip_fee_type )
				{
					case 0:
						strcpy(send_smc[yy].fee_code, "000000");
						break;

					case 1: //免费
						strcpy(send_smc[yy].fee_code, "000000");
						break;

					case 2: //按条计信息费
						if( atoi(send_smc[yy].fee_code)==0 )
							strcpy(send_smc[yy].fee_code, "000010");
						break;

					case 3: //按包月收取信息费
						send_smc[yy].sgip_fee_type = 3;
						send_smc[yy].mt_flag = 3;
						if( atoi(send_smc[yy].fee_code)==0 )
							strcpy(send_smc[yy].fee_code, "050000");
						break;

					case 4: //信息费封顶
						send_smc[yy].sgip_fee_type = 3;
						send_smc[yy].mt_flag = 3;
						if( atoi(send_smc[yy].fee_code)==0 )
							strcpy(send_smc[yy].fee_code, "050000");
						break;

					case 5: //sp收费
						send_smc[yy].sgip_fee_type = 4;
						strcpy(send_smc[yy].fee_terminal_id, "000000000000000000000");
						strcpy(send_smc[yy].fee_code, "000000");
						break;

					default:
						send_smc[yy].sgip_fee_type = 2;
						if( atoi(send_smc[yy].fee_code)==0 )
							strcpy(send_smc[yy].fee_code, "000010");
						break;

				}

				cutsp(send_smc[yy].fee_code);
				send_smc[yy].fee = atoi(send_smc[yy].fee_code);
				sprintf(send_smc[yy].fee_code, "%06d", send_smc[yy].fee);
				
				strcpy(send_smc[yy].givenvalue, "000000");

				send_smc[yy].res = sgip_submit(
								  Sock_Fd,
								  send_smc[yy].sequ_no,
								  sourceid,
								  srcid,
								  send_smc[yy].fee_terminal_id,
								  send_smc[yy].dest, 
								  corpid,     
								  send_smc[yy].service_id,	
								  send_smc[yy].sgip_fee_type, 
								  send_smc[yy].fee_code, 
								  send_smc[yy].givenvalue,
								  send_smc[yy].mt_flag,
								  send_smc[yy].msg_level,
								  send_smc[yy].v_time,
								  send_smc[yy].a_time,
								  send_smc[yy].delivery,
								  send_smc[yy].tp_pid,
								  send_smc[yy].tp_udhi,
								  send_smc[yy].msg_fmt,
								  send_smc[yy].msg_length,
								  send_smc[yy].msg_content);
				break;
			
			case 4:	 //smgp

				if( send_smc[yy].delivery>1 )
					send_smc[yy].delivery = 1;
				else
					send_smc[yy].delivery = 0;

				cutsp(send_smc[yy].fee_type);
				send_smc[yy].fee = atoi(send_smc[yy].fee_type);

				switch( send_smc[yy].fee )
				{
					case 1: //免费
						strcpy(send_smc[yy].fee_type, "00");
						strcpy(send_smc[yy].fee_code, "000000");
						strcpy(send_smc[yy].fixed_fee, "000000");
						break;
						
					case 2: //按条收费
						strcpy(send_smc[yy].fee_type, "01");
						strcpy(send_smc[yy].fixed_fee, "000000");
						break;

					case 3: //包月
						strcpy(send_smc[yy].fee_type, "02");
						strcpy(send_smc[yy].fee_code, "000000");
						break;

					case 4: //封顶
						strcpy(send_smc[yy].fee_type, "03");
						break;
					
					defualt: //保留
						strcpy(send_smc[yy].fee_type, "01");
						strcpy(send_smc[yy].fixed_fee, "000000");
						break;
				}

				if (strcmp(countrycode, "00")!=0)
				{
					if( strlen(send_smc[yy].fee_terminal_id)==0 )
						strcpy(send_smc[yy].fee_terminal_id, send_smc[yy].dest);
					else
 						add_str(send_smc[yy].fee_terminal_id, countrycode);
				}

				if( strncmp(send_smc[yy].src, srcid, strlen(srcid))==0 )
					strcpy(send_smc[yy].src_mobile, send_smc[yy].src);
				else {
					strcpy(send_smc[yy].src_mobile, srcid);
					strcat(send_smc[yy].src_mobile, send_smc[yy].src);
				}
				
				if( send_smc[yy].mt_flag>7 )
					send_smc[yy].mt_flag = 1;

				send_smc[yy].res = smgp_submit(
								  Sock_Fd,
								  send_smc[yy].sequ_no,
 								  send_smc[yy].mt_flag, 	
 								  send_smc[yy].delivery, 
 								  send_smc[yy].msg_level,   
 								  send_smc[yy].service_id,  
 								  send_smc[yy].fee_type,    
 								  send_smc[yy].fee_code,   
 								  send_smc[yy].fixed_fee,   
 								  send_smc[yy].msg_fmt,
								  send_smc[yy].v_time,
								  send_smc[yy].a_time,
 								  send_smc[yy].src_mobile,      
 								  send_smc[yy].fee_terminal_id,
 								  send_smc[yy].dest,     
 								  send_smc[yy].msg_length,   	
 								  send_smc[yy].msg_content);
				break;

				
			default:
				send_smc[yy].res = -1;
				break;

		}
		
		#ifdef DEBUG
			printf("\n");
			printf(" submit res = %d!\n", send_smc[yy].res);
		#endif

		if (send_smc[yy].res>0)
		{

			sprintf(mt_monitor, "Len:%04d  Id:0004  Status:0000  Seq:%d",send_smc[yy].msg_length, send_smc[yy].sequ_no);

			put_scr_mem(S_L+3, 8, NULL_STR);
			put_scr_mem(S_L+3, 8, mt_monitor);
			put_scr_mem(S_L+4, 8, NULL_STR);
			put_scr_mem(S_L+4, 8, "............................Waiting ......");
			
		}

		if (send_smc[yy].res<0 || system_exit>0)
		{
			system_exit = 1;
			break;
		}
		
		usleep(10);
	}
	
	system_exit = 1;

	pthread_exit(0);
	return NULL;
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

