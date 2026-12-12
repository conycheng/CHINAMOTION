/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef PKG_ROUT_H
#define PKG_ROUT_H

#include <iostream.h>
#include <package.h>
#include <string.h>

class TAddSP:THead{
	private:
		UINT_4 smg_id;
		char *sp_number;
	public:
		TAddSP():THead(){
			smg_id = 0;
			sp_number = NULL;
		}
		TAddSP(
			UINT_4 t_seq_sid;
			UINT_4 t_seq_time;
			UINT_4 t_seq_num;
			UINT_4 t_smg_id;
			const t_sp_number;
		):THead(33,SGIP_ADDSP,t_seq_sid,t_seq_time,t_seq_num){
			smg_id = t_smg_id;
			sp_number = char[9+1];
			memset(sp_number,0,9+1);
			memcpy(sp_number,t_sp_number,9);
		}
		virtual ~TSubmit();
		virtual void Display();
		virtual void Tostring(char *);
		virtual void Fromstring(const char *);
}

#endif //PKG_ROUT_H

