/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>
#include <stdlib.h>
#include <sys/types.h>
#include <sys/socket.h>
#include <sys/select.h>
#include <sys/time.h>
#include <time.h>
#include <errno.h>

/* wait up to sec seconds for file descriptor fd to become readable */
/* if sec is 0, returns immediately */

/* returns: */
/* > 0 if descriptor is readable */
/* < 0 if error (errno set by select()) */
/* == 0 if timeout */

int ReadableTimeOut(int fd, int sec);

/* wait up to sec seconds for file descriptor fd to become writable */

/* returns: */
/* > 0 if descriptor is writable */
/* < 0 if error (errno is set by select()) */
/* == 0 if timeout */

int WriteableTimeOut(int fd, int sec);

/* Read "n" bytes from a descriptor and store them in vptr */
/* sec: number of seconds to wait before timeout (can be 0) */
/* returns -1 on error, number of bytes read else */

ssize_t	Read_Msg(int fd, void *vptr, size_t n, int sec);

/* Write "n" bytes to a descriptor fd. */
/* sec: number of seconds to wait before timeout (can be 0) */
/* vptr: buffer holding bytes to be written */

/* returns number of bytes written, or: */
/* returns -1 on error or select() timeout (errno set) */

ssize_t	Write_Msg(int fd, const void *vptr, size_t n, int sec);

