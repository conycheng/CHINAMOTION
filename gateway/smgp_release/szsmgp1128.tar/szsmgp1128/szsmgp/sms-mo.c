/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

/*****************************************************************
 *	SMS-MO.C 	Create By Jeb		2002.05
 *
 *
 *
 *****************************************************************/
#include <sys/socket.h>
#include <sys/wait.h>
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

#define Max_Thread 10
#define NULL_STR	"                                                                                "

static int system_exit, db_error;
static int Sock_Fd, Flag_Protocol, Sms_Pthread, S_L;
static int serport,version, qrytime, trytime, gwid, priority, timeout;
static char protocol[10], logname[20], logpass[20], alias[50];
static char corpid[10], serip[20], questatus[32], mt_scrmem[10], MT_M;
static char srcid[15], gw[10], userid[40], countrycode[10], source_id[15];
static char db_user[32], db_passwd[32], db_name[32];
static char mo_monitor[256];

unsigned long long sourceid;

extern char LogPath[128];
extern char errlog[128];
extern char molog[128];
extern char mocon[128];

pthread_attr_t thread_attr;
pthread_t read_thread[Max_Thread];
pthread_t qry_thread;


void 	init_sms();
int		bind_sms();
void 	daemoninit();
void 	sig_child();
int		read_sgip();
void 	sock_timeout();
int		sgip_server(int port);
void 	disp_clock(int row, int col);
void 	write_log(char *strname, char *str);
int 	connect_sock(char *ServerIp, int ServerPort);
extern unsigned long long str_sum(char* const str);

void 	*read_smc(void *arg);
void 	*qry_smc(void *arg);

struct RecvSmcData
{
	int		res, len, seq_no;
	int		sp_gwid, sp_seq_no1, sp_block_no, sp_status, sp_code, sp_return;
	char	st[3], src[22], dest[22], o_msg[512];
	char	sp_rcode[10], sp_smcmsg_id[25], seqno[15];
	char	stat[5], status[15], buf[512];

 	int 	sp_bodylen, sp_conlen, sp_msglen;
    int 	sp_delivrecp, sp_msg_type, sp_ifencode;

	char 	sp_seq_no[21], sp_submit_time[18], sp_do_time[18];
	char	sp_bodymsg[512], sp_content[512], msg[512];

} recv_smc[Max_Thread];
 
void disp_clock(int row, int col)
{
    static time_t clock;
	static struct tm *tptr;

	time(&clock);
	tptr = localtime(&clock);
	sprintf(mo_monitor, "--->%02d-%02d %02d:%02d:%02d ", tptr->tm_mon+1, tptr->tm_mday,tptr->tm_hour, tptr->tm_min, tptr->tm_sec);

	put_scr_mem(row, col, mo_monitor);
}

void sig_child() 
{ 
	signal(SIGCHLD, sig_child);
	while (waitpid(-1, NULL, WNOHANG) > 0) 
	;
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
    	printf(" printf log file error\n");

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
	
	initsms=0;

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

	sourceid = str_sum(source_id);
	MT_M = mt_scrmem[0];
	
	if( trytime>10 )
	    trytime = 3;

	if( priority>9 )
		priority = 3;
	
	if( Sms_Pthread>2 )
		Sms_Pthread = 2;
		
	#ifdef DEBUG
	printf(" alias = %s!\n", alias);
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
	printf(" sourceid = %llu--\n", sourceid);
	printf(" countrycode = %s!\n", countrycode);
	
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

	put_scr_mem(S_L, 20,"*** Short Message GateWay(MO) Monitor ***");
	sprintf(mo_monitor, "GateWay:%s  Ip:%s  Port:%d", alias, serip, serport);
	
	pos = 40-strlen(mo_monitor)/2;

	put_scr_mem(S_L+1, pos, mo_monitor);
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
	int		res, len0, bind_flag, system_type, version;

	res = -1;
	system_type = 0;

  	Sock_Fd=connect_sock(serip, serport);

	if( Sock_Fd<0 )
		return Sock_Fd;

	switch( Flag_Protocol )
	{
		case 1:   //smpp
			bind_flag = 1;
			res =  smpp_bind(Sock_Fd, logname, logpass, bind_flag, system_type, version);
			break;

		case 2:   //cmpp
			len0 = 9;
			res = cmpp_bind(Sock_Fd, logname, logpass, version, len0);
			break;

		case 4:	  //smgp
			bind_flag = 1;
			len0 = 7;
			res =  smpp_bind(Sock_Fd, logname, logpass, bind_flag, version, len0);
			break;

		default:
			res = -1;
			break;

	}

	return res;

}

void daemoninit()
{

	if (setsid() == -1)
		exit(1);

	chdir("/");
 	umask(0);
  	
	return;
}

