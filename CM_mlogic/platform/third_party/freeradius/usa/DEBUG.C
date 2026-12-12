#include <stdarg.h>
#ifndef MAX
#define MAX 10240
#endif
int StrUnite(char *buffer,char *format,...)
{
	int flag=0,fpos=0,bpos=0,d,len=0;
	char *s,c,tmpbuff[10]={0,};
	va_list ap;
	va_start(ap,format);
	while(*format){
		switch(*format){
			case 's':
				s=va_arg(ap,char *);
				strcpy(buffer+bpos,s);
				len=strlen(s);
				bpos=bpos+len;
				break;
			case 'c':
				c=(char)va_arg(ap,int);
				buffer[bpos]=c;
				bpos=bpos+1;
				break;
			case 'd':
				d=va_arg(ap,int);
				memset(tmpbuff,0,sizeof(tmpbuff));
				sprintf(tmpbuff,"%d",d);
				strcpy(buffer+bpos,tmpbuff);
				bpos=bpos+strlen(tmpbuff);
				break;
			default:
				buffer[bpos]=*format;
				bpos=bpos+1;
		}
		format=format+1;
	}
	return strlen(buffer);	
}
