/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include<stdio.h>
#include <dirent.h>

#include <iostream.h>
#include <fstream.h>

#include "log.h"

void ReadAllFiles(string dirname)
{
	DIR* dirp;
	struct dirent* direntp;
	dirp = opendir( dirname.c_str() );
	
	string fName;

	string obj;
	string firstname;
	string extname;


	if( dirp != NULL )
	{
		for(;;)
		{
			direntp = readdir( dirp );
			if( direntp == NULL ) break;
			obj = direntp->d_name;

			if(obj.length() < 9)
				continue;

			firstname = obj.substr(0,5);
			extname = obj.substr(obj.length () - 3,3);

			if(firstname == "smmid" && extname == "err")
			{
				fName = direntp->d_name;
				fName = dirname + "/"+ fName;
//				Common::log(Common::mode,"insert","File Name is : %s",fName.c_str());
//				AddQueueToTail(fName);
			
				ifstream fp(fName.c_str());
				char buffer[1024];
				memset(buffer,0,1024);
				fp.getline(buffer,1024);
				if(strlen(buffer) <= 0)
				{
					fp.close();
					continue;
				}
				fp.close();
				string erase;
				erase = "rm " + fName;
				system(erase.c_str());
				Log::log("ext1k",buffer);

			}
		}
		closedir( dirp );
		free(direntp);
	}
}


int main(char* args[],int argc)
{
 char dirname[1024];
 memset(dirname,0,1024);
 FILE* fp = fopen("base.ini","rb");
 fread(dirname,1,1024,fp);
 fclose(fp);

 ReadAllFiles(dirname);
 return 0;
}

