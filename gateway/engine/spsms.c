/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/***************************************************************
				SGIP网关程序
				郑建兵
 ***************************************************************/
#include <time.h>
#include <stdio.h>
#include <iostream.h>
#include <fstream.h>
#include <string.h>
#include <stdlib.h>
#include <sys/types.h>
#include <netinet/in.h>
#include <sys/socket.h>
#include <arpa/inet.h>
#include <netdb.h>
#include <inttypes.h>
#include <sys/stat.h>
#include <pthread.h>
#include <sys/time.h>
#include <sys/types.h>
#include <signal.h>
#include <fcntl.h>
#include <unistd.h>

//#include "package.h"
#include "../protocol/sgiptype.h"
//#include "tcpip.h"
//#include "pkg_comm.h"
//#include "pkg_busi.h"

#include "../pipes/SMGPacket.h"
#include "../pipes/msgs.h"
#include "../pipes/smspipe.h"

extern "C" {
#include "../api/api.h"
}

	struct  cfg_data{
				char corpid[6];
				char localip[32];
				int  localport;
				char smgip[32];
				int  smgport;
				int  srcnode;
				char loginname[32];
				char passwd[32];		
	}cfg;
	
	struct  mt_pipe_data{
 				char   VSP_ID[25];
                char   Service_Id[25];
                int    Fee_User_Type;
                char   Fee_Terminal_Id[25];
				char   Fee_Type[10];
				char   Fee_Code[10];
				int    Data_Type;
				int    Data_Encode;
				int    Mobile_Vendor;
				int    Mobile_Model;
				int    Registered_Delivery;
				int    MOT_Flag;
				char   SERVICE_NUM[25];
				int    Display_Flag;
				char   DestMobile[25];
				char   Content[512];
	}pip_data;
	
 	struct  sbmit_sgip_data{
 				char   spnumber[25];
                char   chargenumber[25];
                char   usernumber[25];
                char   corpid[25];
                char   service_type[10];
                UINT_1 fee_type;
                char   fee_value[10];                
				UINT_1 mo_flag;
				UINT_1 report_flag;
				UINT_1 message_coding;
				UINT_1 message_type;
				UINT_4 message_length;
				char   message_content[512];
	}ptl_data;
	
	
void        *sp_mo_func(void *param);
void        *sp_mt_func(void *param);
void         log(char *strname, char *str);
unsigned int timestamp();
void         daemon();
void 		 read_cfg(struct cfg_data *cfg);

void         show_cfg(struct cfg_data *cfg);
void         show_pip(struct mt_pipe_data *pip);
void         show_submit(struct  sbmit_sgip_data *ptl);

//其他辅助函数
int 		 makedir(char *path);

//全局变量
int       system_exit;
pthread_t mt_thread;
pthread_t mo_thread;
char      cfgfile[128];
int       daemon_run;
int main(int argc, char **argv)
{
	char tmp[512];
	getcwd(tmp,sizeof(tmp));
	strcat(tmp,"/log");
	makedir(tmp);
	
	system_exit = 0;	
	daemon_run = 1;
	if(argc < 2){
		printf("eg: %s cfg_file [1|0]\n", argv[0]);	
		printf("	   cfg_file:配置文件\n");
		printf("	   [1|0]:   1-后台运行,0-前台运行\n");
		return -1;	
	}
	strcpy(cfgfile, argv[1]);	
	if(argc == 2)  
		daemon_run = 0;
	else
		daemon_run = atoi(argv[2]);
	
	//后台运行
	if(daemon_run) daemon();
			
	log("start","程序启动");
	
	/* 读配置文件数据 */	
	memset(&cfg,0x00,sizeof(cfg));	
	read_cfg(&cfg);
	show_cfg(&cfg);
	
	SGIP_Init(cfg.localip,cfg.localport,cfg.smgip,cfg.smgport,cfg.srcnode);
	sleep(2);
	
	int thd_mt_id = pthread_create(&mt_thread, NULL, sp_mt_func, NULL);
	pthread_detach(mt_thread);
	
	int thd_mo_id = pthread_create(&mo_thread, NULL, sp_mo_func, NULL);
	pthread_detach(mo_thread);
	
	while(1){
		if(system_exit == 0) 
			sleep(1); 
		else 
			break;
	}
	printf("%s 退出\n", argv[0]);
}

