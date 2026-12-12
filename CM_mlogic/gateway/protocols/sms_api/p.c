/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
main()
{
	char	head[20], de[30], sgip[20];
	char	str[20], tt[10];
	
	head [0] = 0x3A;
	head [1] = 0x2E;
	head [2] = 0xC8;
	head [3] = 0x00;
	head [4] = 0x00;
	head [5] = 0x14;
	head [6] = 0x13;
	head [7] = 0xC7;
	head [8] = 0;

	cmpp_smsc_id(head, de);
	printf(" cmpp_smsc_id[%d] = %s!\n", strlen(de), de);

	head [0] = 0x3C;
	head [1] = 0x3A;
	head [2] = 0xBC;
	head [3] = 0x81;
	head [4] = 0x34;
	head [5] = 0xFE;
	head [6] = 0x9C;
	head [7] = 0x2B;
	head [8] = 0;

	cmpp_smsc_id(head, de);
	printf(" cmpp_smsc_id[%d] = %s!\n", strlen(de), de);

	head [0] = 0x61;
	head [1] = 0xAC;
	head [2] = 0xC7;
	head [3] = 0x80;
	head [4] = 0x02;
	head [5] = 0xF3;
	head [6] = 0x88;
	head [7] = 0x5A;
	head [8] = 0;

	cmpp_smsc_id(head, de);
	printf(" cmpp_smsc_id[%d] = %s!\n", strlen(de), de);

	sgip[0] = 0x0C;
	sgip[1] = 0xC3;
	sgip[2] = 0x17;
	sgip[3] = 0x80;
	sgip[4] = 0x0B;
	sgip[5] = 0x45;
	sgip[6] = 0xE0;
	sgip[7] = 0x60;
	sgip[8] = 0;

	memset(de, 0, sizeof(de));
	sgip_smsc_id(sgip, de);
	printf(" sgip_smsc_id[%d] = %s!\n", strlen(de), de);

	return 0;
}
