/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "server.h"
#include <iostream.h>
#include "um.h"
#include<sys/param.h>
#include<sys/types.h>
#include<sys/param.h>

extern bool getResponse(int sd,char * buffer,long buflen);
#define MAXFD			164
#define TRANSFER_BUFFER_SIZE	10000
#define ACCEPT                  0
#define DENY                    1
#define DEFAULT_DENY            2
#define NO_RULE                 3

string SERVICE_PATH1("../svc");

bool LoadXML(string& service_path,char *srcport)
{
#ifdef _USE_XML_
 TiXmlDocument doc( "conf.xml" );
 bool loadOkay = doc.LoadFile();

 if ( !loadOkay )
 {
 printf( "Could not load test file 'conf.xml'. Error='%s'. Exiting.\n",
 doc.ErrorDesc() );
 exit( 1 );
 }

 TiXmlNode* node = 0;
 TiXmlElement* todoElement = 0;
 TiXmlElement* itemElement = 0;


 node = doc.FirstChild( "conf" );
 assert( node );
 todoElement = node->ToElement();
        assert( todoElement  );

        node = todoElement->FirstChildElement();
        assert( node );
        itemElement = node->ToElement();

        while(1)
        {
                assert( itemElement  );

                string value = itemElement->Value();

                if(value == "svc")
                {
                        service_path = *itemElement->Attribute("path");
                        cout << service_path << endl;
                        break;
                }
        }
#else
	char path[1024];
	FILE* fp=fopen("conf.ini","r");
	fscanf(fp,"%s",path);
	fscanf(fp,"%s",srcport);
	fclose(fp);
	service_path = path;
#endif
}

struct proxy_t
{
  int fd;
  struct sockaddr SockClient;
};

char *destip;
char *destport;

void
Close (int descriptor)
{
  if (close (descriptor) == -1)
    syslog (LOG_ERR, "Close problems %m");
  else
    cout << "socket ( " << descriptor << " ) was closed!" << endl;
}


int
GetLargestSocket (int sd1)
{
  return (sd1 + 1);
}

#define SIZE_CHAR sizeof(char)
#define SIZE_LONG sizeof(long)

bool WriteACK(int sd,char err,char type,char* msg,long length)
{

	char * cc = new char[length + 2];
	memset(cc,0,length + 2);
	memcpy(&cc[2],msg,length);
	length += 2;
	cc[0] = err;
	cc[1] = type;
	long len;

//	if(cc[0] == 'C' && cc[1] == 1)
//	{
//		send(sd,cc,length,0);	
//
//	}
//	else
	{
	long m,r;
	m = length / 1024;
	r = length % 1024;
	for(int i = 0; i < m ;i++)
	{
		send(sd,&cc[i*1024],1024,0);
	}
	if(r > 0)
	send(sd,&cc[m*1024],r,0);

	cout << "!Socket Write Data Length = " << m* 1024 + r << endl;
	delete []cc;
	}

	return true;
}