void *sp_mt_func(void *param)
{
	int recode;
	unsigned int sequencenumber1;
	unsigned int sequencenumber2;
	unsigned int sequencenumber3;	
	recode=SGIP_Bind(cfg.loginname,cfg.passwd);
	if (recode!=0)
	{
		log("err", "login failed,system exit");
		system_exit = 1;
		return 0;
	}

/* =======从smmid_to_gw管道读取数据========= */
	pipe_mt_open();
	while(1){
		if(system_exit == 1) break;				
		char RecvBuf[2048];
		char RecvLen = 0;
		memset(RecvBuf,0,sizeof(RecvBuf));
		if((RecvLen = pipe_mt_recv(RecvBuf,1024)) <= 0){
            printf("recv msg from smmid_to_gw pipe: %d\n", RecvLen);
            usleep(1000000); // 1秒
            continue;
        }
        
		CSMGPacket pkt;
        pkt.Parse(RecvBuf,RecvLen);

		ATTR_TYPE type;
		int       len = 0;
		int       msglen = 0;
		
	    memset(&pip_data, 0, sizeof(pip_data));	  			   
		pkt.getAttribute(Attr_VSP_ID,            type, pip_data.VSP_ID,len);
		pkt.getAttribute(Attr_Service_Id,        type, pip_data.Service_Id,len);
		pkt.getAttribute(Attr_Fee_User_Type,     type,&pip_data.Fee_User_Type,len);
		pkt.getAttribute(Attr_Fee_Terminal_Id,   type, pip_data.Fee_Terminal_Id,len);
		pkt.getAttribute(Attr_Fee_Type,          type, pip_data.Fee_Type,len);
		pkt.getAttribute(Attr_Fee_Code,          type, pip_data.Fee_Code,len);
		pkt.getAttribute(Attr_Data_Type,         type,&pip_data.Data_Type,len);
		pkt.getAttribute(Attr_Data_Encode,       type,&pip_data.Data_Encode,len);
		pkt.getAttribute(Attr_Mobile_Vendor,     type,&pip_data.Mobile_Vendor,len);
		pkt.getAttribute(Attr_Mobile_Model,      type,&pip_data.Mobile_Model,len);
		pkt.getAttribute(Attr_Registered_delivery,type,&pip_data.Registered_Delivery,len);
		pkt.getAttribute(Attr_MOT_Flag,          type, &pip_data.MOT_Flag,len);
		pkt.getAttribute(Attr_Src_Terminal_Id,   type, pip_data.SERVICE_NUM,len);
		pkt.getAttribute(Attr_Display_Flag,      type, &pip_data.Display_Flag,len);
		pkt.getAttribute(Attr_Dest_Terminal_Id,  type, pip_data.DestMobile,len);
		pkt.getAttribute(Attr_Content,           type, pip_data.Content,msglen);
		show_pip(&pip_data);
						               
/* =====把原始数据(pip_xxx)转化为协议数据(ptl_xxx)======= */
		memset(&ptl_data, 0, sizeof(ptl_data));	
 	 	strcpy(ptl_data.spnumber,pip_data.SERVICE_NUM);
 	 	/*0：对目的终端计费；1：对源终端计费；2：对SP计费; 3：表示本字段无效，对谁计费参见Fee_terminal_Id字段。 */
 	 	if(pip_data.Fee_User_Type == 0){
 	 		strcpy(ptl_data.chargenumber,"86");
 	 		strcat(ptl_data.chargenumber,pip_data.DestMobile);
 	 	}
 	 	if(pip_data.Fee_User_Type == 2){
 	 		memset(ptl_data.chargenumber,'0',sizeof(ptl_data.chargenumber));
 	 	}
 	 	 
 	 	strcpy(ptl_data.usernumber,"86");
 	 	strcat(ptl_data.usernumber,pip_data.DestMobile);  	  
 	 	
 	 	strcpy(ptl_data.corpid, cfg.corpid); 
 	 	
 	 	strcpy(ptl_data.service_type,pip_data.Service_Id);
 	 	 	 	
 	 	ptl_data.fee_type = (UINT_1)atoi(pip_data.Fee_Type);
 	 	if(ptl_data.fee_type == (UINT_1)4) ptl_data.fee_type = (UINT_1)5;
 	 	 	 	
 	 	int ivalue = atoi(pip_data.Fee_Code);
 	 	sprintf(ptl_data.fee_value,"%06d",ivalue);
 	 	
 	 	ptl_data.mo_flag = (UINT_1)pip_data.MOT_Flag;
 	 	/*SGIP:
 	 	状态报告标记0-该条消息只有最后出错时要返回状态报告
 	 	            1-该条消息无论最后是否成功都要返回状态报告
 	 	            2-该条消息不需要返回状态报告
 	 	            3-该条消息仅携带包月计费信息，不下发给用户，要返回状态报告其它
 	 	            -保留缺省设置为0
 	 	            
 	 	 CM:
 	 	            0：不需要
 	 	            1：需要
 	 	            2：产生SMC话单 - 该类型短信仅供网关计费使用，不发送给目的终端           
 	 	*/            
 	 	if(pip_data.Registered_Delivery == 0)  
 	 		ptl_data.report_flag =  (UINT_1)2;
 	 	if(pip_data.Registered_Delivery == 1)  	
 	 		ptl_data.report_flag =  (UINT_1)1;
 	 	if(pip_data.Registered_Delivery == 2)  		
 	 		ptl_data.report_flag =  (UINT_1)3;
 	 		
 	 	//编码转换
 	 	if(pip_data.Data_Encode==0 || pip_data.Data_Encode==1) {
 	 		ptl_data.message_coding = (UINT_1)0;
 	 		ptl_data.message_length = msglen;
 	 		memcpy(ptl_data.message_content,pip_data.Content,msglen); 
 	 	}
		if(pip_data.Data_Encode==2){ 
 	 		ptl_data.message_coding = (UINT_1)8; 	 
			memcpy(ptl_data.message_content,pip_data.Content,msglen); 	 		
 	 		ptl_data.message_length = GBK_UNI((unsigned char*)ptl_data.message_content,msglen);		
 	 	}
		if(pip_data.Data_Encode==3) {
 	 		ptl_data.message_coding = (UINT_1)8; 	
 	 		memcpy(ptl_data.message_content,pip_data.Content,msglen);
 	 		ptl_data.message_length = BIG5_UNI((unsigned char*)ptl_data.message_content,msglen);		 		 	 		
 	 	}
 	 	if(pip_data.Data_Encode==4) {
 	 		ptl_data.message_coding = (UINT_1)8; 	 		
 	 		ptl_data.message_length = msglen;
 	 		memcpy(ptl_data.message_content,pip_data.Content,msglen); 
 	 	}
 	 		
 	 	ptl_data.message_type = (UINT_1)0;	//text
 	
/* =====把协议数据发送出去 ========*/
		show_submit(&ptl_data);
		//生成seq
		sequencenumber1 = cfg.srcnode;
  		sequencenumber2 = timestamp();
	    sequencenumber3 = pkt.getPacketSeq();
		recode=SGIP_Submit(ptl_data.spnumber, 
                    ptl_data.chargenumber,
                    1,   			/* user_count */
                    ptl_data.usernumber,
                    ptl_data.corpid,
                    ptl_data.service_type,
                    ptl_data.fee_type,
                    ptl_data.fee_value,
                    "0", 			/* given_value*/
                    0,   			/* agent_flag */
					ptl_data.mo_flag,
					1,   			/* priority   */
					"",  			/* expire_time */
					"",  			/* schedule_time */
					ptl_data.report_flag,  
					0,   			/* tp_pid  */
					0,   			/* tp_udhi */
					ptl_data.message_coding,
					ptl_data.message_type,
					ptl_data.message_length,
					ptl_data.message_content,
					"",
                    &sequencenumber1,
                    &sequencenumber2,
                    &sequencenumber3
                    );
		//log
		char aaa[256];
		sprintf(aaa,"dest:%s->seq:%d [%s]\n", ptl_data.usernumber, sequencenumber3, pip_data.Content);                 
		log("submit",aaa);
        if(recode != 0){            
        	sprintf(aaa,"SGIP_Submit() error: %d",recode);
        	log("submit", aaa);
        	printf("%s\n",aaa);   
        	system_exit = 1;         
        }
           
    }//while(1)         
	
	recode=SGIP_Unbind();
	printf("SGIP_Unbind() return code=%d\n",recode);	
}	

