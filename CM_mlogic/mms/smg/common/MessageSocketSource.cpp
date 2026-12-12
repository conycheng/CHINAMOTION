/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSocketSource.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <sys/time.h>
#include <sys/types.h>
#include <unistd.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <arpa/inet.h>
#include <errno.h>
#include <string.h>
#include "MessageSocketSource.h"
#include "Logger.h"
#include "SMGMsgTypeDef.h"
#include "SMGAttrDef.h"
#include "SMGAttrValueDef.h"
#include "ErrorHandle.h"

MessageSocketSource::MessageSocketSource() :
	_ifInit(false),
	_listenfd(0),
	_connfd(0) { 
   
    // Initializaton pthread mutexs

    pthread_mutex_init(&_rMutex, NULL);
    pthread_mutex_init(&_wMutex, NULL);

}

MessageSocketSource::~MessageSocketSource() {

}
    
int MessageSocketSource::getConfig() {
    // Parse XML file to generate configuration
    int rt = 0;
    const char* xmlFile = _confFile.c_str();

    DOMParser*          parser;
    DOMTreeErrorReporter*       errReporter;

    if (XMLParseHelper::initXmlParser(&parser, &errReporter) != 0) {
        return SMG_EXML;
    }

    //
    //  Parse the XML file, catching any XML exceptions that might propogate
    //  out of it.
    //
    bool errorsOccured = false;
    try {
        parser->parse(xmlFile);
        int errorCount = parser->getErrorCount();
        if (errorCount > 0) {
            errorsOccured = true;
        }
    }
    catch (const XMLException& e) {
        cerr << "An error occured during parsing\n   Message: "
             << DOMString(e.getMessage()) << endl;
        errorsOccured = true;
    }
    catch (const DOM_DOMException& e)
    {
       cerr << "A DOM error occured during parsing\n   DOMException code: "
             << e.code << endl;
        errorsOccured = true;
    }
    catch (...)
    {
        cerr << "An error occured during parsing\n " << endl;
        errorsOccured = true;
    }

    // If the parse was successful, output the document data from the DOM tree
    if (!errorsOccured && !errReporter->getSawErrors()) {
        DOM_Node doc = parser->getDocument();

        try {
            parseXML(_conf, doc);

        }
        catch (XMLException& e) {
            cerr << "An error occurred during creation of output transcoder. Msg is:"
                 << endl
                 << DOMString(e.getMessage()) << endl;
            rt = SMG_EXML;
	}

    } else {
        rt = SMG_EXML;
    }

    XMLParseHelper::termXmlParser(&parser, &errReporter);

    return rt;
}

void MessageSocketSource::parseXML(SocketSourceConf& conf,
			DOM_Node& startNode) {

    DOM_Node    child, child1;
    string	blank;

    //Logger::Debug("Parse SocketSource Config ..." + blank);

    child = startNode.getFirstChild();

    while (child != 0) {
        // Look for Start-Tag <SocketSource>.
        if (child.getNodeType() == DOM_Node::ELEMENT_NODE) {
            DOMString nodeName = child.getNodeName();
            if (nodeName.equals("SocketSource")) {
                break;
            }
        }

        child = child.getNextSibling();
    }

    child = child.getFirstChild();


    while (child != 0) {

        DOMString  pNodeName = child.getNodeName();
	DOMString  pNodeValue;

        if (pNodeName.equals("Update")) {
            //Logger::Debug("Update: " + XMLParseHelper::getTextValue(child));
        }

        if (pNodeName.equals("VSP_ID")) {
            //Logger::Debug("VSP_ID: " + XMLParseHelper::getTextValue(child));
            conf.setVSPId(XMLParseHelper::getTextValue(child));
        }

        if (pNodeName.equals("ServicePort")) {
            //Logger::Debug("ServicePort: " +
	    //		XMLParseHelper::getTextValue(child));

            const char *p = XMLParseHelper::getTextValue(child).c_str();
	    UShort	port = atoi(p);
            conf.setServicePort(port);
        }

        if (pNodeName.equals("Client")) {
            //Logger::Debug("Client:" + blank);

	    // get client attributes
	    DOM_NamedNodeMap attributes = child.getAttributes();
            int attrCount = attributes.getLength();
            for (int i = 0; i < attrCount; i++) {
                DOM_Node  attribute = attributes.item(i);
		pNodeName = attribute.getNodeName();
		if (pNodeName.equals("IP")) {
		    pNodeValue = attribute.getNodeValue(); 
		    const char* p = pNodeValue.transcode();
		    string ipString(p);
		    //Logger::Debug("\tIP:" + ipString);
		    UInt clientIP = inet_addr(p);
		    //int clientIP = inet_addr(p);
#ifdef SOLARIS
                    if (clientIP == (in_addr_t)-1) {
                        //Logger::log(L_ERR, "invalid IP Address: %s", p);
                        continue;
                    }
#else
		    if (clientIP == INADDR_NONE) {
			//Logger::log(L_ERR, "invalid IP Address: %s", p);
			continue;
		    }
#endif
		    conf.setClientIP(clientIP);
		}
		
		if (pNodeName.equals("SecretKey")) {
		    pNodeValue = attribute.getNodeValue(); 
		    string key(pNodeValue.transcode());
		    //Logger::Debug("\tSecretKey:" + key);
		    conf.setClientKey(key);
		}
	    } // for 
        } // Client Element

        child = child.getNextSibling();
    }

    //Logger::Debug(" ... Done." + blank);
}