int sgip_server(int port)
{
	int		n, res, len, sock_id, new_process;
  	struct sockaddr_in 	address, cli_addr;

	n = 1;
	len = sizeof(struct sockaddr_in);

  	if( (sock_id=socket(AF_INET, SOCK_STREAM, 0))<0 )
		return -1;

  	memset((char *) &address, 0, len);
  	address.sin_family = AF_INET;
  	address.sin_port = htons(port);
  	address.sin_addr.s_addr = htonl(INADDR_ANY);

  	if( setsockopt(sock_id, SOL_SOCKET, SO_REUSEADDR, &n, sizeof(n))<0 )
	{
		close(sock_id);
		return -1;
	}

    if( bind(sock_id, (struct sockaddr *)&address, len)<0 )
	{
		close(sock_id);
		return -1;
	}
	
	if( listen(sock_id, 5)<0 )
	{
		close(sock_id);
		return -1;
	}

	for(;;)
	{

		if( (Sock_Fd=accept(sock_id, (struct sockaddr *)&cli_addr, &len))<0 )
			continue;
		
      	new_process = fork();

      	if( new_process<0 ) 
		{
        	close(Sock_Fd);
			continue;
		}

        if( new_process==0 ) 
		{
			close(sock_id);

			if( db_connect(db_user, db_passwd, db_name) )
			{
				write_log(errlog, "Db_Connect Error");
				printf(" DB_Connect Error\n");
				exit(1);
			}

			res = read_sgip();

			#ifdef DEBUG
				printf(" read_sgip res = %d!\n", res);
			#endif
			
			db_disconnect();

			system_exit = 1;

			shutdown(Sock_Fd, 2);
			exit(1);
		}

	}

}


