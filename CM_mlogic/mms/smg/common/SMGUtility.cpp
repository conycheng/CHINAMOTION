/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGUtility.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

/*
 * Utility functions for message packet handle
 * and encoding
 */

#include <stdio.h>
#include <sys/stat.h>
#include <sys/types.h>
#include <fcntl.h>
#include <unistd.h>
#include <netinet/in.h>
#include <time.h>
#include <errno.h>
#include "Logger.h"
#include "SMGUtility.h"

/* Max attribute value length */
const int	MaxLength = 65532;
const int	bufferlen = 65532;

MessageFields* SMGUtility::octetsToPairs(const pOctets data,
			const int length) {
    MessageFields* fields = new MessageFields;

     //Unpack the packet octets according to the message packet
     // format.

    int 	totallength = length;
    Octet 	attrType;
    UShort 	svalue, attrlen, valuelen;
    UInt 	intvalue;
    String 	strvalue;
    Octet  	octvalue;
    char 	buffer[bufferlen];
    pOctets 	octsvalue = NULL;

    pOctets ptr = data;

    Logger::Debug("Unpacking message ...");

    while (totallength > 0) {
	

	String attrName;

	// get attribute type
	attrType = *ptr++;

	int i = attrType;
	
	//Logger::Debug("Attribute: %d", i);
	// get attribue value length
	memcpy(&svalue, ptr, 2);
	ptr += 2;	

	attrlen = ntohs(svalue);
	valuelen = attrlen - 3;
	
	Logger::Debug("Attribute: %d Length= %d", i,valuelen);

	SMGAttribute* attr = 0;


	if ((attr = SMGAttrDict::getAttrByType(attrType)) == NULL) {
	    //Logger::log(L_INFO, "Unknown Attribute: %c", attrType);
	    i = attrType;    
	    Logger::log(L_WARN, "Unknown Attribute: %d", i);

	    // Check length to decide if continue
	    if (valuelen >= totallength) {
                Logger::log(L_ERR,
                    "Unkown Attibute value longer than total length: %d > %d",
                    valuelen, totallength);

                delete fields;
		fields = 0;

                return NULL;

	    }

	} else if (valuelen > MaxLength) {
	    Logger::log(L_INFO, "Attribute[%s] too long: %d",
			attr->getName().c_str(), valuelen);
	} else if (valuelen > totallength) {
	    Logger::log(L_ERR,
		"Attibute[%s] value longer than total length: %d > %d",
		attr->getName().c_str(),valuelen, totallength);

	    delete fields;
	    fields = 0;

	    return NULL;

	} else {

	    SMGAttrValuePair* pair = new SMGAttrValuePair();

	    if (pair == 0) {
		Logger::log(L_ERR, "octetsToPairs: no memory");
		exit(SMG_EFATAL);
	    }

	    attrName = attr->getName();

	    //Logger::Debug("Attribute: %s", attrName.c_str());

	    // set attribute value fields
	    pair->setAttrName(attrName);
	    pair->setAttrType(attr->getType());
	    pair->setValueType(attr->getValueType());
 	    pair->setValueLength(valuelen);

	    switch (attr->getValueType()) {
		case AVInt:
		    // 4 bytes Integer value
		    memcpy(&intvalue, ptr, sizeof(UInt));
		    pair->setValue(ntohl(intvalue));
		    //Logger::Debug("Integer value: %d", ntohl(intvalue));
		    
		    break;
		case AVString:
		    //memcpy(octsvalue, ptr, valuelen);
		    //strncpy(buffer, ptr, valuelen);
		    memcpy(buffer, ptr, valuelen);
		    buffer[valuelen] = '\0';
		    strvalue = buffer;
		    pair->setValue(strvalue);
		    //Logger::Debug("String value: %s", strvalue.c_str());

		    break;
		case AVOctet:
		    octvalue = *ptr;
		    pair->setValue(octvalue);
		    //Logger::Debug("Octet value: %c", octvalue);

		    break;
		case AVOctets:
		    octsvalue = new Octet[valuelen];
		    memcpy(octsvalue, ptr, valuelen);
		    pair->setValue(octsvalue, valuelen);
		    //Logger::Debug("Octets value ... ");

    		    // free allocated octets buffer
    		    delete [] octsvalue;
		    octsvalue = 0;

		    break;
		default:
		    Logger::log(L_INFO, "%s (Unknown type %d)",
				attr->getName().c_str(),
				attr->getType());
		    break;
	    }

	    pairPrint(pair);

	    fields->insert(make_pair(attr->getType(), pair));

	}	

	ptr += valuelen;
	totallength -= attrlen;
		
    }

    Logger::Debug("... Done.");

    return fields;
}