int MessageSocketSource::init(string confFile) {

    //Logger::Debug("MessageSocketSource: init");

    // Get configuraion
    _confFile = confFile;

    if (getConfig() != 0) {
	Logger::log(L_ERR, "MessageSocketSource init: get configuration error");
	return -1;
    }

    _ifInit = true;

    return 0;
}

/* Concurrent listening queues */
const int MessageSocketSource::_ListenQ = 1;

int MessageSocketSource::initSocket() {
    //Initization Socket
    struct sockaddr_in	servaddr;
    UShort		port;
    int			on = 1;
    int			listenfd;

    //Logger::Debug("MessageSocketSource: InitSocket");
    port = _conf.getServicePort();

    // get socket description
    if ((listenfd = socket(AF_INET, SOCK_STREAM, 0)) == -1) {
	Logger::log(L_ERR, "initSocket: socket error: %s",
			strerror(errno));
	return SMG_ESOCK;
    }

    // set socket option:
    // address reused
    if (setsockopt(listenfd, SOL_SOCKET, SO_REUSEADDR,
		(const void*)&on, sizeof(on)) == -1) {
	Logger::log(L_ERR, "initSocket: reused address error: %s",
			strerror(errno));

	return SMG_ESOCK;
    }

#ifdef  SO_REUSEPORT
    // port reused
    if (setsockopt(listenfd, SOL_SOCKET, SO_REUSEPORT,
		(const void*)&on, sizeof(on)) == -1) {
	Logger::log(L_ERR, "initSocket: reused port error: %s",
			strerror(errno));

	return SMG_ESOCK;
    }

#endif

    // set server socket address parameters
    memset(&servaddr, 0, sizeof(servaddr));

    servaddr.sin_family = AF_INET;
    servaddr.sin_addr.s_addr = htonl(INADDR_ANY);
    servaddr.sin_port = htons(port);

    // Bind socket fd
    if (bind(listenfd, (struct sockaddr*)&servaddr, sizeof(servaddr)) == -1) {
	Logger::log(L_ERR, "initSocket: bind error: %s",
			strerror(errno));

	return SMG_ESOCK;
    } 

    // server listen
    if (listen(listenfd, _ListenQ) == -1) {
	Logger::log(L_ERR, "initSocket: listen error: %s",
			strerror(errno));
	return SMG_ESOCK;
    } 

    // save the listenfd
    _listenfd = listenfd;

    return 0;
}

