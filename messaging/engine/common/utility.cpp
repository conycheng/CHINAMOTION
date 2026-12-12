/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/VarHouse.h"
#include "../include/ServiceKey.h"
#include "../include/utility.h"

extern "C" {
#include <sys/stat.h>
#include <sys/types.h>
#include <fcntl.h>
#include <unistd.h>
#include <time.h>
#include <sys/file.h>
}


/************************************************
    工具类
************************************************/

int  UTIL::getArraySize(String name)
{//name = "a[128]",return 128.
 //name = "a",return 1.
 //name = "a[]",return -1.表示不确定大下！可能很大。
	int index1 = -1;
	int index2 = -1;
	index1 = name.find_first_of('[');
	index2 = name.find_last_of(']');	
	if(index1 != String::npos && index2 != String::npos && index2-index1>0){
		//如果"[" 到 ']'之间全部是空格,return -1;
		Bool flag = true;
		for(int i=index1+1; i<index2; i++){
		     char c = name.at(i);
		     if(c != ' ')
		         flag = false;
		}
		if(flag)
		   return -1;
		
		//否则里面是数字。   	
		char tmp[32];
		strncpy(tmp,name.c_str()+index1,index2-index1);
		int size = atoi(tmp);
		return size;
	}
   
	return 1;
} 

int  UTIL::getArrayIndex(String name)
{//name = "a[120]",return 120.
 //name = "a",     return 0
 //name = "a[]",   return 0;
 //name = "a[ ]",  return 0;
 //name = "a[0]",  return 0;
 
	int index1 = -1;
	int index2 = -1;
	index1 = name.find_first_of('[');
	index2 = name.find_last_of(']');

	if(index1 !=-1 && index2 !=-1 && index2>index1){
                if(index1+1 == index2) //like "a[]"
                    return 0;
		char tmp[32] = { 0 };
		strncpy(tmp,name.c_str()+index1+1,index2-index1-1);
		return atoi(tmp);
	}
   
	return 0;
}

String UTIL::getArrayBaseName(String name)
{//name = "a[120]",basename = "a" 
        char basename[128];
        memset(basename,0x00,sizeof(basename));
	const char* p1 = name.c_str();           
	int index = -1;
	index = name.find_first_of('[');           
	if(index != -1){
	    strncpy(basename,p1,index);	        
	}else{
	    strcpy(basename,p1);          
	}
	
	return String(basename);
}

Bool UTIL::searchArrayVarName(String name)
{//name = "a[ @xxx]",return true.
     int index1 = -1;
     int index2 = -1;
     index1 = name.find_first_of('[');
     index2 = name.find_first_of(']');
     if(index1 == -1 || index2 == -1 || index2-index1 < 3)
         return false;
     
     String varname = name.substr(index1+1,index2-index1-1);
     
     index1 = varname.find_first_of('@');
     index2 = varname.find_last_of('@');
     if(index1 != index2) //不支持数组多个变量。
        return false;   
         
         
     return true;    
}    

String UTIL::getArrayIndexVarName(String name)
{//name = "a[ @bbb ]",return "bbb", not "@bbb "!
     if(!searchArrayVarName(name))
         return "";
     
     int index1 = name.find_first_of('@');
     int index2 = name.find_first_of(']');
     
     if(index2-index1 <2)
         return "";
         
     string varname = name.substr(index1+1,index2-index1-2);
     
     return varname;        			
}


Bool UTIL::replaceArrayIndex(CVarHouse* pVars,String &src, String &dest)
{ // a[@b]--->a[50]. 
     if(searchArrayVarName(src) == false){
     	return false;
     }
     
     String varname = getArrayIndexVarName(src);
     
     VARTYPE type;
     if(!pVars->isExist(varname,type)){
     	return false;
     }
     
     if(type != XMLINT){
     	return false;
     }
          
     Int index;
     pVars->getVar(varname,index);
     
     String result = String(src); 
     
     char tmp[10];
     sprintf(tmp,"%d",index);
     int index1 = src.find_first_of('[');
     int index2 = src.find_first_of(']');
         
     result = result.replace(index1+1,index2-index1-1,tmp);
     dest = result;
     return true;
}

