/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "sock_tools.h"

/* wait up to sec seconds for file descriptor fd to become readable */
/* if sec is 0, returns immediately */

/* returns: */
/* > 0 if descriptor is readable */
/* < 0 if error (errno set by select()) */
/* == 0 if timeout */

int ReadableTimeOut(int fd, int sec)
{
  	fd_set	 rset;
  	struct timeval tv;
  
  	FD_ZERO(&rset);
  	FD_SET(fd, &rset);
  
  	tv.tv_sec = sec;
  	tv.tv_usec = 0;
  
  	return(select(fd+1, &rset, NULL, NULL, &tv));

}

/* wait up to sec seconds for file descriptor fd to become writable */

/* returns: */
/* > 0 if descriptor is writable */
/* < 0 if error (errno is set by select()) */
/* == 0 if timeout */

int WriteableTimeOut(int fd, int sec)
{
  	fd_set	 wset;
  	struct timeval tv;
  
  	FD_ZERO(&wset);
  	FD_SET(fd, &wset);
  
  	tv.tv_sec = sec;
  	tv.tv_usec = 0;
  
  	return(select(fd+1, NULL, &wset, NULL, &tv));
}

/* Read "n" bytes from a descriptor and store them in vptr */
/* sec: number of seconds to wait before timeout (can be 0) */
/* returns -1 on error, number of bytes read else */
/* returns -2 timeout */
ssize_t	Read_Msg(int fd, void *vptr, size_t n, int sec)
{
   	int 		readable;
  	size_t		nleft;
  	ssize_t		nread;
  	char		*ptr;

  	ptr = vptr;
  	nleft = n;
  	while (nleft > 0) {

    	if ((readable = ReadableTimeOut(fd, sec)) < 0) {
      		if (errno == EINTR){
				continue;
      		}else {
				return -1; 
      		}
    	} else if (readable == 0) {
      		errno = ETIMEDOUT;
      		return -2; 
    	}

    	if ( (nread = read(fd, ptr, nleft)) < 0) {
      		if (errno == EINTR)
				nread = 0;	
      		else
				return -1;
    	} else if (nread == 0){
			return -1;
		}

		if( nread )
			return nread;

		nleft -= nread;
		ptr += nread;
  	}
	return(n - nleft);	
}

/* Write "n" bytes to a descriptor fd. */
/* sec: number of seconds to wait before timeout (can be 0) */
/* vptr: buffer holding bytes to be written */

/* returns number of bytes written, or: */
/* returns -1 on error (errno set) */
/* returns -2 timeout */

ssize_t	Write_Msg(int fd, const void *vptr, size_t n, int sec)
{
    int 		writable;
  	size_t		nleft;
  	ssize_t		nwritten;
  	const char	*ptr;
  
  	ptr = (const char*) vptr;
  	nleft = n;
  	
	while (nleft > 0) {

    	if ((writable = WriteableTimeOut(fd, sec)) < 0) {
      		if (errno == EINTR)
				continue;
      		else 
				return -1;
      		
    	} else if (writable == 0) {
      		errno = ETIMEDOUT;
      		return -2;
    	}

    	if ( (nwritten = write(fd, ptr, nleft)) < 0) {
      		if (errno == EINTR)
				nwritten = 0;
      		else 
				return -1;
      		
    	}
    
    	nleft -= nwritten;
    	ptr   += nwritten;
  	}
  	return(n);
}

/* End */

