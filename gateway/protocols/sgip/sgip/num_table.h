/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _NUM_TABLE_
#define _NUM_TABLE_
#include <math.h>
#include <stdio.h>
#include <pthread.h>
#include "sgiptype.h"

#define MAX_NUM_NUMBER 1000
#define MIN_NUM_NUMBER 0
#define NUMTABLE_FILE "number.buf"
#define MAX_SP_NUMBER 50
#define MAX_SEQ_NUMBER 200
#define MIN_SEQ_NUMBER 0


struct NumRecord 
{
	UINT_4 SeqNum1; 
	UINT_4 SeqNum2; 
	UINT_4 SeqNum3; 
	char SPNum[21];
	char UserNum[21];
	UINT_4 IP;
	UINT_4 DelFlag;
};

class NumTable
{
	public:
		NumTable(UINT_4 Tmax = MAX_NUM_NUMBER);
		~NumTable();
		int Store(UINT_4,UINT_4,UINT_4,char *,char *,UINT_4);
		int Fetch(UINT_4,UINT_4,UINT_4,NumRecord & );
		int Fetch(UINT_4,NumRecord & );
		int Count(UINT_4);
		void List();
	private:
		void PList();
		int Search(UINT_4,UINT_4,UINT_4);
		int Clear();
		int WriteFile();
		int ReadFile(UINT_4,UINT_4,UINT_4);
		pthread_mutex_t idmutex; 
		UINT_4 current;
		UINT_4 delcount;
		UINT_4 max;
		FILE *fd;
		UINT_4 writecount;
		UINT_4 readcount;
		NumRecord*  record;
};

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

class SpTable
{
	public:
		SpTable();
		~SpTable();
		int Check(UINT_4,char *,char *,UINT_4);		//username,passwd,sid,ip
		int Check(char *,char *,UINT_4);		//username,passwd,sid,ip
		int AddSp(UINT_4,char *,char *,UINT_4);		//username,passwd,sid,ip
		int ClearAll();								//clear all record
		void List();								//Display SP Table
		int GetCount() {return current;}
	private:
		int Locate(UINT_4);
		pthread_mutex_t spmutex;
		UINT_4 current;								//Sp Number
		SP_INFO *record;
};
		

#endif