int MessageSocketSource::begin() {
 
     // Doing necessary work before can read request
     // from client

    // Initialize service 

    if (!_ifInit) {
	// SocketSource has not been initialized
	Logger::log(L_ERR, "please init MessageSource first!");
	return SMG_EFATAL;
    }

    if (_listenfd == 0) {
        if (initSocket() != 0) {
	    Logger::log(L_ERR, "init socket error");
	    return SMG_EFATAL;
	}
    }

    int rt = acceptConnection();

    return rt;
}
    
int MessageSocketSource::end() {
     // Close socket connection
    if (_connfd != 0) {
	close(_connfd);
    }

    if (_listenfd != 0) {
	close(_listenfd);
    }

    return 0;
}

int MessageSocketSource::acceptConnection() {
#ifdef SOLARIS
    size_t		addrlen;
#else
    socklen_t		addrlen;
#endif

    struct sockaddr_in	cliaddr;
    int			connfd;

    // waiting client connecting
    addrlen = sizeof(cliaddr);

    for ( ; ; ) {
	if ((connfd = accept(_listenfd, (struct sockaddr *)&cliaddr, &addrlen))
		== -1) {
	    if (errno == EINTR) {
		// Interrupted, continue
		continue;
	    }
	}	

	if (connfd == -1) {
	    Logger::log(L_ERR, "accept error: %s", strerror(errno));

	    return SMG_ESOCK;
	}


	if (authClient(cliaddr.sin_addr.s_addr) == 0) {
	    Logger::Debug("connect from client: %s",
			inet_ntoa(cliaddr.sin_addr));

	    if (_connfd != 0) {
		// New connection from the qualified client.
		// Old connection closed??
		close(_connfd);
	    }

	    // save connected socket
	    _connfd = connfd;

	    return 0;
	} else {
	    Logger::log(L_WARN, "connect from unknown client: %s",
			inet_ntoa(cliaddr.sin_addr));

	    close(connfd);

	    if (_connfd != 0) {
		// connection existed.
		return 0;
	    }

	    continue;
	}

    }

    return 0;
}

int MessageSocketSource::readableTimeout(int fd, int sec) {
    fd_set	rset;
    struct timeval	waittv;

    FD_ZERO(&rset);
    FD_SET(fd, &rset);

    waittv.tv_sec = sec;
    waittv.tv_usec = 0;

    int rt = 0;
    while (1) {
        rt = select(fd + 1, &rset, NULL, NULL, &waittv);
	if (rt == -1) {
	    if (errno == EINTR) {
		// Interrupted, continue
		continue;
	    } else {
		break;
	    }
	} else {
	    break;
	}
    }

    if (rt == 0) {
	// Logger::Debug("socket read timeout");
	return SMG_ETIMEO;
    }

    if (rt == -1) {
	return SMG_ESOCK;
    }

    return 0;
}

int MessageSocketSource::readableWait(int sec) {
    int		rt, maxfd;
    fd_set	rset;
    struct timeval      waittv;

    
    FD_ZERO(&rset);

    for ( ; ; ) {
	rt = 0;

        FD_SET(_listenfd, &rset);
        FD_SET(_connfd, &rset);
        maxfd = max(_listenfd, _connfd) + 1;

	if (sec != 0) {
	    // waiting for timeout
    	    waittv.tv_sec = sec;
    	    waittv.tv_usec = 0;

            rt = select(maxfd, &rset, NULL, NULL, &waittv);

	} else {
            rt = select(maxfd, &rset, NULL, NULL, NULL);
	}

        if (rt == -1) {
	    if (errno == EINTR) {
		// Interrupted, continue
		continue;
	    }
	}

	if (rt == 0) {
	    // Timeout
	    return SMG_ETIMEO;
	}

	if (FD_ISSET(_connfd, &rset)) {
	    // connected socket readable
	    Logger::Debug("connected socket readable");
	    return SMG_OK;
	}
        

	if (FD_ISSET(_listenfd, &rset)) {
	    // listened socket readable, new connection requesting
	    // Logger::Debug("listening socket readable");

	    if ((rt = acceptConnection()) != 0) {
		return rt;
	    }

	}
    }

}


/* Max bytes of one request packet */
const UInt	MessageSocketSource::_MaxPacketLength;
#define		HEADERLEN		12

