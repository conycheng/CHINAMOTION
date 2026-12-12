/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: test.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

/*
 * VSP Original message Monitor Test tool
 */

#include <arpa/inet.h>
#include <sys/socket.h>
#include <unistd.h>
#include <strings.h>
#include <iostream>
#include "Monitor.h"
#include "test.h"
#include "ErrorHandle.h"
#include "SMGDefs.h"


char*			baseDir		= "/home/linux/smp/smg/conf";
//char*			baseDir		= "/home/lauhwa/smp/smg/conf";
char*                   attrDict        = "attributes.xml";
char*                   attrValueDict   = "attributevalues.xml";
bool			Debug		= false;
char*			progName;
char*			logDir		= "/tmp";

static int		threadNum	= 3;
static char*		logFile		= "test.log";

// Packet Initial Direction 
const int		DIRECTIN		= 1;
const int		DIRECTOUT		= 2;

const int		tcSaveMessage		= 1;
const int		tcSubmitMessage		= 2;
const int		tcAttrDict		= 3;
const int		tcAttrValueDict		= 4;
const int		tcRoute			= 5;
const int		tcFetchSubmit		= 6;
const int		tcPacket		= 7;
const int               tcFetchDeliver          = 8;
const int               tcFetchSession          = 9;
const int               tcUpdateSubmit          = 10;
const int               tcCleanQueue            = 11;

//////////////////////////////////////////////////////////////
// local functions
/////////////////////////////////////////////////////////////

static int readLength(int fd, UInt* length);
static MessageBody* createBody(const pOctets request, int length);
static MessageHeader* createHeader(const pOctets head);

static void usage() {
    string progname = progName;

    cout << "Usage: \n"
	    "\t" + progname + " [Options] -f config-file \n\n"
	    "Options: \n"
	    "    -b		base directory\n"
	    "    -s		save Message\n"
	    "    -d		submit Message\n"
	    "    -e		Fetch submit Message\n"
	    "    -g		Fetch deliver Message\n"
	    "    -j		Fetch session Message\n"
	    "    -u		Update submit Message\n"
	    "    -c		Clean submit Message\n"
	    "    -a		attributes dictionary test\n"
	    "    -v		attributes value dictionary test\n"
	    "    -r		route set test\n"
	    "    -p [in | out]	packet test\n"
	    "	 -h		host IP address\n"
	    "    -i [service Id] Service ID\n"
	    "    -t [dest no]   Destionation No.\n"
	    "    -f		Monitor Config file name\n"
	    "    -k [text]	message content\n"
	    "    -x		debug indicator"
	 << endl;

    exit(1);
}