int read_sgip()
{
	int		i, n, res;
	int		login_type, report_type, state, error_code, bind_flag;
	int		msg_len, cmd_id, seq_no, fmt_id, sms_len;

	char	smgname[21], smgpass[21];
	char	msglen[5], cmdid[5], seqno[5];
	
	char 	str[21], tt[5], stat[10], err[5], buf[128], tmp[64];
	char 	src[21], dest[21], msg[512], content[512], sm_buf[512];

	int 	sp_bodylen, sp_conlen, sp_msglen;
	int 	sp_gwid, sp_return, sp_delivrecp, sp_msg_type, sp_ifencode;
	char 	sp_bodymsg[512], sp_content[512], sp_seq_no[21], sp_rcode[10];
	char 	sp_msg[512], sp_smcmsg_id[25];
	char	sgip_monitor[256];	
	
	//pthread_create(&qry_thread, NULL, qry_smc, NULL);

	for(;;)
	{
		
		memset(sm_buf, '\0', sizeof(sm_buf));

		if( system_exit>0 )
			return -3;

   		n = Read_Msg(Sock_Fd, sm_buf, 20, timeout);
		
	/*
		if( n==-2 )	
		{
			res = sgip_enquire(Sock_Fd);

			#ifdef DEBUG
				printf(" timeout qry res = %d!\n", res);
			#endif

			if( res==20 )
				continue;
			else
				n = -2;
		}
	*/

		#ifdef DEBUG
		 	for(i=0; i<n; i++)
		  		printf(" H[%02d] = 0x%02X\n", i, (unsigned char)sm_buf[i]);
		#endif

		if( n==20 )
		{
			memcpy(str, sm_buf, 20);
        	memcpy(msglen, sm_buf, 4);
		    memcpy(cmdid, sm_buf+4, 4);
			memcpy(seqno, sm_buf+16, 4);

			msg_len = Hex2Int(msglen)-20;
			cmd_id  = Hex2Int(cmdid);
			seq_no = Hex2Int(seqno);

			if( msg_len<0 )
			{
				printf(" msg_len error = %d!\n", msg_len);
				return -1;
			}

			if( msg_len )
			{	
				memset(sm_buf, '\0', sizeof(sm_buf));

   				n = Read_Msg(Sock_Fd, sm_buf, msg_len, timeout);

   				if( n>0 )
				{
					base64encode(sm_buf, sp_bodymsg, n);

					#ifdef DEBUG
        			for(i=0; i<n; i++)
           			printf(" B[%03d]--[%02X]\n", i, (unsigned char)sm_buf[i]);
					#endif

				}else
					return n;
				
			}

			switch( cmd_id )
			{
				case  SGIP_BIND:

					login_type = (unsigned char)sm_buf[0];

/*
					//检查用户名/密码
					for(i=1; i<17; i++)
						smgname[i-1]=sm_buf[i];
					smgname[16] = 0;
					
					for(i=17; i<33; i++)
						smgpass[i-17]=sm_buf[i];
					smgpass[16] = 0;

					bind_flag = 1;

					if( (login_type==2)&&(strcmp(smgname, logname)==0)&&(strcmp(smgpass, logpass)==0) )
						bind_flag = 0;
*/
					bind_flag = 1;

					if (login_type==2)
						bind_flag = 0;

					res = sgip_bind_resp(Sock_Fd, str, bind_flag);

					sprintf(sgip_monitor, "Len:%04d  Id:0001  Status:0000  Seq:%d", msg_len+20, seq_no);

					put_scr_mem(S_L+4, 8, NULL_STR);
            		put_scr_mem(S_L+4, 8, sgip_monitor);

					sprintf(sgip_monitor, "Len:0029  Id:8001  Status:%04d  Seq:%d", bind_flag, seq_no);

					put_scr_mem(S_L+3, 8, NULL_STR);
            		put_scr_mem(S_L+3, 8, sgip_monitor);
					if( bind_flag==0 )
					{
						put_scr_mem(S_L+5 , 8, NULL_STR);
            			put_scr_mem(S_L+5, 8, "Sgip Server Ok");
						disp_clock(S_L+5, 60);
						
					}
					
					if (bind_flag)
						res = -1;
					break;

				case SGIP_UNBIND:
					res = sgip_unbind_resp(Sock_Fd, str);
					res = -1;
					break;

				case SGIP_ENQUIRE:	
					res = sgip_enquire_resp(Sock_Fd, str);
					strcpy(sp_bodymsg, "ENQUIRE");
					break;

				case SGIP_ENQUIRE_RESP:
					res = 1;
					break;

				case SGIP_DELIVER:
					sp_gwid = gwid;
					sp_msg_type = 7;
					sp_delivrecp = 0;
					sp_ifencode = 0;

					for(i=0; i<21; i++)
						src[i] = sm_buf[i];
					src[21] = 0;

					for(i=21; i<42; i++)
						dest[i-21] = sm_buf[i];
					dest[21] = 0;
					
					cut_str(src, countrycode);
					//cut_str(dest, countrycode);

					fmt_id = (unsigned char)sm_buf[44];
					
					for(i=45; i<49; i++)
						tt[i-45] = sm_buf[i];
					tt[4] = 0;

					sms_len = Hex2Int(tt);

					for(i=49; i<49+sms_len; i++)
						msg[i-49] = sm_buf[i];
					msg[sms_len] = 0;
					
					if( fmt_id==8 )
						UNI_GBK(msg, sms_len);

        			strcpy(content, msg);
					sp_conlen = strlen(content);
					sp_bodylen = strlen(sp_bodymsg);

				#ifdef DEBUG
					printf(" fmt_id = %d!\n", fmt_id);
					printf(" src = %s!\n", src);
					printf(" dest = %s!\n", dest);
					printf(" msg = %s!\n", msg);
				#endif

					sprintf(sgip_monitor, "Len:%04d  Id:0004  Status:0000  Seq:%d", msg_len+20, seq_no);

					put_scr_mem(S_L+4, 8, NULL_STR);
            		put_scr_mem(S_L+4, 8, sgip_monitor);

					sprintf(sgip_monitor, "Len:0029  Id:8004  Status:0000  Seq:%d", seq_no);

					put_scr_mem(S_L+3, 8, NULL_STR);
            		put_scr_mem(S_L+3, 8, sgip_monitor);

					put_scr_mem(S_L+5, 8, NULL_STR);
					sprintf(sgip_monitor, "%s ->%s : %s", src, dest, msg);

					#ifdef DEBUG
						write_log(mocon, sgip_monitor);
					#endif

            		put_scr_mem(S_L+5, 8, sgip_monitor);
					disp_clock(S_L+5, 60);
					
					sp_return=sms_save_smc_original_msg(sp_gwid, sp_msg_type, src, dest, sp_delivrecp, sp_bodylen, sp_bodymsg, content, sp_seq_no, sp_rcode);
					
 					#ifdef DEBUG
                 		printf(" MO B save original res = %d!\n", sp_return);
				    #endif
					if( sp_return )
					{
						sprintf(buf, "SGIP_DELIVER save_smc_original : [%d]%s", sp_return, sgip_monitor);
						write_log(molog, buf);
					}


					if( sp_return==0 )
					{

   						sp_return=sms_save_mo_msg(sp_seq_no, sp_gwid, sp_msg_type, src, dest, sp_delivrecp, sp_conlen, content, sp_ifencode, sp_rcode);
				 		
						#ifdef DEBUG
				        	printf(" MO B save mo res = %d!\n", sp_return);
						#endif

						if( sp_return )
						{
							sprintf(buf, "SGIP_DELIVER save_mo_msg : [%d]%s", sp_return, sgip_monitor);
							write_log(molog, buf);
						}

					}

					res = sgip_deliver_resp(Sock_Fd, str);
					
 					#ifdef DEBUG
						printf(" send sgip_deliver_resp = %d!\n", res);
					#endif

					break;


				case SGIP_REPORT:
					sp_gwid = gwid;
					sp_msg_type = 5;
					sp_delivrecp = 1;
					sp_ifencode = 1;

					for(i=8; i<12; i++)
						tt[i-8] = sm_buf[i];
					tt[4] = 0;

					sprintf(sp_smcmsg_id, "%u", Hex2Int(tt));

					report_type = (unsigned char)sm_buf[12];

					for(i=13; i<34; i++)
						src[i-13] = sm_buf[i];
					src[21] = 0;
					
					cut_str(src, countrycode);

					state = (unsigned char)sm_buf[34];
					error_code = (unsigned char)sm_buf[35];

					switch( state )
					{
						case 0:
							strcpy(content, "DELIVERED");
							break;
						
						case 1:
							strcpy(content, "ACCEPTED");
							break;
						
						case 2:
							strcpy(content, "REJECTED");
							break;

						default:
							strcpy(content, "UNKNOWN");
							break;
					}

					#ifdef DEBUG
						printf(" src = %s!\n", src);
						printf(" sp_smcmsg_id = %s!\n", sp_smcmsg_id);
						printf(" report_type = %d!\n", report_type);
						printf(" state = %d!\n", state);
						printf(" state2 = %s!\n", content);
						printf(" err_code = %d!\n", error_code);
					#endif

					sprintf(sgip_monitor, "Len:%04d  Id:0005  Status:0000  Seq:%d", msg_len+20, seq_no);

					put_scr_mem(S_L+4, 8, NULL_STR);
            		put_scr_mem(S_L+4, 8, sgip_monitor);

					sprintf(sgip_monitor, "Len:0029  Id:8005  Status:0000  Seq:%d", seq_no);

					put_scr_mem(S_L+3, 8, NULL_STR);
            		put_scr_mem(S_L+3, 8, sgip_monitor);

					put_scr_mem(S_L+5, 8, NULL_STR);
					sprintf(sgip_monitor, "%s:%s:%s", src,sp_smcmsg_id,content);
            		put_scr_mem(S_L+5, 8, sgip_monitor);
					disp_clock(S_L+5, 60);

					sp_bodylen = strlen(sp_bodymsg);

					sp_return=sms_save_smc_original_msg(sp_gwid, sp_msg_type, src, srcid, sp_delivrecp, sp_bodylen, sp_bodymsg, content, sp_seq_no, sp_rcode);

 					#ifdef DEBUG
                 		printf(" MO C save original res = %d!\n", sp_return);
						printf(" sp_seq_no = %s!\n", sp_seq_no);
				    #endif

					if( sp_return )
					{
						sprintf(buf, "SGIP_REPORT save_smc_original : [%d]%s", sp_return, sgip_monitor);
						write_log(molog, buf);
					}

					if( sp_return==0 )
					{
						
						memset(sp_content, '\0', sizeof(sp_content));
						sp_msglen=ToString(sp_content, 0, 3, strlen(src), src);
						sp_msglen=ToString(sp_content, sp_msglen, 15, strlen(content), content);
						sp_msglen=ToString(sp_content, sp_msglen, 24, strlen(sp_smcmsg_id), sp_smcmsg_id);

						sp_bodylen=base64encode(sp_content, sp_bodymsg, sp_msglen);
						sp_return=sms_save_deliver_msg(sp_seq_no, sp_gwid, sp_msg_type, sp_smcmsg_id, src, srcid, sp_delivrecp, sp_bodylen, sp_bodymsg, sp_ifencode, content, sp_rcode);

						#ifdef DEBUG
							printf(" MO C save deliver res = %d\n", sp_return);
						#endif
						
						if( sp_return )
						{
							sprintf(buf, "SGIP_REPORT save_mo_msg : [%d]%s", sp_return, sgip_monitor);
							write_log(molog, buf);
						}

					}
					
					res = sgip_report_resp(Sock_Fd, str);

					break;

				case SGIP_USERRPT:
					res = sgip_userrpt_resp(Sock_Fd, str);

					for(i=0; i<21; i++)
						dest[i] = sm_buf[i];
					dest[21];

					for(i=21; i<42; i++)
						src[i-21] = sm_buf[i];
					src[21] = 0;
						
					cut86(src);

					state = (unsigned char)sm_buf[42];

					switch( state )
					{
						case 0:
							strcpy(tmp, "注销");
							break;
						case 1:
							strcpy(tmp, "欠费停机");
							break;

						case 2:
							strcpy(tmp, "恢复正常");
							break;

						default:
							strcpy(tmp, "状态不明");
							break;
					}
						
					sprintf(buf, "%s:%s", src, tmp);
					write_log(molog, buf);
					res = sgip_userrpt_resp(Sock_Fd, str);

					break;
			
				default:

					write_log(errlog, "Sgip Error : UNKNOWN");
					res = -1;
					break;
			}

			if( res<0 ) 
			{
				sprintf(msg, "Sgip Error : COMID=0x%02X%02X%02X%02X", (unsigned char)seqno[0], (unsigned char)seqno[1], (unsigned char)seqno[2], (unsigned char)seqno[3]);
				write_log(errlog, msg);
				return res;
			}

		} else {
			
			#ifdef DEBUG
				printf(" Read_Msg n = %d!\n", n);
			#endif

			if( n==-2 )
			{
				strcpy(msg, "read sgip_read sock timeout");
				write_log(errlog, msg);
			}

			return n;
		
		}

	} 

}


