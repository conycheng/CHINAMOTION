/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SEQ_TABLE_
#define _SEQ_TABLE_
#include <math.h>
#include <stdio.h>
#include "sgiptype.h"

#define MAX_SEQ_NUMBER 200
#define MIN_SEQ_NUMBER 0

struct SeqRecord 
{
	UINT_4 SeqNum1; 
	UINT_4 SeqNum2; 
	UINT_4 SeqNum3; 
};

class SeqTable
{
	public:
		SeqTable(UINT_4 Tmax = MAX_SEQ_NUMBER);
		~SeqTable();
		int Search(UINT_4,UINT_4,UINT_4);
		void List();
	private:
		UINT_4 current;
		UINT_4 max;
		SeqRecord*  record;
};

#endif