int main(int argC, char* argV[]) {

    int		argval;
    char	logfile[256];
    char*	file = 0;
    Octet	buffer[256];
    string	confFile;
    int		test_case = 0;
    char*	host = 0;
    char*	serviceid = 0;
    char*	destno = 0;
    char*	msgcont = 0;
    int		direct = 0;

    // get program name
    if ((progName = strrchr(argV[0], '/')) == NULL) {
	progName = argV[0];
    } else {
	progName++;
    }

    // parse program options
    while ((argval = getopt(argC, argV, "k:b:sdxp:f:avreh:i:t:gjuc")) != EOF) {
	switch (argval) {
	    case 'b':
		baseDir = optarg;
		break;
	    case 's':
		test_case = tcSaveMessage;
		break;
	    case 'd':
		test_case = tcSubmitMessage;
		break;
	    case 'e':
		test_case = tcFetchSubmit;
		break;
	    case 'a':
	 	test_case = tcAttrDict;
		break;	
	    case 'v':
		test_case = tcAttrValueDict;
		break;
	    case 'r':
		test_case = tcRoute;
		break;
	    case 'p':
		test_case = tcPacket;
		if (!strcmp(optarg, "in")) {
		    direct = DIRECTIN;
		} else {
		    direct = DIRECTOUT;
		}
	  	break;
            case 'g':
                test_case = tcFetchDeliver;
                break;
            case 'j':
                test_case = tcFetchSession;
                break;
            case 'u':
                test_case = tcUpdateSubmit;
                break;
            case 'c':
                test_case = tcCleanQueue;
                break;
	    case 'h':
		host = optarg;
		break;
	    case 't':
		destno = optarg;
		break;
	    case 'i':
		serviceid = optarg;
		break;
	    case 'f':
		file = optarg;
		break;
	    case 'k':
		msgcont = optarg;
		break;
	    case 'x':
		Debug = true;
		break;
	    case '?':
		usage();
	    default:
		usage();
	}

    }

    if (file == 0) {
	usage();
    }

    // get log file
    sprintf(logfile, "%s/%s", logDir, logFile);
    Logger::setLogFile(logfile);
    Logger::setProgName(progName);
    Logger::setDebug(Debug);

    // get config file
    sprintf((char *)buffer, "%s/%s", baseDir, file);
    confFile = (char *)buffer;

    Monitor monitor(confFile, threadNum);
    Logger::Debug("Init Monitor ...");
    monitor.init();
    Logger::Debug("... Done");


    int rt = 0;

    if (test_case == tcPacket && direct == DIRECTIN) {
	int 	sockfd;
	//short	port = 5008;
	short	port = 5002;

	if (host == 0) {
	    host = "192.168.100.36";
	}

	struct sockaddr_in	servaddr;
	sockfd = socket(AF_INET, SOCK_STREAM, 0);
	
	bzero(&servaddr, sizeof(servaddr));
	servaddr.sin_family = AF_INET;
	servaddr.sin_port = htons(port);
	servaddr.sin_addr.s_addr = inet_addr(host);
	if (connect(sockfd, (struct sockaddr*)&servaddr, sizeof(servaddr))
		< 0) {
	    perror("connect error:");
	    exit(1);
	}
	Octet	buffer[1024], line[1024];
	pOctets	ptr;
	UInt	bodylength;
	UInt	length;

    	UInt sequence = 100;
    	//UInt sequence = 0;
    	UInt msgType = SMSubmit;
    	//UInt msgType = 0;
	//cwz test unicom 0808
	for(int j=0; j< 2; j++)
    {
	sequence++;		
	
    	length = 12;

    	MessageBody* body = new MessageBody();
	UShort len;

    	// build body fileds

	// VSP_ID
	SMGAttribute* attr = SMGAttrDict::getAttrByType(ATVSPId);

	String VSPId("cmims");
	len = VSPId.length();

	SMGAttrValuePair* pair =
        	new SMGAttrValuePair(attr->getName(), ATVSPId,
			attr->getValueType(), len, VSPId);

	body->addField(ATVSPId, pair);

    	// Src_Terminal_Id 
    	attr = SMGAttrDict::getAttrByType(ATSrcTerminalId);

	String srcNo("8018");
	len = srcNo.length();

    	pair = new SMGAttrValuePair(attr->getName(), ATSrcTerminalId,
                    attr->getValueType(), len, srcNo);

    	body->addField(ATSrcTerminalId, pair);

    	// Dest_Terminal_Id
//	String destNo("13151447174");
	String destNo("13316832611");
	if (destno != 0) {
	    destNo = destno;
 	}
	len = destNo.length();

        attr = SMGAttrDict::getAttrByType(ATDestTerminalId);
        pair = new SMGAttrValuePair(attr->getName(), ATDestTerminalId,
                attr->getValueType(), len, destNo);

        body->addField(ATDestTerminalId, pair);

	// ServiceId
	//String serviceId("PSW");
	String serviceId("YXTZDG");
	//String serviceId("YXTZDW");
	if (serviceid != 0) {
	    serviceId = serviceid;
	}
	len = serviceId.length();

        attr = SMGAttrDict::getAttrByType(ATServiceId);
        pair = new SMGAttrValuePair(attr->getName(), ATServiceId,
                attr->getValueType(), len, serviceId);

        body->addField(ATServiceId, pair);

	// Fee_Type
	String feeType("03");
	len = serviceId.length();

        attr = SMGAttrDict::getAttrByType(ATFeeType);
        pair = new SMGAttrValuePair(attr->getName(), ATFeeType,
                attr->getValueType(), len, feeType);

        body->addField(ATFeeType, pair);

	// Content
	//String content("unicom test");
	String content("发送计费包");
        if (msgcont != 0) {
	    content = msgcont;
	}

	strcpy((char *)line, content.c_str());
        len = content.length();

        attr = SMGAttrDict::getAttrByType(ATContent);
        pair = new SMGAttrValuePair(attr->getName(), ATContent,
                attr->getValueType(), len, line);

        body->addField(ATContent, pair);

	// Data_Type
        Octet dataType;
        dataType = DTText;
        //dataType = DTRing;

        attr = SMGAttrDict::getAttrByType(ATDataType);
        pair = new SMGAttrValuePair(attr->getName(), ATDataType,
                attr->getValueType(), 1, dataType);

        body->addField(ATDataType, pair);
	//  ATRegisteredDelivery
        Octet  registeredDelivery;
         registeredDelivery = 2;
        attr = SMGAttrDict::getAttrByType( ATRegisteredDelivery);
        pair = new SMGAttrValuePair(attr->getName(),  ATRegisteredDelivery,
                attr->getValueType(), 1,  registeredDelivery);
        body->addField(ATRegisteredDelivery, pair);

	//  ATFeeUserType
        Octet  feeUserType;
         feeUserType = 0;
        attr = SMGAttrDict::getAttrByType( ATFeeUserType);
        pair = new SMGAttrValuePair(attr->getName(),  ATFeeUserType,
                attr->getValueType(), 1,  feeUserType);
        body->addField(ATFeeUserType, pair);

	//   ATFeeCode
        String   feeCode("600");
        attr = SMGAttrDict::getAttrByType(ATFeeCode);
        pair = new SMGAttrValuePair(attr->getName(), ATFeeCode,
                attr->getValueType(), feeCode.length(), feeCode);
        body->addField( ATFeeCode, pair);

	//   ATMOTFlag
        Octet   motFlag;
	motFlag=3;
        attr = SMGAttrDict::getAttrByType(  ATMOTFlag);
        pair = new SMGAttrValuePair(attr->getName(), ATMOTFlag,
                attr->getValueType(), 1, motFlag);
        body->addField( ATMOTFlag, pair);

	// Data_Encode
       // Octet dataEncode = DETxtEng;
        Octet dataEncode = 2;
        //Octet dataEncode = 178;

        attr = SMGAttrDict::getAttrByType(ATDataEncode);
        pair = new SMGAttrValuePair(attr->getName(), ATDataEncode,
                attr->getValueType(), 1, dataEncode);

        body->addField(ATDataEncode, pair);

	// compose body packet
	MessageFields* fields = body->getAllFields();

	if ((bodylength =
            SMGUtility::pairsToOctets(fields, buffer+12, 1012)) < 0) {
                // create message packet body error
        	Logger::log(L_ERR, "create packet body error");
        	exit(2);
        }

	length += bodylength;

	Logger::Debug("Sending Message with type[%d], sequence[%d], length: %d",
		msgType, sequence, length);

	ptr = buffer;

	UInt n = htonl(length);
	memcpy(ptr, &n, sizeof(UInt));
    	ptr += sizeof(UInt);

    	msgType = htonl(msgType);
    	memcpy(ptr, &msgType, sizeof(UInt));
    	ptr += sizeof(UInt);

    	sequence = htonl(sequence);
    	memcpy(ptr, &sequence, sizeof(UInt));
    	ptr += sizeof(UInt);

    	//memcpy(ptr, line, bodylength);

        if (write(sockfd, (void *)buffer, length) != length) {
            // write socket error
            perror("write error:");
	    exit(1);
        }

	// Read reply packet
        if (readLength(sockfd, &length) != sizeof(UInt)) {
            // read socket error
            Logger::log(L_ERR, "readLength error");
	    exit(1);
	}

	Logger::Debug("Get Reply message, total length: %d", length);

	length -= 4;
	if (length > 1024) {
	    Logger::Debug("Too long");
	    exit(3);
	}

	if (read(sockfd, buffer, length) != length) {
            Logger::log(L_ERR, "read packet error");
	    exit(1);
	}

	
	//MessageHeader* header = createHeader(buffer);
	ptr = buffer + 8;
	length -= 8;

	body = createBody(ptr, length);
    }//end for	
	sleep(14400);

    } else if (test_case == tcPacket && direct == DIRECTOUT) {
	int 	sockfd;
//	short	port = 5001;
	short	port = 5007;

	if (host == 0) {
	    host = "192.168.100.96";
	}

	struct sockaddr_in	servaddr;
	sockfd = socket(AF_INET, SOCK_STREAM, 0);
	
	bzero(&servaddr, sizeof(servaddr));
	servaddr.sin_family = AF_INET;
	servaddr.sin_port = htons(port);

	servaddr.sin_addr.s_addr = inet_addr(host);

	if (connect(sockfd, (struct sockaddr*)&servaddr, sizeof(servaddr))
		< 0) {
	    perror("connect error:");
	    exit(1);
	}

	Octet	buffer[1024];
	pOctets	ptr;
	UInt	bodylength;
	UInt	length;

    	UInt sequence;
    	UInt msgType;

	for ( ; ;) {
	// Read reply packet
        if (readLength(sockfd, &length) != sizeof(UInt)) {
            // read socket error
            Logger::log(L_ERR, "readLength error");
	    exit(1);
	}

	Logger::Debug("Get message, total length: %d", length);

	length -= 4;
	if (length > 1024) {
	    Logger::Debug("Too long");
	    exit(3);
	}

	if (read(sockfd, buffer, length) != length) {
            Logger::log(L_ERR, "read packet error");
	    exit(1);
	}

	MessageHeader* header = createHeader(buffer);
	msgType = header->getMsgType();
	sequence = header->getSequence();

	Logger::Debug("Got message[%d], type[%d]", sequence, msgType);

	ptr = buffer + 8;
	length -= 8;

	MessageBody* body = createBody(ptr, length);

	// Send a reply message
	msgType++;

    	length = 12;

    	body = new MessageBody();
	UShort len;

    	// build body fileds

    	// Reply_Message
	String replyMsg("Received");
	len = replyMsg.length();

        SMGAttribute* attr = SMGAttrDict::getAttrByType(ATReplyMessage);
        SMGAttrValuePair* pair =
		new SMGAttrValuePair(attr->getName(), ATReplyMessage,
                attr->getValueType(), len, replyMsg);

        body->addField(ATReplyMessage, pair);

	// Error_Code
        UInt errCode = EC_OK;

        attr = SMGAttrDict::getAttrByType(ATErrorCode);
        pair = new SMGAttrValuePair(attr->getName(), ATErrorCode,
                attr->getValueType(), sizeof(UInt), errCode);

        body->addField(ATErrorCode, pair);

	// compose body packet
	MessageFields* fields = body->getAllFields();

	if ((bodylength =
            SMGUtility::pairsToOctets(fields, buffer+12, 1012)) < 0) {
                // create message packet body error
        	Logger::log(L_ERR, "create packet body error");
        	exit(2);
        }

	length += bodylength;

	Logger::Debug("Sending Message with type[%d], sequence[%d], length: %d",
		msgType, sequence, length);

	ptr = buffer;

	UInt n = htonl(length);
	memcpy(ptr, &n, sizeof(UInt));
    	ptr += sizeof(UInt);

    	msgType = htonl(msgType);
    	memcpy(ptr, &msgType, sizeof(UInt));
    	ptr += sizeof(UInt);

    	sequence = htonl(sequence);
    	memcpy(ptr, &sequence, sizeof(UInt));
    	ptr += sizeof(UInt);

    	//memcpy(ptr, line, bodylength);
		
        if (write(sockfd, (void *)buffer, length) != length) {
            // write socket error
            perror("write error:");
	    exit(1);
        }
	}// for

    } else if (test_case == tcSaveMessage) {
        MessageDAO* dao = MessageDAOFactory::getDAO();
	// save message to database
	UInt sequence;
	UInt gwSequence;
       	//UInt msgType = SMSubmit;
       	UInt msgType = 0;
	//UInt VSPSequence = 1;
	UInt VSPSequence = 0;
	String VSPId = "test";
	String sourceNo = "13902433030";
	String destNo = "95802";
	String serviceId = "001";
	Octet feeUserType = '2';
	String feeType = "01";
	String feeCode = "00";
	String feeUserId = "1390243";
	Octet dataType = 'T';
	Octet dataEncode = 'F';
	Octet regDelivery = 1;

	String content = "Hello, Linux!中文，可以嘛？";
	String body = "----Hello, Linux!中文，可以嘛？----";
	int bodyLength =body.length();

        Octet buffer[2048];
	strcpy((char *)buffer, body.c_str());
	pOctets ptr = buffer;
	
	// base64 encode
	body = SMGUtility::base64Encode(ptr, bodyLength);
	bodyLength = body.length();

	Octet	bodyDecoded[256];
	int	len = SMGUtility::base64Decode(body, bodyDecoded, 256);
	bodyDecoded[len] = '\0';
	Logger::Debug("base64 decode: %s", bodyDecoded);
	
	// save Message to database
	rt = dao->saveMessage(sequence,
                        gwSequence,
                        msgType,
                        VSPSequence,
                        VSPId,
                        sourceNo,
                        destNo,
                        serviceId,
                        feeUserType,
                        feeType,
                        feeCode,
                        feeUserId,
                        dataType,
                        dataEncode,
                        regDelivery,
			content,
                        bodyLength,
                        body);

	Logger::Debug("sequence = %d", sequence);
	Logger::Debug("gwSequence = %d", gwSequence);

    } else if (test_case == tcSubmitMessage) {
        MessageDAO* dao = MessageDAOFactory::getDAO();
	// save message to database
	UInt sequence = 1;
	UInt gwSequence = 1;
	int  blockTotal = 1;
	UInt blockNo = 0;
	UInt queue = 1;
	UInt routeId = 1;
       	UInt msgType = SMSubmit;
	UInt VSPSequence = 1;
	String VSPId = "1";
	String sourceNo = "1";
	String destNo = "1";
	String serviceId = "1";
	String feeType = "1";
	Octet regDelivery = 1;
	int contentLength = 1;
	//String  content = "Guy, make it count!";
	String  content = "1";
	int ifEncoded = BASE64CODEC;
	int status = MSGReady;

	// save Message to database
	rt = dao->addMessageSubmit(sequence,
                        gwSequence,
			blockTotal,
			blockNo,
			queue,
			routeId,
                        msgType,
                        VSPSequence,
                        VSPId,
                        sourceNo,
                        destNo,
			serviceId,
                        feeType,
                        regDelivery,
                        content,
                        contentLength,
			ifEncoded,
			status);

	Logger::Debug("addMessageToQueue return: %d", rt);

    } else if (test_case == tcFetchSubmit) {

        MessageDAO* dao = MessageDAOFactory::getDAO();

	char	line[64];
	sprintf(line,"%d,%d", MSGReady, MSGDelTempFail);
	string 	timeoutStatus = line;
	int	timeoutSeconds = TIMEOUTSECONDS;
	sprintf(line,"%d", MSGDelTempFail);
        string 	retryStatus = line;
        int 	overRetry = DELRETRYTIMES;
	sprintf(line,"%d", MSGDelPermFail);
        string 	uncondStatus = line;
	UInt	sequence;
        int	queue, routeid, status, returnCode;
	int	retryTimes, keptTime, returnType;
	string	VSPId, sourceNo, destNo, serviceId, feeType;
	
	Logger::Debug("timeoutStatus:%s", timeoutStatus.c_str());
	Logger::Debug("timeoutSeconds:%d", timeoutSeconds);
	Logger::Debug("retryStatus:%s", retryStatus.c_str());
	Logger::Debug("retryTimes:%d", overRetry);
	Logger::Debug("uncondStatus:%s", uncondStatus.c_str());

	rt = dao->fetchMessageSubmit(timeoutStatus,
                        timeoutSeconds,
                        retryStatus,
                        overRetry,
                        uncondStatus,
                        sequence,
                        queue,
                        routeid,
                        VSPId,
                        sourceNo,
                        destNo,
			serviceId,
                        status,
                        returnCode,
                        retryTimes,
                        feeType,
                        keptTime,
                        returnType);

	Logger::Debug("fetMessageSubmit return: %d", rt);
	if (rt == 0) {
	    Logger::Debug("sequence: %d", sequence);
	    Logger::Debug("queue: %d, routeid: %d", queue, routeid);
	    Logger::Debug("VSPId: %s", VSPId.c_str());
	    Logger::Debug("sourceNo: %s, destNo: %s",
			sourceNo.c_str(), destNo.c_str());
	    Logger::Debug("status: %d, returnCode: %d", status, returnCode);
	    Logger::Debug("retryTimes: %d", retryTimes);
	    Logger::Debug("feeType: %s", feeType.c_str());
	    Logger::Debug("keptTime: %d, returnType: %d", keptTime, returnType);
 	}

    } else if (test_case == tcAttrDict) {
	SMGAttribute* attr;
	String attrName = "Src_Terminate_Id";
	Octet  attrType = 0x03;
	int i;

        attr = SMGAttrDict::getAttrByType(attrType);	
	if (attr == 0) {
	    cerr << "No attibute found" << endl;
	} else {
	    cout << "Attribute Name: " << attr->getName() << endl;
	    i = attr->getType();
	    cout << "Type: " << i << endl;
	    cout << "Value Type: " << attr->getValueType() << endl;
	}

        attr = SMGAttrDict::getAttrByName(attrName);	
	if (attr == 0) {
	    cerr << "No attibute found" << endl;
        } else {
            cout << "Attribute Name: " << attr->getName() << endl;
	    i = attr->getType();
            cout << "Type: " << i << endl;
            cout << "Value Type: " << attr->getValueType() << endl;
        }

    } else if (test_case == tcAttrValueDict) {
        SMGAttrValue* attrValue;
        string  attrName = "Data_Type";
        UInt    value = 1;

        attrValue = SMGAttrValueDict::getValueByType(attrName, value);
        if (attrValue == 0) {
            cerr << "No attibute value found" << endl;
        } else {
            cout << "Attribute: " << attrName << endl;
            cout << "Value Name: " << attrValue->getValueName() << endl;
            cout << "Value: " << attrValue->getValue() << endl;
        }
	
    } else if (test_case == tcRoute) {
	SMGRoute* route = SMGRouteHelper::routeSelect("", "139", "", "");
	if (route == 0) {
	    cerr << "No route seleted" << endl;
	} else {
	    cout <<  "Route Id: " << route->getId() << endl;
	    cout << "Queue: " << route->getQueue() << endl;

	}
    } else if (test_case == tcFetchDeliver) {

        MessageDAO* dao = MessageDAOFactory::getDAO();

	char    line[65];
        sprintf(line,"%d", RMSGReady);
        string  timeoutStatus = line;
        int     timeoutSeconds = TIMEOUTSECONDS;
        sprintf(line,"%d", RMSGDelTempFail);
        string  retryStatus = line;
        int     overRetry = DELRETRYTIMES;

        long    smcid = 0;
        UInt    gwsequence, sequence, vspSequence = 0;
        string  sourceNo, destNo, msgcontent;
        int     regdelivery, msglength;
        int     ifencode, retrytimes, returntype;

        Logger::Debug("timeoutStatus:%s", timeoutStatus.c_str());
        Logger::Debug("timeoutSeconds:%d", timeoutSeconds);
        Logger::Debug("retryStatus:%s", retryStatus.c_str());
        Logger::Debug("retryTimes:%d", overRetry);

	destNo = "09580,8610";

        Logger::Debug("destNo:%s", destNo.c_str());
        rt = dao->fetchMessageDeliver(timeoutStatus,
                        timeoutSeconds,
                        retryStatus,
                        overRetry,
                        destNo,
                        sequence,
                        sourceNo,
                        regdelivery,
                        gwsequence,
                        msglength,
                        msgcontent,
                        ifencode,
                        retrytimes,
			vspSequence,
                        returntype);

        Logger::Debug("fetMessageDeliver return: %d", rt);
        if (rt == 0) {
            Logger::Debug("destNo:%s", destNo.c_str());
            Logger::Debug("sequence: %d", sequence);
            Logger::Debug("smcid: %d", smcid);
            Logger::Debug("sourceNo: %s, destNo: %s",
                        sourceNo.c_str(), destNo.c_str());
            Logger::Debug("regdelivery: %d, gwsequence: %d", regdelivery, gwsequence);
            Logger::Debug("msglength: %d", msglength);
            Logger::Debug("msgcontent: %s", msgcontent.c_str());
            Logger::Debug("ifencode: %d", ifencode);
            Logger::Debug("retrytimes: %d", retrytimes);
            Logger::Debug("returntype: %d", returntype);
        }
    } else if (test_case == tcFetchSession) {

        MessageDAO* dao = MessageDAOFactory::getDAO();

        char    line[64];
        sprintf(line,"%d,%d", MSGReady, MSGDelTimeout);
        string  timeoutStatus = line;
        int     timeoutSeconds = TIMEOUTSECONDS;
        sprintf(line,"%d", RMSGDelTempFail);
        string  retryStatus = line;
        int     overRetry = DELRETRYTIMES;

        UInt    sequence, vspSequence;
        string  vspid, sourceNo, destNo, feetype, resptime;
        UInt     gwsequence; 
	int	status, returncode, returntype;

        Logger::Debug("timeoutStatus:%s", timeoutStatus.c_str());
        Logger::Debug("retryStatus:%s", retryStatus.c_str());
        Logger::Debug("timeoutSeconds:%d", timeoutSeconds);
        Logger::Debug("retryTimes:%d", overRetry);

	destNo = "095801,869580";

        rt = dao->fetchMessageSession(timeoutStatus,
                        retryStatus,
                        timeoutSeconds,
                        overRetry,
                        destNo,
                        sequence,
                        gwsequence,
                        status,
                        returncode,
			vspSequence,
                        returntype);

        Logger::Debug("fetMessageSession return: %d", rt);
        if (rt == 0) {
            Logger::Debug("sequence: %d", sequence);
            Logger::Debug("gwsequence: %d", gwsequence);
            Logger::Debug("vspid: %d", vspid.c_str());
            Logger::Debug("sourceNo: %s, destNo: %s",
                        sourceNo.c_str(), destNo.c_str());
            Logger::Debug("resptime: %s", resptime.c_str());
            Logger::Debug("status: %d", status);
            Logger::Debug("returncode: %d", returncode);
            Logger::Debug("feetype: %s", feetype.c_str());
            Logger::Debug("returntype: %d", returntype);
        }
    } else if (test_case == tcUpdateSubmit) {

        MessageDAO* dao = MessageDAOFactory::getDAO();

        int     sequence=16;
        int     queueid=1001;
        int     route=88;
        int     status=4;
        int     errcode=8;
        int     retrytimes=3;

        Logger::Debug("sequence:%d", sequence);
        Logger::Debug("queueid:%d", queueid);
        Logger::Debug("route:%d", route);
        Logger::Debug("status:%d", status);
        Logger::Debug("errCode:%d", errcode);
        Logger::Debug("retrytimes:%d", retrytimes);

        rt = dao->updateMessageSubmit(sequence,
                        queueid,
                        route,
                        status,
                        errcode,
                        retrytimes);

        Logger::Debug("updateMessageSubmit return: %d", rt);
        if (rt == 0) {
            Logger::Debug("Update OK.");
        }
    } else if (test_case == tcCleanQueue) {

        MessageDAO* dao = MessageDAOFactory::getDAO();

        char    line[64];
        sprintf(line,"%d,%d,%d,%d", MSGDelPermFail, MSGDelTimeout, MSGDelOverTimes, MSGRespFail);
        string  Statuses = line;
        int     RecordCount=0;

        Logger::Debug("Statuses:%s", Statuses.c_str());

        rt = dao->cleanQueueSubmit(Statuses, RecordCount);

        Logger::Debug("cleanQueueSubmit return: %d", rt);
        if (rt == 0) {
            Logger::Debug("CleanQueue OK.");
            Logger::Debug("RecordCount:%d",RecordCount);
        }
///////////////////////////////////////////////////////////////
    //} else {
    //	cout << "Unspecified test case!" << endl;
	//exit(2);
///////////////////////////////////////////////////////////////
    } else {
	string msg = "打到法轮功德圆满！";
	string token = "圆满！";
	UInt pos;

	pos = msg.find(token, 0);
	if (pos != string::npos) {
	    cout << "Found! Position at " << pos << endl;
	} else {
	    cout << "Not Found!" << endl;
	}
    }

    return 0; 

}

int readLength(int fd, UInt* length) {
    UInt        len;
    int         n;

    if ((n = read(fd, &len, 4)) != 4) {
        // read length error
        Logger::Debug("read return: %d", n);
	perror("read error:");
        return n;
    }

    *length = ntohl(len);

    return 4;
}

MessageBody* createBody(const pOctets request, int length) {

    MessageFields* fields = SMGUtility::octetsToPairs(request, length);

    if (fields == NULL) {
        // unpack packet error
        Logger::log(L_ERR, "createBody error");
        return NULL;
    }

    MessageBody* body = new MessageBody(length, request, fields);

    if (body == NULL) {
        Logger::log(L_ERR, "createBody: no memory");
        exit(1);
    }

    return body;
}

MessageHeader* createHeader(const pOctets head) {
    UInt        msgtype, sequence;
    int         length;
    pOctets     ptr;

    ptr = head;
    length = sizeof(UInt) + sizeof(UInt);

    memcpy(&msgtype, ptr, sizeof(UInt));
    ptr += 4;

    memcpy(&sequence, ptr, sizeof(UInt));

    MessageHeader* header = new MessageHeader(ntohl(msgtype),
                                        ntohl(sequence),
                                        length);

    return header;
}