void SMGUtility::pairPrint(SMGAttrValuePair* pair) {
    int		valueType;
    Octet 	octValue;
    String 	attrName, strValue;
    UInt	intValue;
    Octet	buffer[65535];

    valueType = pair->getValueType();
    attrName = pair->getAttrName();

    SMGAttrValue* attrValue = 0;
    String	valueName;

    switch (valueType) {
	case AVString:
	    pair->getValue(strValue);
	    Logger::Debug("%s = %s", attrName.c_str(), strValue.c_str());
	    break;
	case AVInt:
	    pair->getValue(intValue);
	    attrValue = SMGAttrValueDict::getValueByType(attrName, intValue);
	    if (attrValue != 0) {
		valueName = attrValue->getValueName();
	    	Logger::Debug("%s = %s", attrName.c_str(), valueName.c_str());
	    } else {
	        Logger::Debug("%s = %u", attrName.c_str(), intValue);
	        //Logger::Debug("%s = %x", attrName.c_str(), intValue);
	    }

	    break;
	case AVOctet:
	    pair->getValue(octValue);
	    intValue = octValue;
            attrValue = SMGAttrValueDict::getValueByType(attrName, intValue);
            if (attrValue != 0) {
		valueName = attrValue->getValueName();
                Logger::Debug("%s = %s", attrName.c_str(), valueName.c_str());
            } else {
                Logger::Debug("%s = %u", attrName.c_str(), intValue);
	    }

	    break;
	case AVOctets:
	    Logger::Debug("%s = [binary]", attrName.c_str());
	    memset(buffer, 0, sizeof(buffer));
	    pair->getValue(buffer);
	    //Logger::Debug("%s = %s", attrName.c_str(), buffer);
	    break;
	default:
	    //Logger::Debug(attrName + " = " + "[unknown type]");
	    Logger::Debug("%s = [unknown type]", attrName.c_str());
	    break;
    }
}

int SMGUtility::pairsToOctets(MessageFields* fields, pOctets data, 
			const int length) {
    int totalLength = 0;

    pOctets 	ptr = data;
    UInt 	intvalue;
    Octet 	octvalue;
    String 	strvalue;
    pOctets  	octsvalue;

    MessageFields::iterator iter = fields->begin();

    /*
     * Pack Attrbibute Value Pair fields to octets
     * according to the message packet format.
     */

    Logger::Debug("Packing message ...");

    while (iter != fields->end()) {
	SMGAttrValuePair* pair = (*iter).second;
	
	pairPrint(pair);

	// set attribute type
	int i = iter->first;
	//Logger::Debug("Attribute: %d", i);

	*ptr++ = iter->first;
	
    	UShort valuelen = 0, attrlen = 0, nlen;

	String attrName = pair->getAttrName();

	switch (pair->getValueType()) {
	    case AVInt:
		// Integer value 
		pair->getValue(intvalue);
		// Logger::Debug("Integer value: %d", intvalue);

		intvalue = htonl(intvalue);
		valuelen = sizeof(UInt);

		// set attribute length
		attrlen = valuelen + 3;

		nlen = htons(attrlen);
		memcpy(ptr, &nlen, 2);
		ptr += 2;

		// set attribue value
		memcpy(ptr, &intvalue, valuelen);	
		ptr += valuelen;

		break;
	    case AVString:
		// string value
		pair->getValue(strvalue);
		//Logger::Debug("String value: %s", strvalue.c_str());

		valuelen = pair->getValueLength();

		// set attribute length
		attrlen = valuelen + 3;
		nlen = htons(attrlen);
		memcpy(ptr, &nlen, 2);
		ptr += 2;

		// set attribute value
		memcpy(ptr, strvalue.c_str(), valuelen);
		ptr += valuelen;

		break;
	    case AVOctet:
		// Octet value
		pair->getValue(octvalue);
		i = octvalue;
		//Logger::Debug("Octet value: %d", octvalue);

		valuelen = 1;

		// set attribute length
		attrlen = valuelen + 3;
		nlen = htons(attrlen);
		memcpy(ptr, &nlen, 2);
		ptr += 2;

		// set attribute value
		*ptr++ = octvalue;

		break;
	    case AVOctets:
		// Octets value
		valuelen = pair->getValueLength();
		if (valuelen > MaxLength) {
		    Logger::log(L_ERR, "Attribute %s value too long: %d",
			attrName.c_str(), valuelen);	

		    return -2;
		}
		octsvalue = new Octet[valuelen];
		if (octsvalue == NULL) {
		    Logger::log(L_ERR, "pairsToOctets: no memory");
		    exit(SMG_EFATAL);
		}
		pair->getValue(octsvalue);

		//Logger::Debug("Octets value ...");

		// set attribute length
		attrlen = valuelen + 3;
		nlen = htons(attrlen);
		memcpy(ptr, &nlen, 2);
		ptr += 2;

		// set attribue value
		memcpy(ptr, octsvalue, valuelen);
		ptr += valuelen;
	//cwz add on 08/07	
		delete [] octsvalue;
		break;
	    default:
		Logger::log(L_INFO, " %s (Unknown value type %d)",
			attrName.c_str(), pair->getAttrType());
		break;
	}

	//Logger::Debug("Attribute length: %d", attrlen);
	totalLength += attrlen;
	
	if (totalLength > length) {
	    // no enough buffer to hold data
	    Logger::log(L_ERR, "pairsToOctets error: no enough buffer");
	    return -2;
	}

	iter++;
    }

    Logger::Debug("... Done.");

    return totalLength;
}