int UTIL::parseMsg(String &Msg,char chSep,String result[])
{  
  //eg: 假设输入短消息："$$$$CMD$$$PP1$$PP2$PPP3$$$$$"
  //                     0   4  7  0  3 5  89   3        
  //                               1  1 1  11   2
  //注意:
  //	chSep='*',去解析Msg="A" 返回1, result[0] = A
  //	chSep='*',去解析Msg="A*" 返回1, result[0] = A
  //	chSep='*',去解析Msg="A*p" 返回2, result[0] = A, result[1] = p
  //	chSep='*',去解析Msg="A*p*q" 返回3, result[0] = A, result[1] = p, result[2] = q
   if(Msg == "")
      return 0;
      
   if(chSep == '\0')
      return 0;
   	        
   int ppos[1024] = { 0 }; //参数开始位置  
   int plen[1024] = { 0 }; //参数长度
               
   int counts = 0;
   int pos = -1;
   int prepos = -1;
   while(1){
        pos = Msg.find(chSep,pos+1);  
        if(pos == -1)
           break;
        if(pos-prepos >1){  //不是相邻的分隔符.
           ppos[counts] = prepos+1;
           plen[counts] = pos-prepos-1;
           result[counts] = Msg.substr(ppos[counts],plen[counts]);
           counts++;
        }
        prepos = pos;

   }
   //如果最后一个不是Seperate。那么上面的while语句没有找到最后一个参数.
   if(Msg.at(Msg.length()-1) != chSep){
        ppos[counts] = prepos+1;
        plen[counts] = Msg.length()-1-prepos;
        result[counts] = Msg.substr(ppos[counts],plen[counts]);
   	    counts++;   	
   }  	
   
   return counts;
}

Bool UTIL::convertNormal(CVarHouse* pVars, String &src, String &dest)
{

     if(src.find_first_of("@") == String::npos){    
         //dest = src;
         return false; //不是变量. 
     }
      
     String exptmp="";   
     //首先计算出exp的变量名.eg a[@b] -->a[5].
     if(false == UTIL::replaceArrayIndex(pVars, src, exptmp))
     { 
    	  //可能是'@b'的形式.
    	  if(src.at(0) == '@'){
              exptmp = src;    	 		
    	      exptmp = exptmp.substr(1);
    	  }else
    	      return false; 
     }
          
     //现在exptmp ="a[5]", "a"两种形式.
     VARTYPE type;
     if (false == pVars->isExist(exptmp, type)) {        	 
         return false;  //变量没有定义
     }
         
     dest = exptmp;
     	    
     return true;
}
	
