/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <string.h>
#include <stdio.h> 
#include <stdlib.h>
#include <errno.h>

static char 	name[32];
static char 	value[256];
static char 	writeline[256];
static int 		result=0;

void cutcomment(char* const text);	
void cutspaces(char* const text);

int	getsubparam(const char* const parameter, const int n, 
                char* const subparam, int c); 

char *ParseToDelimeter (char *str, char Delimeter);

int splitline(const char* const source, 
              char* const name, const int size_name,
	      	  char* const value, const int size_value);

int gotosection(FILE* file, const char* const name);

int getline(FILE* file, char* const name, const int size_name,
	    	char* const value, const int size_value);


int GetInt(char *AppName, char *KeyName, char *FileName);
/*
Return:
	 0: Ok
	-1:	FileName Not Exist
	-2:	AppName	Not Exist
	-3:	KeyName	Not Exist
	-4: Other 
*/
int GetString(char *AppName, char *KeyName, char *ReturnString, char *FileName);


char* ParseToDelimeter (char *str, char Delimeter)
{
    char Tmp[256];
	char c;
	int i = 0;

	c = str[i];
	while(c != Delimeter && c != '\n' && c != EOF) 
	{
		Tmp[i] = c;
		i++;
		c = str[i];
	}
	if(c == '\n')
		return NULL;
	Tmp[i] = '\0';
	if (!strcmp(Tmp, "NULL"))
	   	return NULL;
	return (strdup(Tmp));

}

void cutcomment(char* const text) 
{
  	char	*cp;
  	int 	laenge;

  	cp=strchr(text,'#');
  	if (cp!=0)
    	*cp=0;

  	cp=strchr(text,';');
  	if (cp!=0)
    	*cp=0;

  	laenge=strlen(text);
  	while( (laenge>0)&&(text[laenge-1]<=' ') )
  	{
    	text[laenge-1]=0;
    	laenge--;
  	}
}

void cutspaces(char* const text) 
{
  	int 	i, count, length, omitted;
	
  	count=0;
  	while( (text[count]!=0)&&(text[count]==0x20||text[count]==0x09) )
    	count++;

  	omitted=0;
  	length=strlen(text);

  	for (i=0; i<=(length-count); i++)
    	if (text[i+count]=='\r')
      		omitted++;
    	else
      		text[i-omitted]=text[i+count];

  	length=strlen(text);
  	while( (length>0)&&(text[length-1]==0x09||text[length-1]==0x20) )
  	{
    	text[length-1]=0;
    	length--;
  	}
}


int getsubparam(const char* const parameter, const int n, 
				char* const subparam, int c)
{
  	int 	j;
  	char	*cp;
  	char	*cp2;
  	char 	tmp[32];
  	int 	size;

  	cp=(char*)parameter;
  	subparam[0]=0;

  	for (j=1; j<n; j++)
  	{
    	if( !strchr(cp, c) )
      		return 0;
    	cp=strchr(cp,c)+1;
  	}

  	cp2=strchr(cp,c);
  	if (cp2)
    	size=cp2-cp;
  	else
    	size=strlen(cp);
  	
	strncpy(subparam, cp, size);
  	subparam[size]=0;
  	cutspaces(subparam);
  	return 1;
}

int splitline(const char* const source, 
              char* const name, const int size_name,
	      char* const value, const int size_value)
{
  	char* equalchar;
  	int n;
  	equalchar=strchr(source,'=');
  	value[0]=0;
  	name[0]=0;
  	if (equalchar)
  	{
    	strncpy(value,equalchar+1,size_value);
    	value[size_value]=0;
    	cutspaces(value);
    	n=equalchar-source;
    	if (n>0)
    	{
      		if (n>size_name)
        		n=size_name;
      		strncpy(name,source,n);
      		name[n]=0;
      		cutspaces(name);
      		return 1;
    	}
  	}
  	return 0;
}

