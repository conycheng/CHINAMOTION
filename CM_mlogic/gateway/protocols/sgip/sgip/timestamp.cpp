/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <time.h>
#include <stdlib.h>
#include "sgiptype.h"

UINT_4 timestamp(){
	UINT_4 tmp;
	time_t now;
	time(&now);
	tm *aaa;
	aaa = localtime(&now);
	tmp = ( (aaa->tm_mon+1) * 100000000 + aaa->tm_mday * 1000000 + aaa->tm_hour * 10000 + aaa->tm_min*100 + aaa->tm_sec );
	return tmp;
}

char *cctime()
{
	time_t now;
	time(&now);
	return ctime(&now);
}