Bool UTIL::isMatchKey(String &Msg,ServiceKey &key)
{
    int counts = -1;	
    String result[SM_LENGTH] = { "" };
    counts = parseMsg(Msg,key.seperate,result);
    
	//if(counts==key.paramcounts+1 && result[0]==key.command)
    //   return true;
#ifdef ENABLE_PARAMCOUNTS
    if(counts==key.paramcounts+1){ //如果指令大小写敏感的服务, ServiceKey中的cmd都是存放成小写
#else
    if(counts<=key.paramcounts+1){ //参数个数不精确匹配
#endif    	
       if(result[0] == key.command) //精确匹配.
          return true;
       char cmd[SM_LENGTH] = { 0 };	//精确匹配失败就变小写匹配
       strcpy(cmd, result[0].c_str());
       for(int i=0;i<strlen(cmd);i++) 
       {
       		if(cmd[i]=='\0') break; 
       		cmd[i] = tolower(cmd[i]);
       }
       if(strcmp(cmd,key.command) == 0) //小写匹配
			return true;
    }		   
    return false;   
}	


int  UTIL::getInputVarList(String &exp, String result[])
{//取出一条SQL语句中的带入参数变量表达式.   
 //exp = "select name @name,record @record from mytable where aa =  @myaa and bb = @mybb"
 //    = "update mytable set record=@record where aa =  @myaa and bb = @mybb"
 //    = "insert into mytable (record, name) values(@record, @name) 
 //    = "insert into mytable (record, name) select arecode, aname from atable where ....
 //变量的形式有：@a,a[3],a[@b],a[],a[ ].
 //目前只支持 @a 这一种形式.

   char chLab = '@'; //变量标识符号
                  
   int counts = 0;
   int posbegin = -1;
   int posend = -1;

   //if((posend = exp.find("from")) == -1)  posend =  exp.find("FROM"); //如果有"from"或者"FROM"就从其后开始找.
   if(posend == -1)  posend = exp.find("insert");
   if(posend == -1)  posend = exp.find("INSERT");
   if(posend == -1)  posend = exp.find("update");
   if(posend == -1)  posend = exp.find("UPDATE");
   if(posend == -1)  posend = exp.find("delete");
   if(posend == -1)  posend = exp.find("DELETE");
   
   if(posend == -1)  posend = exp.find("from");
   if(posend == -1)  posend = exp.find("FROM"); //如果有"from"或者"FROM"就从其后开始找.
   
   while(1){
        posbegin = exp.find(chLab,posend+1);  
        if(posbegin == -1)
           break;
        int pos1 = exp.find(',',posbegin+2); //变量至少是"@a ".所以加2
        int pos2 = exp.find(' ',posbegin+2); //变量至少是"@a ".所以加2
        int pos3 = exp.find(')',posbegin+2); //变量至少是"@a ".所以加2
        if(pos1==-1 && pos2==-1 && pos3==-1)
           posend = -1;
        else{                      
           if(pos1 == -1) pos1 = 1000000;
           if(pos2 == -1) pos2 = 1000000;
           if(pos3 == -1) pos3 = 1000000;
           posend = MIN(MIN(pos1,pos2),pos3);
        }   
              
        if(posend == -1){ //最后一个变量
           result[counts] = exp.substr(posbegin);
           counts++;
           break;	
        }	
        result[counts] = exp.substr(posbegin,posend-posbegin);
        counts++;
       
        posbegin = posend;

   }	
   
   return counts; 
    
}

int    UTIL::getOutputVarList(String &exp, String result[])
{
//取出一条select 与 from之间的变量表达式.   
 //exp = "select name @name,record @record from mytable where aa =  @myaa and bb = @mybb"
 //变量的形式有：@a,a[3],a[@b],a[],a[ ].
 //目前只支持 @a 这一种形式.

   char chLab = '@'; //变量标识符号
                  
   int counts = 0;
   int posbegin = -1;
   int posend = -1;
   int posstop = -1;
   if((posstop = exp.find("from")) == -1)  posstop = exp.find("FROM");
   if((posend = exp.find("select")) == -1)  posend =  exp.find("SELECT"); //从"select"或者"SELECT"开始找.
   while(1){
        posbegin = exp.find(chLab,posend+1);  
        if(posbegin == -1 || posbegin > posstop) //找到了from以后的变量.
           break;
        int pos1 = exp.find(',',posbegin+2); //变量至少是"@a ".所以加2
        int pos2 = exp.find(' ',posbegin+2); //变量至少是"@a ".所以加2
        
        if(pos1==-1 && pos2==-1 )
           break;
        else{                      
           if(pos1 == -1) pos1 = 1000000;
           if(pos2 == -1) pos2 = 1000000;
          
           posend = MIN(pos1,pos2);
        }   
              	
        result[counts] = exp.substr(posbegin,posend-posbegin);
        counts++;
       
        posbegin = posend;

   }	
   
   return counts; 
}	

int    UTIL::removeSelectVar(String &exp,String removeList[],int size)
{
   int counts = 0;	
   int pos = -1;
   for(int i=0; i<size; i++){    	
       pos = exp.find(removeList[i]);
       if(pos != -1){
          exp.erase(pos,removeList[i].length());
          counts++;
       }   
   }	
   
   return counts;
}	

String UTIL::ltrim(String &s)
{
    return s;	
}

String UTIL::rtrim(String &s)
{
    return s;	
}

String UTIL::alltrim(String &s)
{
    return s;	
}

void UTIL::encode(char *dst, const char *src, int srclen) 
{
  unsigned char ch,chtmp;
  int i = 0;
  while (i<srclen) {
     ch = (unsigned char)src[i];
     chtmp = ch >> 4;
     sprintf(&dst[i*2],"%x", chtmp&0x0F);
     sprintf(&dst[i*2+1],"%x", ch&0x0F);
     i = i+1;
  }
}

/* 2 bytes --> 1 byte: HEX -> CHAR */

void UTIL::decode(char *dst, const char *src, int srclen) 
{

  int i,j;

  unsigned char b2[3] = { 0 };

  i = 0;
  j = 0;
  while (i<srclen) {
     b2[0] = (unsigned char)src[i];
     b2[1] = (unsigned char)src[i+1];
     sscanf((char*)b2, "%x", (unsigned int*)&dst[j]); 
     i = i+2;
     j = j+1;
  }
  
}

int  UTIL::getCurYear()
{
    time_t    clock;
    struct tm *tmtime;
  
    time( &clock );
    tmtime = localtime( &clock );
    
    return tmtime->tm_year;
}
	
int  UTIL::getCurMonth()
{
    time_t    clock;
    struct tm *tmtime;
  
    time( &clock );
    tmtime = localtime( &clock );
    
    return tmtime->tm_mon;	
}
	
int  UTIL::getCurDay()
{
    time_t    clock;
    struct tm *tmtime;
  
    time( &clock );
    tmtime = localtime( &clock );
    
    return tmtime->tm_mday;	
}
	
int  UTIL::getCurHour()
{
    time_t    clock;
    struct tm *tmtime;
  
    time( &clock );
    tmtime = localtime( &clock );
    
    return tmtime->tm_hour;	
}
	
int  UTIL::getCurMinute()
{
    time_t    clock;
    struct tm *tmtime;
  
    time( &clock );
    tmtime = localtime( &clock );
    
    return tmtime->tm_min;	
}
	
int  UTIL::getCurSecond()
{
    time_t    clock;
    struct tm *tmtime;
  
    time( &clock );
    tmtime = localtime( &clock );
    
    return tmtime->tm_sec;	
}
	
Date UTIL::getCurDate()
{
    return CDate::getCurrentTime();
}	
    
Bool UTIL::lock_pid()
{  
   const char* file = g_PID_FILE.c_str();	

   int fd = open(file, O_WRONLY|O_CREAT, 0644);
   if(fd <= 0){  
       printf("\t不能打开进程锁文件！\n");	      
       return false;
   }
   
   char tmp[32] = { 0 };
   sprintf(tmp,"%d",(int)getpid());

   int rtn = 0;
#define _EN_FLOCK   
#ifdef  _EN_FLOCK
   rtn = flock(fd,LOCK_EX|LOCK_NB);
   if(rtn == 0){
      write(fd,tmp,strlen(tmp));	
      return true;
   }   
   
#else
   struct flock    lock;  
   lock.l_type = F_WRLCK;    /* F_RDLCK, F_WRLCK, F_UNLCK */  
   lock.l_start = 0;         /* byte offset, relative to l_whence */  
   lock.l_whence = SEEK_SET; /* SEEK_SET, SEEK_CUR, SEEK_END */  
   lock.l_len = 0;           /* #bytes (0 means to EOF) */   
   rtn = fcntl(fd, F_SETLK, &lock);
   if(rtn >= 0){   
   	write(fd,tmp,strlen(tmp));
   	if((rtn = fcntl(fd, F_GETFD, 0)) < 0){   
             return false;
        }     
        rtn |= FD_CLOEXEC;  
        fcntl(fd, F_SETFD, rtn);    
        return true;
   }
#endif
         
   return false;
}	



void  UTIL::daemon()
{
   char tmp[512];
   makedir((char*)g_SMPLOG_PATH.c_str());
   sprintf(tmp,"%s/stdout.log",g_SMPLOG_PATH.c_str());
   int fd = open(tmp,O_CREAT|O_WRONLY|O_APPEND, 0644);
   if(fd <=0){
       WARN("打开%s文件失败",tmp);
   }
   	
   pid_t pid;

   if((pid=fork()) == -1){
      WARN("系统不能以deamon方式运行,系统退出!");	
      exit(0);
   }else if(pid > 0){ 
      WARN("创建子进程成功，父进程退出!");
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

int UTIL::makedir(char *path)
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
int UTIL::pri_atoi(const char *p)
{//eg: p = "   HEX(88)  ";
	
	int len = strlen(p);
	if(len <= 5)
	    return atoi(p);
	    
	int i=0;
	while(*(p+i) == ' '){
		i++;
		if(i>=len)
			break;
	};
	
	if(strncmp((char*)(p+i),"HEX(",4) != 0)
	    return atoi((char*)(p+i));
	    
	int j=i+4;
	int k = j;
	while(*(p+k) != ')'){
		k++;
		if(k>=len)
		   break;		
	}    
	if(k >= len){ //not found.
		return 0;
	}
	
	char tmp[128] = { 0 };
	memcpy(tmp, p+j, k-j);
	
	int result = 0;
	sscanf(tmp,"%x", &result);
	
	return result;
}	

unsigned int UTIL::seq = 0;
unsigned int  UTIL::seqmaker(unsigned int highbit,unsigned int random)
{ //seq字节意义：[flag]xxxxxxx xxxxxxxx xxxxxxxx xxxxxxxx  
	 unsigned int myrand;
	 unsigned int result;
	 if(highbit > 0){
	    seq++;
	    myrand = seq;
	    result = 1;
	 }else{
	    myrand = random;
	    result = 0;
	 }
	         
     result <<= 31;  	 
  	 result = result | myrand;
  	 return result;
}