int MessageSocketSource::getMessage(Message** message, int timeosec) {
     // Catch the request packet from client,
     // generate Message object and return to called

    *message = NULL;

    int rt = 0;

    // Check if client connected
    if (_connfd == 0) {
	Logger::Debug("No connection now");
	if ((rt = acceptConnection()) != 0) {
	    return SMG_ESOCK;
	}
    }

    // Wait socket readable

    // Logger::Debug("Waiting socket readable");

    if ((rt = readableWait(timeosec)) != 0) {
	return rt;
    }

    // Read request packet
    for ( ; ; ) {
	UInt		length;
	pOctets		buffer, request;
	
	// 1. Read packet total length
	if (readLength(_connfd, &length) != sizeof(UInt)) {
	    // read socket error

	    // Fix me!
	    // close connection???

	    close(_connfd);
	    _connfd = 0;

	    return SMG_EREAD;
	}

	if (length < HEADERLEN) {
	    // incompleted request packet
	    Logger::log(L_INFO, "getMessage: invalid length: %d",
				length);
	    // Fix me!
	    // Get next???

	    close(_connfd);
	    _connfd = 0;

	    return SMG_EREAD;
	} else if (length > _MaxPacketLength) {
	   Logger::log(L_INFO, "getMessage: packet too long: %d",
			length);
	   // Fix me!
	   //
	    close(_connfd);
	    _connfd = 0; 

	    return SMG_EREAD;
        }

	// new packet buffer
	// 4 bytes length field
	length -= 4;
	buffer = new Octet[length];
	if (buffer == NULL) {
	    Logger::log(L_ERR, "getMessage: no memory");
	    exit(SMG_EFATAL);
	}

	request = buffer;

	// 2. Read total packet
	if (readPacket(_connfd, length, (void *)request) != length) {
	    // read socket error
	    Logger::log(L_ERR, "getMessage: incompleted packet");

	    // Fix me!
	    // close connection???

	    close(_connfd);
	    _connfd = 0;

	    // release buffer space
	    delete [] buffer;
	    buffer = NULL;

	    return SMG_EREAD;

	}

 	//Logger::Debug("Finished reading packet");

	// 3. create Message Header
	MessageHeader* header = createHeader(request);
	MessageBody* body = NULL;

	if (header == NULL) {
	    Logger::log(L_ERR, "MessageSocketSource: no memory");
	    exit(SMG_EFATAL);
	}

	Logger::Debug("Got message[%u], type: %d",
			header->getSequence(), header->getMsgType());

	// If recept Query_Link, return Query_Link_Ack
	// directly.
	UInt msgType = header->getMsgType();
	if (msgType == SMQueryLink) {
	    Logger::Debug("SMQueryLink message recepted");

	    msgType = SMQueryLinkAck;
	    header->setMsgType(msgType);

	    *message = new Message(header, body);
	    sendMessage(*message);

	    delete *message;
	    *message = NULL;

	    delete [] buffer;
	    buffer = NULL;

	    // Fix me: return or continue??
	    return SMG_ECONTENT;

	}
	
	// 4. create Message Body
	request += 8;
	length -= 8;

	body = createBody(request, length);

	//Logger::Debug("Body created");

	if (body == NULL) {
	    Logger::log(L_INFO, "getMessage: create body error");

	    // release header object
	    delete header;
	    header = NULL;

	    // release buffer 
	    delete [] buffer;
	    buffer = NULL;

	    // Get next request

	    continue;
	}

	// 5. return new-created message object  

    	*message = new Message(header, body);

        if (*message == NULL) {
            Logger::log(L_ERR, "MessageSocketSource: no memory");
            exit(SMG_EFATAL);
        }

        // release buffer
        delete [] buffer;
	buffer = NULL;

	// 6. check Message
        int errCode;
        string moreMsg;

        Logger::Debug("Check Message ...");
        errCode = checkMessage(*message, moreMsg);

        if (errCode != EC_OK) {
            // Message content invalid
            sendReply(header, errCode, moreMsg);

            delete *message;
            *message = NULL;

            // go on getting the next message
            Logger::Debug("Message content error");
	    return SMG_ECONTENT;

        }

    	return 0;
    } 

    return 0;
}