static const char          fillchar = '=';
static const string::size_type np = string::npos;

                             // 0000000000111111111122222222223333333333444444444455555555556666
                             // 0123456789012345678901234567890123456789012345678901234567890123
string SMGUtility::Base64Table("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");

// Decode Table gives the index of any valid
// base64 character in the Base64 table
// 65 == A, 97 == a, 48 == 0, 43 == +, 47 == /

                                               // 0  1  2  3  4  5  6  7  8  9 
string::size_type SMGUtility::DecodeTable[] = {np,np,np,np,np,np,np,np,np,np,  // 0 - 9
                                                 np,np,np,np,np,np,np,np,np,np,  //10 -19
                                                 np,np,np,np,np,np,np,np,np,np,  //20 -29
                                                 np,np,np,np,np,np,np,np,np,np,  //30 -39
                                                 np,np,np,62,np,np,np,63,52,53,  //40 -49
                                                 54,55,56,57,58,59,60,61,np,np,  //50 -59
                                                 np,np,np,np,np, 0, 1, 2, 3, 4,  //60 -69
                                                  5, 6, 7, 8, 9,10,11,12,13,14,  //70 -79
                                                 15,16,17,18,19,20,21,22,23,24,  //80 -89
                                                 25,np,np,np,np,np,np,26,27,28,  //90 -99
                                                 29,30,31,32,33,34,35,36,37,38,  //100 -109
                                                 39,40,41,42,43,44,45,46,47,48,  //110 -119
                                                 49,50,51,np,np,np,np,np,np,np,  //120 -129
                                                 np,np,np,np,np,np,np,np,np,np,  //130 -139
                                                 np,np,np,np,np,np,np,np,np,np,  //140 -149
                                                 np,np,np,np,np,np,np,np,np,np,  //150 -159
                                                 np,np,np,np,np,np,np,np,np,np,  //160 -169
                                                 np,np,np,np,np,np,np,np,np,np,  //170 -179
                                                 np,np,np,np,np,np,np,np,np,np,  //180 -189
                                                 np,np,np,np,np,np,np,np,np,np,  //190 -199
                                                 np,np,np,np,np,np,np,np,np,np,  //200 -209
                                                 np,np,np,np,np,np,np,np,np,np,  //210 -219
                                                 np,np,np,np,np,np,np,np,np,np,  //220 -229
                                                 np,np,np,np,np,np,np,np,np,np,  //230 -239
                                                 np,np,np,np,np,np,np,np,np,np,  //240 -249
                                                 np,np,np,np,np,np               //250 -256
												};




