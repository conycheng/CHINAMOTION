/*
 *  pthread_adds.h
 *  
 *
 *  Created by Michael on Sun Apr 21 2002.
 *  Copyright (c) 2001 __MyCompanyName__. All rights reserved.
 *
 */
#ifndef _PTHREAD_ADDS_H
#define _PTHREAD_ADDS_H
#include <signal.h>

int pthread_sigmask(int how, sigset_t const *set, sigset_t *oset);
#endif