int MessageSocketSource::checkMessage(Message* message, string& moreMsg) {
    //UInt	errCode;
    UInt	sequence;
    SMGAttrValuePair* pair = NULL;
    SMGAttribute*	attr;
    String	attrName;
    string	strValue, VSPId;
    //UInt	intValue;
    //Octet	octValue;

    MessageHeader* header = message->getHeader();
    UInt	msgType = header->getMsgType();
    sequence = header->getSequence();

    switch (msgType) {
	case SMSubmitRespAck:
	case SMSubmitRecpAck:
	case SMDeliverAck:
	    return EC_OK;
	    break;
    }

    if (msgType != SMSubmit) {
	Logger::log(L_WARN, "message[%d] has wrong type[%d]",
				sequence, msgType);
	return EC_INVMSGTYPE;
    }

    MessageBody* body = message->getBody();

    pair = body->getFieldByType(ATVSPId);
    //Logger::Debug("VSPID Pair: %p", pair);

    attr = SMGAttrDict::getAttrByType(ATVSPId);
    attrName = attr->getName();

    // message must have a VSPID Attribute
    VSPId = _conf.getVSPId();
    if (pair == NULL) {
	// No VSP Id Attribute
	Logger::log(L_WARN, "message[%d] has no %s",
				sequence, attrName.c_str());

	moreMsg = attrName;
	return EC_REQMORATT; 
    } else {
	// check VSPID Attribute
	pair->getValue(strValue);
	if (strValue != VSPId) {
	    // invalid VSPID
	    Logger::log(L_WARN, "Received message from unknown VSP[%s]",
				strValue.c_str());
	    return EC_INVVSPID;
	}
    } 

    // Check source number Attribute
    pair = body->getFieldByType(ATSrcTerminalId);
    attr = SMGAttrDict::getAttrByType(ATSrcTerminalId);
    attrName = attr->getName();

    if (pair == NULL) {
	// No source number Attribute
	Logger::log(L_WARN, "message[%d] has no %s",
			sequence, attrName.c_str());

	moreMsg = attrName;
	return EC_REQMORATT; 
    } else if (pair->getValueLength() == 0) {
	Logger::log(L_WARN,
        "message[%d] from %s has zero-length %s",
                sequence, VSPId.c_str(), attrName.c_str());

            return EC_INVSRCNUM;

    } else {
	// source number must be digits
	pair->getValue(strValue);
	if (!isDigits(strValue)) {
	    // invalid Src_Terminal_Id
	    Logger::log(L_WARN,
	"message[%d] from %s has invalid %s: %s",
		sequence, VSPId.c_str(), attrName.c_str(), strValue.c_str());

	    return EC_INVSRCNUM;
	}
    }

    // Check destination number Attribute
    pair = body->getFieldByType(ATDestTerminalId);
    attr = SMGAttrDict::getAttrByType(ATDestTerminalId);
    attrName = attr->getName();

    if (pair == NULL) {
	// No destination number Attribute
	moreMsg = attrName;
	return EC_REQMORATT; 
    } else if (pair->getValueLength() == 0) {
	Logger::log(L_WARN,
        "message[%d] from %s has zero-length %s",
                sequence, VSPId.c_str(), attrName.c_str());

            return EC_INVDESNUM;

    } else {
	// destination number must be digits
	pair->getValue(strValue);
	if (!isDigits(strValue)) {
	    // invalid Dest_Terminal_Id
	    Logger::log(L_WARN,
	"message[%d] from %s has invalid %s: %s",
		sequence, VSPId.c_str(), attrName.c_str(), strValue.c_str());

	    return EC_INVDESNUM;
	}
    }

    //Logger::Debug("message passed checking");

    return EC_OK;
}