void *sp_mo_func(void *param)
{
	int recode;
	int waittime;
	int type;
	DeliverStr t_Deliverstr;
	ReportStr  t_Reportstr;
    	
	recode=SGIP_Listen();	
	printf("SGIP_Listen() return code=%d\n",recode);
	if(recode != 0)
		system_exit = 1;
		
	while(1)
	{
		if(system_exit == 1) break;
		recode=SGIP_GetPackage(5,&type,&t_Deliverstr,&t_Reportstr);
		if(recode != 0)
			continue;
					
		if(type == 1){ //deliver
			CSMGPacket pkt;			        					
			pkt.setPacketType(TYPE_DELIVER);
			unsigned int  delseq = 88888888; //t_Deliverstr.sequencenumber3;
			pkt.setPacketSeq(delseq);
			pkt.setAttribute(Attr_Src_Terminal_Id, STRING, &t_Deliverstr.usernumber[2]); //"去掉号码前的86国家代码"
			pkt.setAttribute(Attr_Dest_Terminal_Id, STRING, t_Deliverstr.spnumber);
			if(t_Deliverstr.messagecoding==(UINT_1)8 || t_Deliverstr.messagecoding==(UINT_1)24 ){
				int msglen = 0;
				char msg[1024] = { 0 };
				memcpy(msg,t_Deliverstr.messagecontent,t_Deliverstr.messagelength);
				msglen = UNI_GBK((unsigned char*)msg,t_Deliverstr.messagelength);
				pkt.setAttribute(Attr_Content, OCTETS, msg, msglen);
			}else	
				pkt.setAttribute(Attr_Content, OCTETS, t_Deliverstr.messagecontent, t_Deliverstr.messagelength);
			
			//log
			char aaa[256];
			sprintf(aaa,"src:%s->dest:%s [%s]\n",t_Deliverstr.usernumber,t_Deliverstr.spnumber,t_Deliverstr.messagecontent);                 
			log("deliver",aaa);
			
		}
		
		if(type == 2){ //report			
			CSMGPacket pkt;			        											
			pkt.setPacketType(TYPE_SUBMIT_RECP);		
			unsigned int  repseq = t_Reportstr.sequencenumber3;
			pkt.setPacketSeq(repseq);
			pkt.setAttribute(Attr_GW_Message_Id, INTEGER, &repseq);
			int errcode = (UINT_1)t_Reportstr.errcode;
			pkt.setAttribute(Attr_Error_Code, INTEGER, &errcode);		
			
			//log
			char aaa[64];
			sprintf(aaa,"seq:%d->errcode:%d\n",repseq,errcode);
			log("report",aaa);		
		}
		
	}	
}