void *
proxy (void *ptr)
{
  struct proxy_t *pt;
  int sd;
//  char buf[TRANSFER_BUFFER_SIZE];
  int nbytes;
  fd_set rset;
  int selectval;
  int iMaxSocket;
  sockaddr_in address;

  pt = (struct proxy_t *) ptr;
  sd = pt->fd;
 // memcpy (&address, &ptr->SockClient, sizeof (address));
  free (ptr);

#define MAXLEN 1024  
   long length = MAXLEN;
char *buffer = new char[length];
char *bufFile = NULL;
long lenFile;
  bool bFileTran = false;

	long mRead = 0;
	long cc;
	
	FILE* fp = NULL;
	char fName[1024];
 string fullAFName(SERVICE_PATH1);
 string fullFName;

  iMaxSocket = GetLargestSocket (sd);
  for (;;)
  {
      	FD_SET (sd, &rset);
      	selectval = select (iMaxSocket, &rset, NULL, NULL, NULL);
      	if (selectval == -1)
	{
	  syslog (LOG_ERR, "select(): %m");
	  break;
	}

      	if (FD_ISSET (sd, &rset))
	{

		memset(buffer,0,length);
//		nbytes = read (sd, buffer, length);
		nbytes = read(sd,buffer,1);
	  	if (nbytes <= 0)
	    	{
	      		Close (sd);
	      		break;
	    	}
/*nbytes = read(sd,&buffer[1],length - 1);
	if (nbytes <= 0)
	    {
	      Close (sd);
	      break;
	    }
*/
	  	cout << "Read Data is (" << buffer << ") " << endl;
	
		long buflen = nbytes;
		cout << "Data Length is ( " << buflen << " ) " << endl;
		if(buffer[0] != 'x' && bFileTran == false)
		{
			nbytes = read(sd,&buffer[1],length - 1);
			if (nbytes <= 0)
 			{
 				Close (sd);
 				break;
			}
		//	cout << "-----" << endl;
		//	for(int hh = 0;hh < nbytes ;hh++)
		//	cout << buffer[hh];
		//	cout << endl;
			buflen = nbytes + 1;
		 	getResponse(sd,buffer,buflen);
			bFileTran = false;
			continue;
		}
#define _SPLITFILE
#ifdef _SPLITFILE
		if(buffer[0] == 'x')
		{
			if(bFileTran == false)
			{
				bFileTran = true;
				cc = read(sd,&lenFile,4);
				if(cc <= 0)
				{
					Close (sd);
					break;
				}
				lenFile = ntohl(lenFile);
				cout << "(File Length is)" << lenFile << endl;
				//bufFile = new char[lenFile + 5];
				//memset(bufFile,0,lenFile + 5);
				//memcpy(bufFile,&buffer[0],1);
				//bufFile[0] = 'x';
				//memcpy(&bufFile[1],&lenFile,4);
				cc = read(sd,&buffer[5],1024-5);
				if(cc <= 0)
				{
					Close (sd);
					break;
				}
				mRead = cc + 5;

				long lName;
				memcpy(&lName,&buffer[6],4);
				lName = ntohl(lName);

			//	char fName[1024];
				memset(fName,0,sizeof(fName));
				memcpy(fName,&buffer[10],lName);
				
			//	string fullFName(SERVICE_PATH1);
 				fullFName = fullAFName + "/";
 				fullFName = fullFName + fName;
 				cout << fullFName << endl;
				
				fp = fopen(fullFName.c_str(),"w");
				cout << fName << endl;

				fwrite(&buffer[14+lName],
					1,mRead - 14 - lName,fp);
				fclose(fp);
				  if(mRead == lenFile)
                                {
                                        bFileTran = false;
                                        getResponse(sd,buffer,lenFile);
                                }

				cout << "!!!!!!" << mRead << endl;
				continue;
			}
		}
		if(bFileTran == true)
		{
			cout << "--------> " << mRead << endl;
			//memcpy(&buffer[0],&buffer[0],1);
			mRead ++;
			long vv;
			vv = lenFile - mRead;
			cout << lenFile << "-" << mRead << "=" << vv << endl;
			if(vv >= 1023)
				cc = read(sd,&buffer[1],1023);//File[mRead],1023);
			else
				cc = read(sd,&buffer[1],vv);//mRead],vv);

			//cout << "CC = " << cc << " VV= " << vv;

			if(cc <= 0)
			{
					Close (sd);
			//		cout << "-------->" << endl;
					break;
			}
			
			fullFName = fullAFName + "/";
			fullFName = fullFName + fName;
			//cout << fullFName << endl;

			fp = fopen(fullFName.c_str(),"a");
 			fwrite(&buffer[0],1,cc + 1,fp);
 			fclose(fp);

			//for(int p = 0;p < cc;p++)
			//cout << buffer[p];
			//cout << "\r\ncc = " << cc << endl;
				
			mRead = cc + mRead ;
			cout << "Cur length = " << mRead<< " " <<lenFile<< endl;
			if(mRead == lenFile)
			{
				cout << "Ok " << endl;
				bFileTran = false;
				send(sd,"C OK",strlen("C OK"),0);
			//	fclose(fp);
				//getResponse(sd,bufFile,lenFile);
				//delete [] bufFile;
			}
		}
#else
		if(buffer[0] == 'x')
                {
                        if(bFileTran == false)
                        {
                                bFileTran = true;
                                cc = read(sd,&lenFile,4);

                                if(cc <= 0)
                                {
                                        Close (sd);
                                        break;
                                }

                                lenFile = ntohl(lenFile);
                                cout << "(File Length is)" << lenFile << endl;
                                bufFile = new char[lenFile + 5];
                                memset(bufFile,0,lenFile + 5);
                                memcpy(bufFile,&buffer[0],1);
                                bufFile[0] = 'x';
                                memcpy(&bufFile[1],&lenFile,4);
                                cc = read(sd,&bufFile[5],1024-5);
				if(cc <= 0)
 				{
 					Close (sd);
 					break;
 				}
 				mRead = cc + 5;
 				cout << "!!!!!!" << mRead << endl;
 				continue;
 			}
 		}
 		if(bFileTran == true)
 		{
 			cout << "--------> " << mRead << endl;
 			memcpy(&bufFile[mRead-1],&buffer[0],1);mRead ++;
                        long vv;
                        vv = lenFile - mRead;
                        cout << lenFile << "-" << mRead << "=" << vv << endl;
                        if(vv >= 1023)
                                cc = read(sd,&bufFile[mRead],1023);
                        else
                                cc = read(sd,&bufFile[mRead],vv);

			if(cc <= 0)
 			{
 				Close (sd);
 				break;
 			}
 			mRead = cc + mRead ;
 			cout << "Cur length = " << mRead<< " " <<lenFile<< endl;
 			if(mRead == lenFile)
 			{
 				cout << "Ok " << endl;
 				bFileTran = false;
 				getResponse(sd,bufFile,lenFile);
 				delete [] bufFile;
 			}
		}

#endif
		cout << "Data Send End! " << endl;
	}
    }
  delete []buffer;
  return NULL;
}