int MessageSocketSource::sendReply(MessageHeader* header, UInt errCode,
			string moreMsg) {

    UInt sequence = header->getSequence();
    UInt msgType = header->getMsgType();

    switch (msgType) {
        case SMSubmit:
            msgType = SMSubmitAck;
            break;
        default:
            msgType = SMSubmitAck;
            Logger::log(L_WARN,
            "sendReply: unknown message type [%d], reply with SMSubmitAck",
                                msgType);

            break;
    }

    int length = sizeof(UInt) + sizeof(UInt);
    MessageHeader* headerOut = new MessageHeader(msgType, sequence, length);

    if (headerOut == NULL) {
	Logger::log(L_ERR, "MessageSocketSource: no memory");
	exit(SMG_EFATAL);
    }

    MessageBody* body = new MessageBody();

    if (body == NULL) {
	Logger::log(L_ERR, "MessageSocketSource: no memory");
	exit(SMG_EFATAL);
    }

    String	attrName;
    AVType	valueType;

    // build body fileds
    // Error_Code
    SMGAttribute* attr = SMGAttrDict::getAttrByType(ATErrorCode);

    if (attr != NULL) {
	attrName = attr->getName();
	valueType = attr->getValueType();	
    } else {
	// No Error_Code configed!?
	attrName = "Error_Code";
	valueType = AVInt;
    }

    SMGAttrValuePair* pair = new SMGAttrValuePair(attrName, ATErrorCode,
                		valueType, sizeof(UInt), errCode);

    body->addField(ATErrorCode, pair);

    // Reply_Message
    String replyMsg = ErrorHandle::getMsgErrorText(errCode, moreMsg);

    attr = SMGAttrDict::getAttrByType(ATReplyMessage);
    if (attr != NULL) {
	attrName = attr->getName();
	valueType = attr->getValueType();
    } else {
	// No Reply_Message configed!?
	attrName = "Reply_Message";
	valueType = AVString;
    }

    pair = new SMGAttrValuePair(attrName, ATReplyMessage,
                valueType, replyMsg.length(), replyMsg);

    body->addField(ATReplyMessage, pair);

    Message message(headerOut, body);

    Logger::Debug("
Sending message[%u] type[%d] with Error_Code[%d] and Reply_Message[%s]",
	sequence, msgType, errCode, replyMsg.c_str());

    int rt;

    rt = sendMessage(&message);

    return rt;

}

ssize_t MessageSocketSource::readn(int fd, void *vptr, size_t n) {
    size_t	nleft;
    ssize_t 	nread;
    char*	ptr;

    ptr = (char *)vptr;
    nleft = n;

    // read n bytes
    while (nleft > 0) {
	if ((nread = read(fd, ptr, nleft)) < 0) {
	    if (errno == EINTR) {
		// interrupt signal, call read() again
		nread = 0;
	    } else {
		Logger::log(L_ERR, "readn: read error: %s",
			strerror(errno));

                return(-1);
	    }
	} else if (nread == 0) {
	    // EOF 
	    break; 
	}

	nleft -= nread;
	ptr   += nread;
    }

    return(n - nleft);        // return >= 0 
}

int MessageSocketSource::readLength(int fd, UInt* length) {
    UInt	len;
    int		n;

    if ((n = readn(fd, &len, 4)) != 4) {
	// read length error
	Logger::log(L_ERR, "readLength return: %d", n);
	return n;
    }
    
    *length = ntohl(len);

    return 4;
}

int MessageSocketSource::readPacket(int fd, int length, void *pkt) {
    int n;

    if ((n = readn(fd, pkt, length)) != length) {
	// read packet error
	Logger::log(L_ERR, "readPacket error: %s", strerror(errno));
	return n;
    }

    return length;
}

