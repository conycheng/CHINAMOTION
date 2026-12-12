/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef CFG_TOOLS_H__
#define CFG_TOOLS_H__

#include <string.h>
#include <stdio.h> 
#include <stdlib.h>
#include <errno.h>

extern char 	name[32];
extern char 	value[256];
extern char 	writeline[256];
extern int 	result;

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


#endif