int gotosection(FILE* file, const char* const name)
{
  	char line[256];
	char newname[128];
  	int  Length;

  	fseek(file,0,SEEK_SET);
	sprintf(newname, "[%s]", name);

  	while (fgets(line,sizeof(line),file))
  	{
    	cutcomment(line);
    	Length=strlen(line);
	
    	if (Length>2)
        	if (strncmp(line, newname, strlen(newname))==0)
	  			return 1;
/*
    	if (Length>2)
      		if ((line[0]=='[') && (line[Length-1]==']'))
        		if (strncmp(line+1,name,Length-2)==0)
	  				return 1;
*/

  	}
  	return 0;
}

int getline(FILE* file, char* const name, const int size_name,
	    char* const value, const int size_value)
{
  	char line[256];
  	int Length;
  
  	while (fgets(line,sizeof(line),file))
  	{
    	cutcomment(line);
    	Length=strlen(line);
    	if (Length>2)
    	{
      		if ((line[0]=='[') && (line[Length-1]==']'))
        		return 0;
      		else
        		if (splitline(line,name,size_name,value,size_value)==0)
				{
	  				strncpy(value,line,size_value);
	  				value[size_value]=0;
	  				return -1;
				} else
	  				return 1;
    	}
  	}
  	return 0;
}

/*
Return:
	 0: Ok
	-1:	FileName Not Exist
	-2:	AppName	Not Exist
	-3:	KeyName	Not Exist
	-4: Other 
*/

int GetString(char *AppName,char *KeyName,char *ReturnString,char *FileName)
{

	FILE *IniFile;

	memset(ReturnString, 0, strlen(ReturnString));

	IniFile=fopen(FileName,"r");

	if( IniFile==NULL)
	{ 
	 	if( errno==ENOENT )
		{
			return -1; 
		}
	}
	if( AppName==NULL )
	{
 		result=getline(IniFile,name,sizeof(name),value,sizeof(value));
		while( result==1 )
		{
			if (strcmp(name, KeyName)==0)
			{
				fclose(IniFile);
		   		strcpy(ReturnString, value);
				return 0;
			}

			result=getline(IniFile,name,sizeof(name),value,sizeof(value));
		}
		if( result==0 )
		{
			fclose(IniFile);
			return -3;
		}
	}else{
		if( gotosection(IniFile,AppName) )
		{
			result=getline(IniFile,name,sizeof(name),value,sizeof(value));
			while( result==1 )
			{
				if(strcmp(name, KeyName)==0)
				{
					fclose(IniFile);
		   			strcpy(ReturnString, value);
					return 0;
				}
				result=getline(IniFile,name,sizeof(name),value,sizeof(value));
			}
			if( result==0 )
			{
				fclose(IniFile);
				return -3;
			}
		}else{
			fclose(IniFile);
			return -2;
	 	}
	}
}

int GetInt(char *AppName,char *KeyName, char *FileName)
{
	int		n, n1, n2;
	FILE 	*IniFile;

	IniFile=fopen(FileName,"r");

	if( IniFile==NULL)
	 	if( errno==ENOENT )
			return -1; 

	if( AppName==NULL )
	{
 		result=getline(IniFile,name,sizeof(name),value,sizeof(value));
		
		while( result==1 )
		{
			if (strcmp(name, KeyName)==0)
			{
				fclose(IniFile);

				if( strlen(value)<10 )
					return atoi(value);
				else
					return -1;

			}

			result=getline(IniFile,name,sizeof(name),value,sizeof(value));
		}
		if( result==0 ){
			fclose(IniFile);
			return -1;
		}
	}else{
		if( gotosection(IniFile,AppName) )
		{
			result=getline(IniFile,name,sizeof(name),value,sizeof(value));

			while( result==1 )
			{
				if (strcmp(name, KeyName)==0)
				{
					fclose(IniFile);

					if( strlen(value)<10 )
						return atoi(value);
					else
						return -1;
				}
				result=getline(IniFile,name,sizeof(name),value,sizeof(value));
			}
			if( result==0 )
			{
				fclose(IniFile);
				return -1;
			}
		} else {
			fclose(IniFile);
			return -2;
	 	}
	}
}

/* End */

