/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * 来源说明 / Provenance:
 *   本文件是 CMMAIL 邮件系统历史归档中的 UNIX C / CGI 参考程序。
 *   原始代码出自外部 BBS 系统（www.sti.jnu.edu.cn，BBSID "STI"），作者不详；
 *   China Motion IT Ltd.（润迅）仅作历史归档保存，不主张原始代码著作权。
 *
 * 安全警示 / Security notice:
 *   该代码存在缓冲区溢出、格式化字符串、路径遍历与 XSS 等已知高危缺陷，
 *   仅供历史研究与取证，禁止编译、部署或直接复用。
 */

#include <unistd.h>
#include <stdlib.h>
#include <ctype.h>
#include <utime.h>
#include <stdio.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>
#include <string.h>
#include <malloc.h>
#include <time.h>
#include <dirent.h>

#define HEADER_TAG_SIZE 	11
#define HEADER_TAG_NEWSIZE 	8
#define HEADERSIZE      	80
/* must be greater than HEADER_TAG_SIZE+TITLELEN */

#define PAGEPOSTNUM 10

// 32-bit unsigned
typedef unsigned LONG;
// 16-bit unsigned
typedef unsigned short SHORT;

//typedef long  LONG;
//typedef short SHORT;

#define NAMELEN		12
#define PATHLEN		80
#define ADDRLEN		99
#define TITLELEN	63

/* flags for HEADER structures */
#define FILE_UNREAD	0x1
#define FILE_MARKED	0x2
#define FILE_BINARY     0x4
#define FILE_LOCAL      0x8    /* local save articel */

#define S_OK		0
#define S_SYSERR	1
#define S_DENIED	2
#define S_NOTFOUND	3
#define S_EXISTS	4
#define S_INVALID       5
#define S_FULL          6
#define S_NOUPDATE      7
#define S_DISABLED      8
#define S_UNAVAILABLE   9
#define S_ILLEGAL       10
#define S_TEMPFAIL      11

#define MARKED_FILE_MODE 1

#define BBSID "STI"

typedef char ADDR[ADDRLEN+1];
typedef char NAME[NAMELEN+1];
typedef char PATH[PATHLEN+1];
typedef char TITLE[TITLELEN+1];

typedef struct _HEADER {
  SHORT fileid;
  ADDR  owner;    // maybe the owner is not local user
  TITLE title;
  SHORT flags;
  long  size;
  long  mtime;
} HEADER;

typedef struct _CFNODE {   /* cached file node */
  SHORT  fileid;
  SHORT  flags;
  LONG   size;
  time_t mtime;
} CFNODE;

#define BBS_MAX_FILES  3900
#define BBSHOME "/export/home/bbs/"

typedef struct _CFNODE   *CFLIST;  /* implemented as array */

#define BCACHE_DIR ".bcache"

int extern_util=0;
int colorflag;

SHORT hex2SHORT(char *str)
{
  char c;
  int i;
  SHORT val = 0;
  for (i=0; i<4; i++) {
    val <<= 4;
    c = tolower(str[i]);
    if (c >= '0' && c <= '9') val += (c-'0');
    else if (c >= 'a' && c <= 'f') val += (c-'a'+10);
    else return 0;
  }
  return val;
}

get_cachefile(char *bname,char *buf)
{   struct stat stbuf;
    if(stat(BCACHE_DIR, &stbuf)==-1)
    mkdir(BCACHE_DIR, 0755);

    /* added by joechen at May 8, 1995 */
    if(extern_util)
      sprintf(buf, "%s/%s/%s", BBSHOME, BCACHE_DIR, bname);
    else
      /* */
      sprintf(buf, "%s/%s", BCACHE_DIR, bname);
      if(stat(buf, &stbuf)==-1)
	return 0;
      else
	return 1;
}

char *SHORTcpy(char *str,SHORT sval)
{
  char nbuf[5];
  sprintf(nbuf, "%04x", sval);
  memcpy(str, nbuf, 4);

  return (str+4);
}

