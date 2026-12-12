/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
	Jeb.Wu

*/

#ifndef STRTOOLS_H
#define STRTOOLS_H

void 	Short2Hex(int n, char *buf);
void 	Int2Hex(int n, char *buf);
int 	Hex2Int(char *buf);
unsigned long long Hex2llu(char *buf);
int 	octet2bin(char *octet);
int 	str2binary(char *str, char *binary, int length);
void 	binary2str(char *binary, char *str , int length);
void 	str2(char *src, int num);
void 	high_low(char *src, int len);
int 	Ull2Hex(unsigned long long u, char *hex);
void 	Moto2(int n, char* buff);
void 	cutsp(char* text);
void 	cut_hl(char* text);
void 	chop(char *str);
void 	cutno(char *str);
void 	cut_ctl(char *str);
void 	cut86(char *str);
void 	cut_str(char *src, char *str);
void 	add86(char *str);
void 	add_str(char *src, char *str);
void 	cut_time(char *str);
void 	str_bb(char *str);
char 	*strsub(char *dest, char *src, size_t n, size_t m);
int 	AsciiOrGb(char *str);
int		IsDigitStr(char *str);
int 	IsMobile(char *str);
void 	TimeHex(char *str);
void 	msg_stat(char *str);
int 	FindString(char *str, int len, char *buf, int type);
int 	ToString(char *buf, int len, int type, int length, char *value);
int 	Octet2Int(char *str);
void 	add_time(char *str, int nhour);
void    cmpp_smsc_id(char *src, char *dest);
void    sgip_smsc_id(char *src, char *dest);
void   	smia_smsc_id(char *src, char *dest);
unsigned long long str_sum(char* str);

#endif