MessageHeader* MessageSocketSource::createHeader(const pOctets head) {
    UInt	msgtype, sequence;
    int		length;
    pOctets	ptr;
 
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

MessageBody* MessageSocketSource::createBody(const pOctets request,
				int length) {

    MessageFields* fields = SMGUtility::octetsToPairs(request, length);

    if (fields == NULL) {
	// unpack packet error
	Logger::log(L_ERR, "createBody error");
	return NULL;
    }

    MessageBody* body = new MessageBody(length, request, fields);

    if (body == NULL) {
	Logger::log(L_ERR, "createBody: no memory");
	exit(SMG_EFATAL);
    }

    return body;
}

int MessageSocketSource::sendMessage(Message* message) {
     // Send reply Message to client
    pOctets	ptr;
    UInt	totallength, bodylength, n;
    UInt	msgtype, sequence;
    Octet	buffer[_MaxPacketLength], packet[HEADERLEN + _MaxPacketLength];

    if (_connfd == 0) {
	//Logger::log(L_ERR, "sendMessage error: no connection");
	return SMG_ENOCONSO;
    }

    MessageHeader* header = message->getHeader();

    MessageBody* body = message->getBody();

    bodylength = 0;
    if (body != NULL) {
        MessageFields* fields = body->getAllFields();

        // create message packet body
        if ((bodylength =
	    SMGUtility::pairsToOctets(fields, buffer, _MaxPacketLength)) < 0) {
	    // create message packet body error
	    Logger::log(L_ERR, "sendMessage: create packet body error");
	    return SMG_ECOM;
        }
    }

    // create message packet header
    totallength = HEADERLEN + bodylength;
    n = htonl(totallength);

    ptr = packet;
    memcpy(ptr, &n, sizeof(UInt)); 
    ptr += sizeof(UInt);

    msgtype = htonl(header->getMsgType());
    //msgtype = htonl(msgtype);
    memcpy(ptr, &msgtype, sizeof(UInt)); 
    ptr += sizeof(UInt);

    sequence = htonl(header->getSequence());
    memcpy(ptr, &sequence, sizeof(UInt)); 
    ptr += sizeof(UInt);

    memcpy(ptr, buffer, bodylength);

    Logger::Debug("Sending message[%u], type: %d",
		header->getSequence(), header->getMsgType());

    // Lock socket
    writeLock();

    if (writen(_connfd, (void *)packet, totallength) != totallength) {
	    // write socket error
	    Logger::log(L_ERR, "write error:%s", strerror(errno));

	    // Close conneted fd
	    _connfd = 0;
	    // Unlock on error
	    writeUnlock();

	    return SMG_EWRITE;
    }

    // Unlock
    writeUnlock();

    return SMG_OK;
}

ssize_t MessageSocketSource::writen(int fd, const void *vptr, size_t n) {
    size_t	nleft;
    ssize_t	nwritten;
    const char*	ptr;

    ptr = (char*)vptr;
    nleft = n;
    while (nleft > 0) {
	if ( (nwritten = write(fd, ptr, nleft)) <= 0) {
	    if (errno == EINTR) {
		// Signal interrupt, call write() again
		Logger::log(L_DEB, "writen: meets SIGINT");
		nwritten = 0;
	    } else {
		// error
		Logger::log(L_ERR, "writen: write error: %s",
				strerror(errno));
		return -1;
	    }
	}

	nleft -= nwritten;
	ptr   += nwritten;
    }

    return n;
}

bool MessageSocketSource::isDigits(string chars) {
    int length = chars.length(); 
    for (int i = 0; i < length; i++) {
	if (isdigit(chars[i]) == 0) {
	    return false;
	}
    }

    return true;
}

bool MessageSocketSource::isActive() {
    if (_connfd == 0) {
	return false;
    }

    return true;
}

int MessageSocketSource::authClient(UInt clientIP) {
    // Authenticate the client by IP address

    if (clientIP == _conf.getClientIP()) {
    	return 0;
    }

    return -1;
}

int MessageSocketSource::readLock() {
    // Lock Message Queue

    return pthread_mutex_lock(&_rMutex);

}

int MessageSocketSource::readUnlock() {
    // Lock Message Queue

    return pthread_mutex_unlock(&_rMutex);

}

int MessageSocketSource::writeLock() {
    // Lock Message Queue

    return pthread_mutex_lock(&_wMutex);

}

int MessageSocketSource::writeUnlock() {
    // Lock Message Queue

    return pthread_mutex_unlock(&_wMutex);

}