void fileid_to_fname(char *dir,short fileid,char *fname)
{
  char *eodir;
  strcpy(fname, dir);
  strcat(fname, "/");
  eodir = fname+strlen(fname);
  SHORTcpy(eodir, fileid);
  eodir[4] = '\0';
}

void strip_trailing_space(char *str)
{
  char *eos;
  if (str == NULL || *str == '\0') return;
  eos = str+strlen(str)-1;
  while (eos >= str && isspace(*eos))
    *eos-- = '\0';
}

checkcolor(char *buf)
{
   char *strp,*strp1;
   char color[10];
   char tmp[256];

   strcpy(tmp,"");
   strp1 = buf;

   while ((strp=strchr(strp1,'\x1B')) != NULL) {
       strncpy(color,strp+1,4);
       if (strncmp(color,"[30m",4) == 0 ) {
	 *strp = '\0';
	 strcat(tmp,strp1);
	 if (colorflag != 0) strcat(tmp,"</font>");
	 strcat(tmp,"<font color=\"black\">");
	 strp1 = strp + 5;
	 colorflag = 1;
	 if (*strp1 == '\0') break;
       } else
	 if (strncmp(color,"[31m",4) == 0 ) {
	   *strp = '\0';
	   strcat(tmp,strp1);
	   if (colorflag != 0) strcat(tmp,"</font>");
	   strcat(tmp,"<font color=\"red\">");
	   strp1 = strp + 5;
	   colorflag = 1;
	   if (*strp1 == '\0') break;
	 } else
	 if (strncmp(color,"[32m",4) == 0 ) {
	   *strp = '\0';
	   strcat(tmp,strp1);
	   if (colorflag != 0) strcat(tmp,"</font>");
	   strcat(tmp,"<font color=\"green\">");
	   strp1 = strp + 5;
	   colorflag = 1;
	   if (*strp1 == '\0') break;
	 } else
	 if (strncmp(color,"[33m",4) == 0 ) {
	   *strp = '\0';
	   strcat(tmp,strp1);
	   if (colorflag != 0) strcat(tmp,"</font>");
	   strcat(tmp,"<font color=\"yellow\">");
	   strp1 = strp + 5;
	   colorflag = 1;
	   if (*strp1 == '\0') break;
	 } else
	 if (strncmp(color,"[34m",4) == 0 ) {
	   *strp = '\0';
	   strcat(tmp,strp1);
	   if (colorflag != 0) strcat(tmp,"</font>");
	   strcat(tmp,"<font color=\"darkblue\">");
	   strp1 = strp + 5;
	   colorflag = 1;
	   if (*strp1 == '\0') break;
	 } else
	 if (strncmp(color,"[35m",4) == 0 ) {
	   *strp = '\0';
	   strcat(tmp,strp1);
	   if (colorflag != 0) strcat(tmp,"</font>");
	   strcat(tmp,"<font color=\"hotpink\">");
	   strp1 = strp + 5;
	   colorflag = 1;
	   if (*strp1 == '\0') break;
	 } else
	 if (strncmp(color,"[36m",4) == 0 ) {
	   *strp = '\0';
	   strcat(tmp,strp1);
	   if (colorflag != 0) strcat(tmp,"</font>");
	   strcat(tmp,"<font color=\"blue\">");
	   strp1 = strp + 5;
	   colorflag = 1;
	   if (*strp1 == '\0') break;
	 } else
	 if (strncmp(color,"[37m",4) == 0 ) {
	   *strp = '\0';
	   strcat(tmp,strp1);
	   if (colorflag != 0) strcat(tmp,"</font>");
	   strcat(tmp,"<font color=\"white\">");
	   strp1 = strp + 5;
	   colorflag = 1;
	   if (*strp1 == '\0') break;
	 } else {
	     *strp = '\0';
	     strcat(tmp,strp1);
	     if (strncmp(color,"[37;40m\x1B[0m",4) == 0 )
	       strp1 = strp + 12;
	     else
	       strp1 = strp + 5;
	     if (*strp1 == '\0') break;
	   }
     }
     strcat(tmp,strp1);
     strcpy(buf,tmp);
}

