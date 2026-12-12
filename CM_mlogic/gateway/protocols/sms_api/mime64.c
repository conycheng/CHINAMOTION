/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

#include <stdio.h>
#include <string.h>

//MIME BASE64 ±àÂë
int base64encode(char *inbuf, char *outbuf, int len)
{

	int		i, Sum, nLen;
	unsigned char 	igroup[4], ogroup[5];
	unsigned char	dtable[256];
	
	nLen = 0;
	Sum = 0;
	memset(outbuf, '\0', sizeof(outbuf));

	if( len<=0 )
		return -1;

    for( i=0; i<26; i++) {
        dtable[i] = 'A' + i;
        dtable[26 + i] = 'a' + i;
    }

    for (i=0; i<10; i++) 
        dtable[52 + i] = '0' + i;
    
	dtable[62] = '+';
    dtable[63] = '/';

	for(;;)
	{
		
		for(i=0; i<3; i++)
		{
			if( Sum==len )
				break;
			igroup[i] = (unsigned char)inbuf[Sum++];
		}

		if( i>0 )
		{
			ogroup[0] = dtable[igroup[0] >> 2];
			ogroup[1] = dtable[((igroup[0] & 3) << 4) | (igroup[1] >> 4)];
			ogroup[2] = dtable[((igroup[1] & 0xF) << 2) | (igroup[2] >> 6)];
			ogroup[3] = dtable[igroup[2] & 0x3F];

			if (i<3) 
			{
				ogroup[3] = '=';
				if( i<2 ) 
					ogroup[2] = '=';
			}

			memcpy(outbuf+4*nLen, ogroup, 4);
			nLen++;
		}

		if( Sum==len )
			break;
	}

	outbuf[4*nLen] = '\0';

	return (4*nLen);
}

//MIME BASE64 ½âÂë
int base64decode(char *inbuf, char *outbuf, int len)
{
	int		i, c, n, nLen, Sum;
	unsigned char	a[5], b[5], o[4];
	unsigned char	dtable[256];

	nLen = 0;
	Sum = 0;
	memset(outbuf, '\0', sizeof(outbuf));
	
	if( len<=0 )
		return -1;

    for( i=0; i<255; i++ ) 
		dtable[i] = 0x80;
    
	for( i='A'; i<='Z'; i++)
        dtable[i] = 0 + (i - 'A');
    
	for( i='a'; i<='z'; i++)
        dtable[i] = 26 + (i - 'a');
    
	for( i='0'; i<='9'; i++) 
        dtable[i] = 52 + (i - '0');
    
	dtable['+'] = 62;
    dtable['/'] = 63;
    dtable['='] = 0;

	for(;;)
	{
		for(i=0; i<4; i++)
		{
			if( Sum==len )
				break;

			c = inbuf[Sum++];
			a[i] = (unsigned char)c;
			b[i] = (unsigned char)dtable[c];
		}

		if( i>0 )
		{
			o[0] = (b[0] << 2) | (b[1] >> 4);
			o[1] = (b[1] << 4) | (b[2] >> 2);
			o[2] = (b[2] << 6) | b[3];
			n = a[2] == '=' ? 1 : (a[3] == '=' ? 2 : 3);
			
			memcpy(outbuf+nLen, o, n);
			nLen+=n;
		}

		if( Sum==len )
			break;
	}

	outbuf[nLen] = '\0';

	return nLen;
}

/* End Mime64 */