void
finish (int sig)
{
  pthread_exit (NULL);
}

void init_daemon(void)
{
        int pid;
        int i;
        if(pid=fork())
                exit(0);//是父进程，结束父进程
        else if(pid< 0)
                exit(1);//fork失败，退出
        setsid();//第一子进程成为新的会话组长和进程组长
        if(pid=fork())
                exit(0);//是第一子进程，结束第一子进程
        else if(pid< 0)
                exit(1);//fork失败，退出

        for(i=0;i< NOFILE;++i)//关闭打开的文件描述符
                close(i);
//      chdir("/tmp");//改变工作目录到/tmp
        umask(0);//重设文件创建掩模
        return;
}

int
main (int argc, char *argv[])
{
//	init_daemon();
  int listenfd, connfd;
  socklen_t clilen, clientaddrlen;
  socklen_t addrlen;
  struct sockaddr *cliaddr;
  struct sockaddr *clientaddr;
  struct proxy_t *ptr;
  pthread_t ptConnection;
  int FilterCheck;
  int c;
  char *srcip = NULL;
  char srcport[1024];// = NULL;
/*
  if (argc != 2)
  {
	cout << "请输入端口号" << endl;
    return -1;
  }
*/

LoadXML(SERVICE_PATH1,srcport);

  //srcport = strdup (argv[1]);


  (void) signal (SIGINT, finish);

  fprintf (stderr, "\nProxy started: listening on port [%s]\n\n", srcport);

  listenfd = tcp_listen (NULL, srcport, &addrlen);

  if ((cliaddr = (struct sockaddr *) malloc (addrlen)) == NULL)
    syslog (LOG_ERR, "memory error %m");

  for (;;)
    {
      ptr = (struct proxy_t *) malloc (sizeof (struct proxy_t));

      clilen = addrlen;
      connfd = accept (listenfd, cliaddr, &clilen);

      cout << "New Client Socket Id is " << connfd << endl;

      if (connfd == -1)
	continue;

      ptr->fd = connfd;

      if ((clientaddr = (struct sockaddr *) malloc (MAXSOCKADDR)) == NULL)
	syslog (LOG_ERR, "memory error %m");

      clientaddrlen = MAXSOCKADDR;

      if (getpeername (ptr->fd, clientaddr, &clientaddrlen) < 0)
	syslog (LOG_ERR, "getpeername error %m");

  //    memcpy (&ptr->SockClient, clientaddr, sizeof (sockaddr));

      free (clientaddr);
      if (pthread_create (&ptConnection, NULL, proxy, (void *) ptr) != 0)
	{
	  syslog (LOG_ERR, "Thread creation problems %m");
	  return 1;
	}

      if ((pthread_detach (ptConnection)) != 0)
	syslog (LOG_ERR, "pthread_detach %m");
    }
}