/*
    A   状态:流水号:smcmsg_id               //SUBMIT回应
	B   content                             //普通上行
	C   submit_time:do_time:stat:smcmsg_id  //状态报告
*/

int read_smcmsg(int sock_fd, char *lineid)
{
	int		yy;	

	yy = atoi(lineid);
	
	recv_smc[yy].sp_gwid = gwid;
    recv_smc[yy].sp_status = 11;
	
	memset(recv_smc[yy].msg, '\0', sizeof(recv_smc[yy].msg));
	memset(recv_smc[yy].buf, '\0', sizeof(recv_smc[yy].buf));
	
	if( db_error>10 )
	{
		system_exit = 1;
		return -1;
	}

	switch( Flag_Protocol)
	{
		case 1:
			recv_smc[yy].res = smpp_deliver(sock_fd, recv_smc[yy].st, recv_smc[yy].src, recv_smc[yy].dest, recv_smc[yy].o_msg, recv_smc[yy].msg, timeout);
			if( recv_smc[yy].res<0 )
				return -1;
			break;

		case 2:
			recv_smc[yy].res = cmpp_deliver(sock_fd, recv_smc[yy].st, recv_smc[yy].src, recv_smc[yy].dest, recv_smc[yy].o_msg, recv_smc[yy].msg, timeout);
			if( recv_smc[yy].res<0 )
				return -1;
			break;

		case 3:
			recv_smc[yy].res = sgip_read(sock_fd, recv_smc[yy].st, recv_smc[yy].msg, timeout);
			if( recv_smc[yy].res<0 )
				return -1;
			break;

		case 4:
			recv_smc[yy].res = smgp_deliver(sock_fd, recv_smc[yy].st, recv_smc[yy].src, recv_smc[yy].dest, recv_smc[yy].o_msg, recv_smc[yy].msg, timeout);
			if( recv_smc[yy].res<0 )
				return -1;
			break;

		default:
			return -1;
			break;
	}
	
	sprintf(mo_monitor, "Len:%04d  Id:8021  Status:0000  Seq:0000", recv_smc[yy].res);
	put_scr_mem(S_L+4, 8, NULL_STR);
	put_scr_mem(S_L+4, 8, mo_monitor);

	switch( recv_smc[yy].st[0] )
	{
		case 'A':	//提交应答

			getsubparam(recv_smc[yy].msg, 1, recv_smc[yy].status, ':');
			getsubparam(recv_smc[yy].msg, 2, recv_smc[yy].seqno, ':');
			getsubparam(recv_smc[yy].msg, 3, recv_smc[yy].sp_smcmsg_id, ':');
		
			recv_smc[yy].sp_code = atoi(recv_smc[yy].status);
		
			if( recv_smc[yy].sp_code ) {
				recv_smc[yy].sp_status = 11;
				write_log(errlog, recv_smc[yy].msg);
			} else	
				recv_smc[yy].sp_status = 10;
		
			recv_smc[yy].seq_no = atoi(recv_smc[yy].seqno);

			recv_smc[yy].sp_seq_no1 = recv_smc[yy].seq_no/100;
			recv_smc[yy].sp_block_no = recv_smc[yy].seq_no%100;
			
			#ifdef DEBUG
				printf(" sp_seq_no = %d!\n", recv_smc[yy].sp_seq_no1);
				printf(" sp_block_no = %d!\n", recv_smc[yy].sp_block_no);
				printf(" sp_smcmsg_id = %s!\n", recv_smc[yy].sp_smcmsg_id);
			#endif;

			sprintf(mo_monitor, "Len:%04d  Id:8004  Status:%04d  Seq:%d", recv_smc[yy].res, recv_smc[yy].sp_code, recv_smc[yy].sp_seq_no1);

 			put_scr_mem(S_L+4, 8, NULL_STR);
 			put_scr_mem(S_L+4, 8, mo_monitor);


  			recv_smc[yy].sp_return=sms_update_send_queue_state(recv_smc[yy].sp_gwid, recv_smc[yy].sp_seq_no1, recv_smc[yy].sp_block_no, recv_smc[yy].sp_smcmsg_id, recv_smc[yy].sp_status, recv_smc[yy].sp_code, recv_smc[yy].sp_rcode);
			
			if( recv_smc[yy].sp_return==1 )
				db_error++;

			if( recv_smc[yy].sp_return==9 || recv_smc[yy].sp_return==0 )
				db_error=0;

			#ifdef DEBUG
				printf(" MO A update res = %d!\n", recv_smc[yy].sp_return);
			#endif

			sprintf(recv_smc[yy].buf, "[%d]A:%d:%d:%d:%s:%d",  recv_smc[yy].sp_return, recv_smc[yy].sp_gwid, recv_smc[yy].sp_seq_no1, recv_smc[yy].sp_block_no, recv_smc[yy].sp_smcmsg_id, recv_smc[yy].sp_status);

			if( recv_smc[yy].sp_return!=0 )
				write_log(molog, recv_smc[yy].buf);
			recv_smc[yy].res = 1;

			break;

		case 'B':	//普通上行
	 		recv_smc[yy].sp_msg_type = 7;
	    	recv_smc[yy].sp_delivrecp = 0;
			recv_smc[yy].sp_ifencode = 0;
			
			cut_str(recv_smc[yy].src, countrycode);
			cut_str(recv_smc[yy].dest, countrycode);

			recv_smc[yy].sp_bodylen = strlen(recv_smc[yy].o_msg);
   			
			sprintf(mo_monitor, "Len:%04d  Id:0005  Status:0000  Seq:0000", recv_smc[yy].res);

	        put_scr_mem(S_L+4, 8, NULL_STR);
			put_scr_mem(S_L+4, 8, mo_monitor);

			sprintf(mo_monitor, "Len:%04d  Id:8005  Status:0000  Seq:0000", recv_smc[yy].res);

	        put_scr_mem(S_L+3, 8, NULL_STR);
			put_scr_mem(S_L+3, 8, mo_monitor);

			put_scr_mem(S_L+5, 8, NULL_STR);
			sprintf(mo_monitor, "%s ->%s : %s", recv_smc[yy].src, recv_smc[yy].dest, recv_smc[yy].msg);

			#ifdef DEBUG
				write_log(mocon, mo_monitor);
			#endif

			put_scr_mem(S_L+5, 8, mo_monitor);
			disp_clock(S_L+5, 60);
																			
 			recv_smc[yy].sp_return=sms_save_smc_original_msg(recv_smc[yy].sp_gwid, recv_smc[yy].sp_msg_type, recv_smc[yy].src, recv_smc[yy].dest, recv_smc[yy].sp_delivrecp, recv_smc[yy].sp_bodylen, recv_smc[yy].o_msg, recv_smc[yy].msg, recv_smc[yy].sp_seq_no, recv_smc[yy].sp_rcode);
		 	
			if( recv_smc[yy].sp_return==1 )
		    	db_error++;

			if( recv_smc[yy].sp_return==9 )
				db_error=0;

			#ifdef DEBUG
				printf(" MO B msg = %s!\n", recv_smc[yy].msg);
				printf(" MO B save original = %d!\n", recv_smc[yy].sp_return);
				printf(" sp_seq_no = %s!\n", recv_smc[yy].sp_seq_no);
			#endif

       		sprintf(recv_smc[yy].buf, "[%d]B:%d:%d:%s:%s:%s", recv_smc[yy].sp_return, recv_smc[yy].sp_gwid, recv_smc[yy].sp_msg_type, recv_smc[yy].src, recv_smc[yy].dest, recv_smc[yy].msg);
			if( recv_smc[yy].sp_return )
				write_log(molog, recv_smc[yy].buf);

			if( recv_smc[yy].sp_return==0 )
			{
				strcpy(recv_smc[yy].sp_bodymsg, recv_smc[yy].msg);
				recv_smc[yy].sp_bodylen = strlen(recv_smc[yy].sp_bodymsg);

				recv_smc[yy].sp_return = sms_save_mo_msg(recv_smc[yy].sp_seq_no, recv_smc[yy].sp_gwid, recv_smc[yy].sp_msg_type, recv_smc[yy].src, recv_smc[yy].dest, recv_smc[yy].sp_delivrecp,  recv_smc[yy].sp_bodylen, recv_smc[yy].sp_bodymsg, recv_smc[yy].sp_ifencode, recv_smc[yy].sp_rcode);
				
				#ifdef DEBUG
					printf(" MO B save mo = %d!\n", recv_smc[yy].sp_return);
				#endif
				
				if( recv_smc[yy].sp_return==1 )
		    		db_error++;

				if( recv_smc[yy].sp_return==9 || recv_smc[yy].sp_return==0 )
					db_error=0;

				if( recv_smc[yy].sp_return )
					write_log(molog, recv_smc[yy].buf);
			}

			recv_smc[yy].res = 1;
			break;

		case 'C':	//状态报告
	 		recv_smc[yy].sp_msg_type = 5;
	    	recv_smc[yy].sp_delivrecp = 1;
			recv_smc[yy].sp_ifencode = 1;

			cut_str(recv_smc[yy].src, countrycode);
			cut_str(recv_smc[yy].dest, countrycode);

			getsubparam(recv_smc[yy].msg, 1, recv_smc[yy].sp_submit_time, ':');
			getsubparam(recv_smc[yy].msg, 2, recv_smc[yy].sp_do_time, ':');
			getsubparam(recv_smc[yy].msg, 3, recv_smc[yy].status, ':');
			getsubparam(recv_smc[yy].msg, 4, recv_smc[yy].sp_smcmsg_id, ':');
			
			printf(" sp_status = %s!\n", recv_smc[yy].status);
			 
			cut_hl(recv_smc[yy].sp_smcmsg_id);
			msg_stat(recv_smc[yy].status);
			recv_smc[yy].sp_bodylen = strlen(recv_smc[yy].o_msg);
			
			put_scr_mem(S_L+5, 8, NULL_STR);
            put_scr_mem(S_L+5, 8, recv_smc[yy].msg);
			disp_clock(S_L+5, 60);


 			recv_smc[yy].sp_return=sms_save_smc_original_msg(recv_smc[yy].sp_gwid, recv_smc[yy].sp_msg_type, recv_smc[yy].src, recv_smc[yy].dest, recv_smc[yy].sp_delivrecp, recv_smc[yy].sp_bodylen, recv_smc[yy].o_msg, recv_smc[yy].msg, recv_smc[yy].sp_seq_no, recv_smc[yy].sp_rcode);
			
			#ifdef DEBUG
				printf(" MO C save original = %d!\n", recv_smc[yy].sp_return);
				printf(" sp_seq_no = %s!\n", recv_smc[yy].sp_seq_no);
			#endif
			
       		sprintf(recv_smc[yy].buf, "[%d]C:%d:%d:%s:%s:%s", recv_smc[yy].sp_return, recv_smc[yy].sp_gwid, recv_smc[yy].sp_msg_type, recv_smc[yy].src, recv_smc[yy].dest, recv_smc[yy].sp_smcmsg_id);
			
			if( recv_smc[yy].sp_return==1 )
				db_error++;
			
			if( recv_smc[yy].sp_return==9 )
				db_error=0;

			if( recv_smc[yy].sp_return )
				write_log(molog, recv_smc[yy].buf);
			
			if( recv_smc[yy].sp_return==0 )
			{
				db_error=0;

         		memset(recv_smc[yy].sp_content, '\0', sizeof(recv_smc[yy].sp_content));

				recv_smc[yy].sp_msglen=ToString(recv_smc[yy].sp_content, 0, 18, strlen(recv_smc[yy].sp_do_time), recv_smc[yy].sp_do_time);
				recv_smc[yy].sp_msglen=ToString(recv_smc[yy].sp_content, recv_smc[yy].sp_msglen, 19, strlen(recv_smc[yy].sp_submit_time), recv_smc[yy].sp_submit_time);
				recv_smc[yy].sp_msglen=ToString(recv_smc[yy].sp_content, recv_smc[yy].sp_msglen, 15, strlen(recv_smc[yy].status), recv_smc[yy].status);
		 		recv_smc[yy].sp_msglen=ToString(recv_smc[yy].sp_content, recv_smc[yy].sp_msglen, 24, strlen(recv_smc[yy].sp_smcmsg_id), recv_smc[yy].sp_smcmsg_id);

				recv_smc[yy].sp_bodylen=base64encode(recv_smc[yy].sp_content, recv_smc[yy].sp_bodymsg, recv_smc[yy].sp_msglen);
				
				#ifdef DEBUG
				printf(" sp_submit_time = %s!\n", recv_smc[yy].sp_submit_time);
				printf(" sp_do_time = %s!\n", recv_smc[yy].sp_do_time);
				printf(" sp_status = %s!\n", recv_smc[yy].status);
				printf(" sp_smcmsg_id = %s!\n", recv_smc[yy].sp_smcmsg_id);
				printf(" sp_seq_no = %s!\n", recv_smc[yy].sp_seq_no);
				printf(" sp_gwid = %d!\n", recv_smc[yy].sp_gwid);
				printf(" sp_msg_type = %d!\n", recv_smc[yy].sp_msg_type);
				printf(" sp_smcmsg_id = %s!\n", recv_smc[yy].sp_smcmsg_id);
				printf(" src = %s!\n", recv_smc[yy].src);
				printf(" dest = %s!\n", recv_smc[yy].dest);
				printf(" sp_delivrecp = %d!\n", recv_smc[yy].sp_delivrecp);
				printf(" sp_bodylen = %d!\n", recv_smc[yy].sp_bodylen);
				printf(" sp_bodymsg = %s!\n", recv_smc[yy].sp_bodymsg);
				printf(" sp_ifencode = %d!\n", recv_smc[yy].sp_ifencode);
				printf(" MO buf = %s!\n", recv_smc[yy].buf);
				#endif

				recv_smc[yy].sp_return=sms_save_deliver_msg(recv_smc[yy].sp_seq_no, recv_smc[yy].sp_gwid, recv_smc[yy].sp_msg_type, recv_smc[yy].sp_smcmsg_id, recv_smc[yy].src, recv_smc[yy].dest, recv_smc[yy].sp_delivrecp, recv_smc[yy].sp_bodylen, recv_smc[yy].sp_bodymsg, recv_smc[yy].sp_ifencode, recv_smc[yy].status, recv_smc[yy].sp_rcode);
				#ifdef DEBUG
					printf(" MO C save deliver = %d!\n", recv_smc[yy].sp_return);
				#endif

				if( recv_smc[yy].sp_return==1 )
					db_error++;
			
				if( recv_smc[yy].sp_return==9 || recv_smc[yy].sp_return==0 )
					db_error=0;

       			sprintf(recv_smc[yy].buf, "[%d]C:%d:%d:%s:%s:%s", recv_smc[yy].sp_return, recv_smc[yy].sp_gwid, recv_smc[yy].sp_msg_type, recv_smc[yy].src, recv_smc[yy].dest, recv_smc[yy].sp_smcmsg_id);

				if( recv_smc[yy].sp_return )
					write_log(molog, recv_smc[yy].buf);
			}

			recv_smc[yy].res = 1;
			break;
		
		case 'E':
			recv_smc[yy].res = 1;
			break;

		default:
			recv_smc[yy].res = -1;
			break;

	}	

	return recv_smc[yy].res;

}