void log(char *strname, char *str)
{
    char    temp[50];
	char    filen[512], ftime[30];
	int     fd;

	time_t clock;
	struct tm *tptr;
	time(&clock);
	tptr = localtime(&clock);
	sprintf(temp,"%s%04d%02d%02d", strname, tptr->tm_year+1900, tptr->tm_mon+1, tptr->tm_mday);
	sprintf(ftime,"%02d:%02d:%02d", tptr->tm_hour, tptr->tm_min, tptr->tm_sec);
	
	getcwd(filen, 128);
	strcat(filen, "/log/");
	strcat(filen, temp);

   	if(( fd = open(filen, O_RDWR | O_CREAT, 0666)) < 0){
       	printf(" open log file:%s error\n",filen);
       	return;
    }

   	lseek(fd, 0L, SEEK_END);
   	write(fd, "[", 1);
   	write(fd, ftime, strlen(ftime));
   	write(fd, "]:", 2);
	write(fd, str, strlen(str));
	write(fd, ".\n", 2);
	
	close(fd);
}

unsigned int timestamp()
{
    unsigned int  tmp;
    time_t now;
    time(&now);
    tm *aaa;
    aaa = localtime(&now);
    tmp = ( (aaa->tm_mon+1) * 100000000 + aaa->tm_mday * 1000000
            + aaa->tm_hour * 10000 + aaa->tm_min*100 + aaa->tm_sec );
    return tmp;
}

void daemon()
{
	char tmp[512];
	getcwd(tmp,sizeof(tmp));
	strcat(tmp,"/log");
	
	sprintf(tmp,"%s/stdout.log", tmp);
 	int fd = open(tmp,O_CREAT|O_WRONLY|O_APPEND, 0644);
	if(fd <=0){
		printf("打开log文件失败!\n");
	}

   	pid_t pid;
	
   	if((pid=fork()) == -1){
        printf("系统不能以deamon方式运行,系统退出!\n");
        exit(0);
   	}else if(pid > 0){
      	printf("创建子进程成功，父进程退出!\n");
      	exit(0);
   	}

   	setsid();
   	chdir("/");
   	umask(022);

   	if(fd > 0);{
      // 标准输出重定向
      dup2(fd, STDOUT_FILENO);
      // 错误输出重定向
      dup2(fd, STDERR_FILENO);
      close(fd);
   	}
   	return;
}