checklink(char *buf,char *link)
{
   char *strp,*strp1,*strp2;
   char tmp[256];

   strcpy(tmp,"");
   strp = buf;

   while ((strp1=strstr(strp,link)) != NULL) {
     if ((strp2=strchr(strp1,' ')) != NULL) {
       strncat(tmp,strp,strp1-strp);
       strcat(tmp,"<A HREF=\"");
       *strp2='\0';
       strcat(tmp,strp1);
       strcat(tmp,"\" >");
       strcat(tmp,strp1);
       strcat(tmp,"</A> ");
       strp = strp2+1;
     } else {
	 strncat(tmp,strp,strp1-strp);
	 strcat(tmp,"<A HREF=\"");
	 strncat(tmp,strp1,strlen(strp1)-1);
	 strcat(tmp,"\" >");
	 strncat(tmp,strp1,strlen(strp1)-1);
	 strcat(tmp,"</A>");
	 strp = "\n";
	 break;
       }
   }
   strcat(tmp,strp);
   strcpy(buf,tmp);
}


/* var : boardname postnum */
int main()
{
  int    i;
  int    postnum;
  char   fname[PATHLEN+1];
  char   pathname[PATHLEN+1];
  char   boardname[80];
  char   numstring[80];
  char   QueryString[80];
  char   *inp,*inp1;
  char   buf[HEADERSIZE+20];
  char   tmp[HEADERSIZE+20];
  char   color[10];
  int    colorflag;
  char   *strp,*strp1;
  FILE   *fp;

  printf("Content-type: text/html\n");
  printf("\n");
  printf("<html>\n");
  printf("<head>\n");
  printf("<title>阅读文章</title>\n");
  printf("</head>\n");
  printf("<body BACKGROUND=\"http://www.sti.jnu.edu.cn/icons/back439.gif\">\n");

  if (getenv("QUERY_STRING") != NULL) {
      strcpy(QueryString,getenv("QUERY_STRING"));

      if (QueryString[0] != '\0') {

	 inp = QueryString;
	 inp1 = strchr(inp,'&');

	 if (inp1 != NULL ) {

	    *inp1 = '\0';
	    strcpy(boardname,inp);
	    inp = inp1+1;
	    strcpy(numstring,inp);

	    postnum = atoi(numstring);

	    strcpy(pathname,"/export/home/bbs/boards/");
	    strcat(pathname,boardname);           
	    printf("<pre>\n");

	    fileid_to_fname(pathname,postnum,fname);

	    fp = fopen(fname, "rt");
	    if (fp == NULL) {
	       printf("\n 本文不存在!!! \n");
	       return S_SYSERR;
	    }
	    printf("<p> <A HREF=\"http://www.sti.jnu.edu.cn/cgi-bin/postform?%s&%d\"> 回复文章 </A> </p> <p>\n",boardname,postnum);
            if (fgets(buf, 256, fp)) {
               printf("  ");
               printf("<B>%s</B>",buf);
            }
            if (fgets(buf, 256, fp)) {
               printf("  ");
               printf("<B>%s</B>",buf);
            }
            if (fgets(buf, 256, fp)) {
               printf("  ");
               printf("<B>%s</B>",buf);
	    }

	    colorflag = 0;
	    while(fgets(buf, 256, fp) ) {
		/* display the string */
		printf("  ");
		checkcolor(buf);
		checklink(buf,"http://");
		checklink(buf,"ftp://");
		printf(buf);
	    }

	    if (colorflag == 1)
	       printf("</font>");

	    fclose(fp);

	    //printf("QueryString:%s",QueryString);
	    printf("\n</pre>\n");
	    printf("</body>\n");
	    printf("</html>\n");

	  }
      }
  }
  return 1;
}