int main(int argc, char **argv)
{
	int		i, res, section;
	long 	curr_clock, prev_clock;
	char	lineid[10];

	if( argc!=2 )
	{
		printf("	Format : %s 1[2, 3, 4, ..., 9]\n", argv[0]);
		exit(1);
	} else {
		if( atoi(argv[1])>99 )
		{
			printf("	Format : %s 1[2, 3, 4, ...]\n", argv[0]);
			exit(1);
		}
		strcpy(gw, "GW");
		strcat(gw, argv[1]);
		
		sprintf(errlog, "%s_err_", gw);
		sprintf(molog, "%s_mo_", gw);
		sprintf(mocon, "%s_con_", gw);
	}
	
	system_exit = 0;
	db_error = 0;

	//getcwd(LogPath, 128);

 	signal(SIGINT,SIG_IGN);
    signal(SIGHUP,SIG_IGN);
	signal(SIGQUIT,SIG_IGN);
	signal(SIGPIPE,SIG_IGN);
	signal(SIGTTOU,SIG_IGN);
	signal(SIGTTIN,SIG_IGN);
	signal(SIGCHLD,sig_child);
	signal(SIGTERM,SIG_IGN);

	init_sms();

/*
	if( db_connect(db_user, db_passwd, db_name) )
	{
		write_log(errlog, "Db_Connect Error");
		printf(" DB_Connect Error\n");
		exit(1);
	}
*/

	switch( Flag_Protocol )
	{
		case 1:
		case 2:
		case 4:

			if( db_connect(db_user, db_passwd, db_name) )
			{
				write_log(errlog, "Db_Connect Error");
				printf(" DB_Connect Error\n");
				exit(1);
			}

			res = bind_sms();

			if (res!=0)
			{
				write_log(errlog, "Bind SMS Error");
				exit(1);
			} else {

 				put_scr_mem(S_L+5, 8, NULL_STR);
     			put_scr_mem(S_L+5, 8, "Connect Short Message GateWay Ok");
				disp_clock(S_L+5, 60);
			}


			for(i=0; i<Sms_Pthread; i++)
			{
				sprintf(lineid, "%d", i);
				pthread_create(&read_thread[i], &thread_attr, read_smc, (void *)lineid);
				sleep(2);			
			}
			break;

		case 3:
			signal(SIGCHLD,sig_child);

			res = sgip_server(serport);
			if( res<0 )
			{
				write_log(errlog, "Sgip Make Server Error");
				exit(1);
			}
			break;

		default:
			break;
	}


  	prev_clock = time(0) - qrytime;
	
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
			write_log(errlog, "ENQUIRE ERROR : -1");
			sleep(10);
			close(Sock_Fd);
			exit(1);
		}
		
		sleep(3);

	}
	
	system_exit = 1;

	close(Sock_Fd);

	return 0;
	
}

void *read_smc(void *arg)
{

	int		res;
	char	lineid[10];

	strcpy(lineid, (char *)arg);

	pthread_detach(pthread_self());
	
	for(;;)
	{

		res = read_smcmsg(Sock_Fd, lineid);
		
		#ifdef DEBUG
			printf(" %s MO read_smcmsg res = %d!\n", lineid, res);
		#endif

		if( res<0 || system_exit>0 )
		{
			if( system_exit )
				write_log(errlog, " DB ERROR RETURN 1 OVER 10 TIMES");
			sleep(10);
			break;
		}

	}
	
	system_exit = 1;

	pthread_exit(0);
	
	return NULL;

}

void *qry_smc(void *arg)
{
	int		res;
	long 	curr_clock, prev_clock;

  	prev_clock = time(0) - qrytime;
	
	pthread_detach(pthread_self());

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

			#ifdef DEBUG
				printf(" qry res = %d!\n", res);
			#endif

          	prev_clock = curr_clock;
			
			sleep(1);
    	}

		if( res<0 || system_exit>0 )
		{
			system_exit = 1;
			break;
		}
	}
	
	system_exit = 1;

	pthread_exit(0);
	
	return NULL;
}


/* End */