string SMGUtility::base64Encode(const pOctets data, const int length) {
    //string strEncoded;

    // Encode data to base64 string

    //...
//string Base64::encode(const string& data)
//{
    string::size_type  i;
    char               c;
    string::size_type  len = length;//data.length();
    string             ret;

	ret.reserve(len * 2);

    for (i = 0; i < len; ++i)
    {
        c = (data[i] >> 2) & 0x3f;
        ret.append(1, Base64Table[c]);
        c = (data[i] << 4) & 0x3f;
        if (++i < len)
            c |= (data[i] >> 4) & 0x0f;

        ret.append(1, Base64Table[c]);
        if (i < len)
        {
            c = (data[i] << 2) & 0x3f;
            if (++i < len)
                c |= (data[i] >> 6) & 0x03;

            ret.append(1, Base64Table[c]);
        }
        else
        {
            ++i;
            ret.append(1, fillchar);
        }

        if (i < len)
        {
            c = data[i] & 0x3f;
            ret.append(1, Base64Table[c]);
        }
        else
        {
            ret.append(1, fillchar);
        }
    }

    return(ret);

//    return strEncoded;
}

int SMGUtility::base64Decode(const string srcStr, pOctets destData,
			const int length) {
    int datalength ;

    //...

//string Base64::decode(const string& data)
	//input: srcStr
	//output: destData & length

    string::size_type  i;
    char               c;
    char               c1;
    string::size_type  len = srcStr.length();//data.length();
//    string             ret; replace with binary array

	//ret.reserve(len);//ensure ret len is equal to len

	long destIndex = 0;
    for (i = 0; i < len; ++i)
    {
        c = (char) DecodeTable[(unsigned char)srcStr.at(i)];
        ++i;
        c1 = (char) DecodeTable[(unsigned char)srcStr.at(i)];
        c = (c << 2) | ((c1 >> 4) & 0x3);
       // ret.append(1, c);
		destData[destIndex++] = c;
        if (++i < len)
        {
            c = srcStr.at(i);//data[i];
            if (fillchar == c)
                break;

            c = (char) DecodeTable[(unsigned char)srcStr.at(i)];
            c1 = ((c1 << 4) & 0xf0) | ((c >> 2) & 0xf);
            //ret.append(1, c1);
			destData[destIndex++] = c1;
        }

        if (++i < len)
        {
            c1 = srcStr.at(i);//data[i];
            if (fillchar == c1)
                break;

            c1 = (char) DecodeTable[(unsigned char)srcStr.at(i)];//data[i]];
            c = ((c << 6) & 0xc0) | c1;
            //ret.append(1, c);
			destData[destIndex++] = c;
        }
    }

//    return(ret);
	datalength = destIndex;



    return datalength;
}


int SMGUtility::makedir(const char *dir) {
    if (mkdir(dir, 0755) != 0) {
	if (errno == EEXIST) {
	    return 0;
	}

        Logger::log(L_ERR, "mkdir [%s] failed: %s",
                        dir, strerror(errno));
        return -1;
    }

    return 0;
}

string SMGUtility::dateString() {
    time_t	timeval;
    struct tm	*now;
    char	str[14];
    string	ymd;

    timeval = time(0);
    now = localtime(&timeval);
    sprintf(str, "%d%02d%02d", now->tm_year+1900, now->tm_mon+1, now->tm_mday);

    ymd = str;

    return(ymd); 

}

pid_t SMGUtility::readpid(const char* pidfile) {
    FILE* 	fp;
    pid_t	pid;

    if ((fp = fopen(pidfile, "rb")) == (FILE *)NULL) {
	if (errno == ENOENT) {
	    printf("No such pid file. Maybe program not start!\n");
	} else {
	    printf("Can not open %s for reading\n", pidfile);
	}
	return -1;
    }

    if (fread(&pid, 4, 1, fp) != 1) {
	printf("File content error, can not get process ID!\n");
	return -1;
    }
    
    fclose(fp);
    return pid;
}

int SMGUtility::writepid(pid_t pid, const char* pidfile) {
    FILE*	fp;

    if ((fp = fopen(pidfile, "wb")) == (FILE *)NULL) {
	if (errno == EACCES) {
	    printf("writepid: permission denied!\n");
	} else {
	    printf("writepid: can not open %s for writing", pidfile);
	}
	return -1;
    }

    if (fwrite(&pid, 4, 1, fp) != 1) {
	printf("writepid: can not write pid to %s\n", pidfile);
	return -1;
    }

    fclose(fp);
    return 0;

}