void read_cfg(struct cfg_data *cfg)
{
	//默认值
	strcpy(cfg->corpid,"2232");
	strcpy(cfg->localip,"192.168.100.98");
	cfg->localport = 8802;
	strcpy(cfg->smgip,"192.168.100.67");
	cfg->smgport = 8801;
	cfg->srcnode = 390000;
	strcpy(cfg->loginname,"openet");
	strcpy(cfg->passwd,"openet");	
	
	GetString("protocol", "corpid", cfg->corpid, cfgfile);
	GetString("protocol", "localip", cfg->localip, cfgfile);
	cfg->localport = GetInt("protocol", "localport", cfgfile);
	GetString("protocol", "smgip", cfg->smgip, cfgfile);
	cfg->smgport = GetInt("protocol", "smgport", cfgfile);
	cfg->srcnode = GetInt("protocol", "srcnode", cfgfile);
	GetString("protocol", "loginname", cfg->loginname, cfgfile);
	GetString("protocol", "passwd", cfg->passwd, cfgfile);
}	
void show_cfg(struct cfg_data *cfg)
{
	printf("配置信息:\n");		
				printf("\tchar corpid[6]:%s\n",cfg->corpid);
				printf("\tchar localip[32]:%s\n",cfg->localip);
				printf("\tint  localport:%d\n",cfg->localport);
				printf("\tchar smgip[32]:%s\n",cfg->smgip);
				printf("\tint  smgport:%d\n",cfg->smgport);
				printf("\tint  srcnode:%ld\n",cfg->srcnode);
				printf("\tchar loginname[32]:%s\n",cfg->loginname);
				printf("\tchar passwd[32]:%s\n",cfg->passwd);		
	
}
void show_pip(struct mt_pipe_data *pip)
{
	printf("管道数据:\n");
 				printf("\tchar   VSP_ID[25]:%s\n",pip->VSP_ID);
    			printf("\tchar   Service_Id[25]:%s\n",pip->Service_Id);
				printf("\tint    Fee_User_Type:%d\n",pip->Fee_User_Type);
                printf("\tchar   Fee_Terminal_Id[25]:%s\n",pip->Fee_Terminal_Id);
				printf("\tchar   Fee_Type[10]:%s\n",pip->Fee_Type);
				printf("\tchar   Fee_Code[10]:%s\n",pip->Fee_Code);
				printf("\tint    Data_Type:%d\n",pip->Data_Type);
				printf("\tint    Data_Encode:%d\n",pip->Data_Encode);
				printf("\tint    Mobile_Vendor:%d\n",pip->Mobile_Vendor);
				printf("\tint    Mobile_Model:%d\n",pip->Mobile_Model);
				printf("\tint    Registered_Delivery:%d\n",pip->Registered_Delivery);
				printf("\tint    MOT_Flag:%d\n",pip->MOT_Flag);
				printf("\tchar   SERVICE_NUM[25]:%s\n",pip->SERVICE_NUM);
				printf("\tint    Display_Flag:%d\n",pip->Display_Flag);
				printf("\tchar   DestMobile[25]:%s\n",pip->DestMobile);
				printf("\tchar   Content[256]:%s\n",pip->Content);	
}

void show_submit(struct  sbmit_sgip_data *ptl)
{
	printf("Submit数据:\n");	
 				printf("\tchar   spnumber[25]:%s\n",ptl->spnumber);
                printf("\tchar   chargenumber[25]:%s\n",ptl->chargenumber);
                printf("\tchar   usernumber[25]:%s\n",ptl->usernumber);
                printf("\tchar   corpid[25]:%s\n",ptl->corpid);
                printf("\tchar   service_type[10]:%s\n",ptl->service_type);
                printf("\tUINT_1 fee_type:%d\n",ptl->fee_type);
                printf("\tchar   fee_value[10]:%s\n",ptl->fee_value);                
				printf("\tUINT_1 mo_flag:%d\n",ptl->mo_flag);
				printf("\tUINT_1 report_flag:%d\n",ptl->report_flag);
				printf("\tUINT_1 message_coding:%d\n",ptl->message_coding);
				printf("\tUINT_1 message_type:%d\n",ptl->message_type);
				printf("\tUINT_4 message_length:%d\n",ptl->message_length);
				printf("\tchar   message_content[256]:%s\n",ptl->message_content);
}


//其他辅助函数
int makedir(char *path)
{
    char *posi;
    char subdir[512];
  
    struct stat st;
  
    if(*path != '/')
       return -1;
  
    memset(subdir,0x00,sizeof(subdir));
    strcpy(subdir,"/");
    posi = path;
    while(1){
          posi = (char *)strchr(posi+1,(int)'/');
          if(posi != 0){
            strncpy(subdir,path,posi-path);
            if(stat(subdir, &st) < 0)
              if(mkdir(subdir,0755) != 0)
                return -2;
  
          }
          if(posi == 0){
             strcpy(subdir,path);
             if(stat(subdir, &st) < 0)
              if(mkdir(subdir,0755) != 0)
                return -2;
             break;
  
          }
    }
  
    return 0;
}