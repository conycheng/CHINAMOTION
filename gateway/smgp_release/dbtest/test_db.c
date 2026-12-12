/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

/*****************************************************************
 *	
 *
 *  Oracle Test
 *
 *****************************************************************/

#include <sys/socket.h>
#include <netinet/in.h>
#include <string.h>
#include <netdb.h>
#include <stdio.h>
#include <signal.h>
#include <fcntl.h>
#include <termio.h>
#include <termios.h>
#include <time.h>
#include <signal.h>
#include <errno.h>
#include <unistd.h>
#include <pthread.h>
#include <sys/time.h>
#include <sys/types.h>
#include <unistd.h>
#include <setjmp.h>


void read_smc();
void write_sms();
void save_delivery();
void read_db();

int main(int argc, char **argv)
{
	
	//if( db_connect("smsgw", "smsgw", "cmsmsgw") )
	if( db_connect("smsgw", "Llzwdz", "sms117") )
    {
		printf(" DB_Connect Error\n");
		exit(1);
	}

	read_db();
	//save_delivery();

	return 0;
	
}

void read_db()
{
	int	gw_id, retry_times, rseq_no, block_total, block_no, delivery, msglen, ifencode;
	char status_list[10], src[21], dest[21], msg[2000], code[128], feetype[10];
	char service_id[10];

	int sequ_no, sp_return;

	gw_id = 80122;
	strcpy(status_list, "0,11");
	retry_times = 5;


	sp_return = sms_scan_send_queue(gw_id, status_list, retry_times, &rseq_no, &block_total, &block_no, src, dest, service_id, &delivery, &msglen, msg, &ifencode, feetype, code);

	printf(" scan sp_return = %d!\n", sp_return);

	
	if( sp_return!=9 )
	{
		cutsp(code);

		cutsp(src);
		cutsp(dest);
		cutsp(msg);
		sequ_no = rseq_no*100+block_no;
		printf(" src = %s!\n", src);
		printf(" dest = %s!\n",dest);
		printf(" delivery = %d!\n", delivery);
		printf(" msglen = %d!\n", msglen);
		printf(" ifencode = %d!\n", ifencode);
	}

}


void write_sms()
{
	int	gw_id, retry_times, rseq_no, block_no, delivery, msglen, ifencode;
	char status_list[10], src[21], dest[21], msg[2000], code[128], feetype[10];
	
	int sequ_no, sp_return;

	gw_id = 1000;
	strcpy(status_list, "0,11");
	retry_times = 100;


	sp_return = sms_scan_send_queue(gw_id, status_list, retry_times, &rseq_no, &block_no, src, dest, &delivery, &msglen, msg, &ifencode, feetype, code);

	printf(" scan sp_return = %d!\n", sp_return);
	/*
	cutsp(code);

		cutsp(src);
		cutsp(dest);
		cutsp(msg);
		sequ_no = rseq_no*100+block_no;
		printf(" src = %s!\n", src);
		printf(" dest = %s!\n",dest);
		printf(" delivery = %d!\n", delivery);
		printf(" msglen = %d!\n", msglen);
		printf(" ifencode = %d!\n", ifencode);

*/

}


void read_smc()
{
	char	gwseqno[20];
	int		sp_gwid, sp_seq_no, sp_block_no, sp_status, sp_code, sp_return;
	char	sp_rcode[10];
	
		sprintf(gwseqno, "%d", 123456);
		sp_gwid = 1000;
		sp_seq_no = 41;
		sp_block_no = 0;
		sp_status = 10;
		sp_code = 0;

		sp_return=sms_update_send_queue_state(sp_gwid, sp_seq_no, sp_block_no, gwseqno, sp_status, sp_code, sp_rcode);

		
		printf(" update sp_return = %d!\n", sp_return);

	
}

void save_delivery()
{
	int	sp_return, sp_gwid, sp_msg_type, sp_delivrecp, sp_bodylen, sp_ifencode;
	char sp_seq_no[21], sp_smcmsg_id[21], src[21], dest[21], sp_bodymsg[128];
	char sp_rcode[10];

	strcpy(sp_seq_no, "207");
 	sp_gwid = 1000;
  	sp_msg_type = 5;
   	strcpy(sp_smcmsg_id, "1840440");
    strcpy(src, "62410002");
	strcpy(dest, "8613");
	sp_delivrecp = 1;
	strcpy(sp_bodymsg, "abcd");
	sp_bodylen = strlen(sp_bodymsg);
	sp_ifencode = 0;

	
	 sp_return=sms_save_deliver_msg(sp_seq_no, sp_gwid, sp_msg_type,sp_smcmsg_id, src, dest, sp_delivrecp, sp_bodylen, sp_bodymsg, sp_ifencode, sp_rcode);
	
	printf(" sp_return = %d!\n", sp_return);


}



/* End */

