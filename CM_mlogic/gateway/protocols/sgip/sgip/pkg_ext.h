/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef PKG_EXT_H
#define PKG_EXT_H

#include <string.h>
#include <iostream.h>
#include "sgiptype.h"
#include "package.h"

class TExt;

typedef TExt * PTExt;

class TExt{
	private:
		int serial_no;
		short log_type;
		short pro_type;
		int ip_addr;
		short ip_port;
		char log_name[16+1];
		char log_passwd[16+1];
	public:
		TExt(){
			serial_no = 0;
			log_type = 0;
			pro_type = 0;
			ip_addr = 0;
			ip_port = 0;
			memset(log_name,0,16+1);
			memset(log_passwd,0,16+1);
		}
		TExt(int t_serial_no,
					short t_log_type,
					short t_pro_type,
					int t_ip_addr,
					short t_ip_port,
					const char* t_log_name,
					const char* t_log_passwd){
			serial_no = t_serial_no;
			log_type = t_log_type;
			pro_type = t_pro_type;
			ip_addr = t_ip_addr;
			ip_port = t_ip_port;
			memset(log_name,0,16+1);
			memset(log_passwd,0,16+1);
			memcpy(log_name,t_log_name,16);
			memcpy(log_passwd,t_log_passwd,16);
		}
		short get_log_type() { return log_type; }
		short get_pro_type() { return pro_type; }
		int get_ip_addr() { return ip_addr; }
		short get_ip_port() { return ip_port; }
		const char* get_log_name() { return log_name; }
		const char* get_log_passwd() { return log_passwd; }
		void Tostring(char *);
		int Fromstring(const char*);
		void Display(ostream &os = cout);
		~TExt();
};

#endif
