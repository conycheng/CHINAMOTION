/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: ServerConf.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "SMGDefs.h"
#include "Logger.h"
#include "ServerConf.h"

QueueParam	ServerConf::_queueSub = { 600, 3, 120 };
QueueParam	ServerConf::_queueDel = { 600, 3, 120 };
SourceParam	ServerConf::_source = { 5 };
CleanParam	ServerConf::_clean = { 43200, 5 };
MsgParam	ServerConf::_message = { 140 };

int ServerConf::parseConf(string confFile) {
    int rt = 0;
    const char* xmlFile = confFile.c_str();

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

        //DOM_Node aNode = doc.getFirstChild();

        try {
            parseXML(doc);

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

void ServerConf::parseXML(DOM_Node& startNode) {
    DOM_Node    child;
    string      blank;

    //Logger::Debug("Parse Server Config XML ..." + blank);

    child = startNode.getFirstChild();

    while (child != 0) {
	// Look for Start-Tag <Server>.
	if (child.getNodeType() == DOM_Node::ELEMENT_NODE) {
	    DOMString nodeName = child.getNodeName();
	    if (nodeName.equals("Server")) {
		break;
	    }
	}

	child = child.getNextSibling();
    }

    child = child.getFirstChild();

    while (child != 0) {

        DOMString  pNodeName = child.getNodeName();
	DOMString pNodeValue;

        if (pNodeName.equals("MessageQueue")) {
            // Logger::Debug("MessageQueue:" + blank);

	    DOM_NamedNodeMap attributes = child.getAttributes();
	    int attrCount = attributes.getLength();
	    for (int i = 0; i < attrCount; i++) {
		DOM_Node  attribute = attributes.item(i);
		pNodeName = attribute.getNodeName();
		if (pNodeName.equals("Id")) {
		    pNodeValue = attribute.getNodeValue();

		    if (pNodeValue.equals("submit")) {
            		// Logger::Debug("\tsubmit:" + blank);
			parseQueue(&_queueSub, child);
		    }

		    if (pNodeValue.equals("deliver")) {
            		// Logger::Debug("\tdeliver:" + blank);
			parseQueue(&_queueDel, child);
		    }
		}

	    } // for
        }
	
	if (pNodeName.equals("MessageSource")) {
            // Logger::Debug("MessageSource:" + blank);
	    parseSource(&_source, child);
	}

        if (pNodeName.equals("MessageClean")) {
            // Logger::Debug("MessageClean:" + blank);
            parseClean(&_clean, child);
        }

        if (pNodeName.equals("Message")) {
            // Logger::Debug("Message:" + blank);
            parseMessage(&_message, child);
        }

        child = child.getNextSibling();
    }

    //Logger::Debug("... Done." + blank);
}

void ServerConf::parseQueue(QueueParam* param, DOM_Node& startNode) {
    DOM_Node	child;

    child = startNode.getFirstChild();
    while (child != 0) {
	DOMString pNodeName = child.getNodeName();
	string	strValue;

	if (pNodeName.equals("TimeoutSeconds")) {
            strValue = XMLParseHelper::getTextValue(child);
            // Logger::Debug("\t\tTimeoutSeconds:" + strValue);
            const char* p = strValue.c_str();
            param->tosecs = atoi(p);

	}
	if (pNodeName.equals("RetryTimes")) {
            strValue = XMLParseHelper::getTextValue(child);
	    // Logger::Debug("\t\tRetryTimes:" + strValue);
 	    const char* p = strValue.c_str();
 	    param->retry = atoi(p);

	}

	if (pNodeName.equals("ResetSeconds")) {
            strValue = XMLParseHelper::getTextValue(child);
	    // Logger::Debug("\t\tResetSeconds:" + strValue);
 	    const char* p = strValue.c_str();
 	    param->rstsecs = atoi(p);

	}
	child = child.getNextSibling();
    }

}

void ServerConf::parseSource(SourceParam* param, DOM_Node& startNode) {
    DOM_Node	child;

    child = startNode.getFirstChild();
    while (child != 0) {
	DOMString pNodeName = child.getNodeName();
	string	strValue;

	if (pNodeName.equals("TimeoutSeconds")) {
            strValue = XMLParseHelper::getTextValue(child);
            // Logger::Debug("\t\tTimeoutSeconds:" + strValue);
            const char* p = strValue.c_str();
            param->tosecs = atoi(p);

	}

	child = child.getNextSibling();
    }

}

void ServerConf::parseClean(CleanParam* param, DOM_Node& startNode) {
    DOM_Node	child;

    child = startNode.getFirstChild();
    while (child != 0) {
	DOMString pNodeName = child.getNodeName();
	string	strValue;

	if (pNodeName.equals("Interval")) {
            strValue = XMLParseHelper::getTextValue(child);
            // Logger::Debug("\t\tInterval:" + strValue);
            const char* p = strValue.c_str();
            param->interval = atoi(p);

	}

        if (pNodeName.equals("Timeout")) {
            strValue = XMLParseHelper::getTextValue(child);
            // Logger::Debug("\t\tTimeout:" + strValue);
            const char* p = strValue.c_str();
            param->timeout = atoi(p);

        }

	child = child.getNextSibling();
    }

}

void ServerConf::parseMessage(MsgParam* param, DOM_Node& startNode) {
    DOM_Node	child;

    child = startNode.getFirstChild();
    while (child != 0) {
	DOMString pNodeName = child.getNodeName();
	string	strValue;

	if (pNodeName.equals("MaxContentLength")) {
            strValue = XMLParseHelper::getTextValue(child);
            // Logger::Debug("\t\tMaxContentLength:" + strValue);
            const char* p = strValue.c_str();
            param->maxcontlen = atoi(p);

	}

	child = child.getNextSibling();
    }

}

int ServerConf::getSourceTOSec() {
    return _source.tosecs;
}

int ServerConf::getSubmitTOSec() {

    return _queueSub.tosecs;
}

int ServerConf::getSubmitRetry() {
    return _queueSub.retry;
}

int ServerConf::getSubmitRstSec() {
    return _queueSub.rstsecs;
}

int ServerConf::getDeliverTOSec() {
    return _queueDel.tosecs;
}

int ServerConf::getDeliverRetry() {
    return _queueDel.retry;
}

int ServerConf::getDeliverRstSec() {
    return _queueDel.rstsecs;
}

int ServerConf::getCleanInterval() {
    return _clean.interval;
}

int ServerConf::getCleanTimeout() {
    return _clean.timeout;
}

int ServerConf::getMaxContentLength() {
    return _message.maxcontlen;
}
