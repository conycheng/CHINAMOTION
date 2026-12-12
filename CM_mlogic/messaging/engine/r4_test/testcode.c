/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>
#include <stdlib.h>

void encode(char *dst, const char *src, int srclen) 
{
  unsigned char ch,chtmp;
  int i = 0;
  while (i<srclen) {
     ch = (unsigned char)src[i];
     chtmp = ch >> 4;
     sprintf(&dst[i*2],"%X", chtmp&0x0F);
     sprintf(&dst[i*2+1],"%X", ch&0x0F);
     i = i+1;
  }
}

// sprintf(dst[i], "%02X", (unsigned char)tem[i]


void decode(char *dst, const char *src, int srclen) 
{

  int i,j;

  unsigned char b2[3] = { 0 };

  i = 0;
  j = 0;
  while (i<srclen) {
     b2[0] = (unsigned char)src[i];
     b2[1] = (unsigned char)src[i+1];
     sscanf((char*)b2, "%x", (unsigned int*)&dst[j]); 
     i = i+2;
     j = j+1;
  }
  
}
/*
void encode(char *dst, const char *src, int srclen) 
{
  //unsigned char ch,chtmp;
  int i = 0;
  unsigned char array[3];
  while (i<srclen) {
     //ch = (unsigned char)src[i];
     //chtmp = ch >> 4;
     //sprintf(&dst[i*2],"%x", chtmp&0x0F);
     //sprintf(&dst[i*2+1],"%x", ch&0x0F);
     sprintf(array, "%02X", (unsigned char)src[i]);
     //memcpy(dst[i*2],array,2);
     strcat(dst, array);
     i = i+1;
  }
}

// sprintf(dst[i], "%02X", (unsigned char)tem[i]


void decode(char *dst, const char *src, int srclen) 
{

  int i,j;

  unsigned char b2[3] = { 0 };

  //i = 0;
  j = 0;
  while (i<srclen) {
    // b2[0] = (unsigned char)src[i];
     //b2[1] = (unsigned char)src[i+1];
     sscanf(dst[j], "%02X", (unsigned int*)&dst[j*2]); 
     //i = i+2;
     j = j+1;
  }
  
}
*/

void main()
{
	int i=0; 
	           //00 05 90 00 726573756c743a2573
    //char *src="\x00\x05\xab1234567890";
    char src[100] = { 0 };
   
    char dest[100]=  { 0 };
    char tmp[100] = { 0 };
    src[0] = 0x00;
    src[1] = 0x05;
    src[2] = 0xab;
    encode(dest, src, 3);
    printf("result:%s\n",dest);
    //decode(tmp,dest,26);
    //for(i=0; i<13;i++){
    //	printf("%02x\n", (unsigned char)tmp[i]);
    //}
    
}