/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MonitorConf.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "MonitorConf.h"

// define static variables
//////////////////////////////////////////

string MonitorConf::_VSPId;
string MonitorConf::_serviceNo;

MessageSourceConf MonitorConf::_downLinkConf;
MessageSourceConf MonitorConf::_upLinkConf;

SMGRouteConf MonitorConf::_routeConf;
bool MonitorConf::_filter = false;
int  MonitorConf::_flow = 0;

int MonitorConf::parseConf(string confFile) {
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

void MonitorConf::parseXML(DOM_Node& startNode) {

    DOM_Node    child, child1;
    string      blank;

    //Logger::Debug("Parse Monitor Config XML ..." + blank);

    child = startNode.getFirstChild();

    while (child != 0) {
        // Look for Start-Tag <Monitor>.
        if (child.getNodeType() == DOM_Node::ELEMENT_NODE) {
            DOMString nodeName = child.getNodeName();
            if (nodeName.equals("Monitor")) {
                break;
            }
        }

        child = child.getNextSibling();
    }

    child = child.getFirstChild();

    while (child != 0) {

        DOMString  pNodeName = child.getNodeName();

        if (pNodeName.equals("Update")) {
            //Logger::Debug("Update: " + XMLParseHelper::getTextValue(child));
        }

        if (pNodeName.equals("VSP_ID")) {
            //Logger::Debug("VSP_ID: " + XMLParseHelper::getTextValue(child));
            _VSPId = XMLParseHelper::getTextValue(child);
        }

        if (pNodeName.equals("ServiceNo")) {
            //Logger::Debug("ServiceNo: " + XMLParseHelper::getTextValue(child));
            _serviceNo = XMLParseHelper::getTextValue(child);
        }

        if (pNodeName.equals("Filter")) {
            //Logger::Debug("Filter: " + XMLParseHelper::getTextValue(child));
            _filter = false;
            if (XMLParseHelper::getTextValue(child) == "Yes") {
                _filter = true;
            }

        }

        if (pNodeName.equals("Flow")) {
            //Logger::Debug("Flow: " + XMLParseHelper::getTextValue(child));

            const char *p = XMLParseHelper::getTextValue(child).c_str();
            _flow = atoi(p);
        }

        if (pNodeName.equals("MessageSource")) {
            //Logger::Debug("MessageSource:" + blank);
            child1 = child.getFirstChild();
            while( child1 != 0) {
                pNodeName = child1.getNodeName();

                if (pNodeName.equals("DownLink")) {
                    //Logger::Debug("\tDownLink:" +
                    //  XMLParseHelper::getTextValue(child1));
                    _downLinkConf.setConfig(XMLParseHelper::getTextValue(child1));
                }

                if (pNodeName.equals("UpLink")) {
                    //Logger::Debug("\tUpLink:" +
                    //  XMLParseHelper::getTextValue(child1));
                    _upLinkConf.setConfig(XMLParseHelper::getTextValue(child1));
                }

                if (pNodeName.equals("Type")) {
                    //Logger::Debug("\tType:" +
                    //          XMLParseHelper::getTextValue(child1));
                    _downLinkConf.setType(XMLParseHelper::getTextValue(child1));
                    _upLinkConf.setType(XMLParseHelper::getTextValue(child1));
                }

                child1 = child1.getNextSibling();
            }

        }

        if (pNodeName.equals("RouteSet")) {
            //Logger::Debug("RouteSet:" + blank);
            child1 = child.getFirstChild();
            while( child1 != 0) {
                pNodeName = child1.getNodeName();

                if (pNodeName.equals("Source")) {
                    //Logger::Debug("\tSource:"+
                    //  XMLParseHelper::getTextValue(child1));
                    _routeConf.setSource(XMLParseHelper::getTextValue(child1));
                }
                if (pNodeName.equals("Id")) {
                    //Logger::Debug("\tId:" +
                    //  XMLParseHelper::getTextValue(child1));
                    _routeConf.setRouteSetId(XMLParseHelper::getTextValue(child1));
                }
                child1 = child1.getNextSibling();
            }
        }

        child = child.getNextSibling();
    }

    //Logger::Debug("... Done." + blank);

}

string MonitorConf::getVSPId() {
    return _VSPId;
}

string MonitorConf::getServiceNo() {
    return _serviceNo;
}

string MonitorConf::getUpLinkConf() {
    return _upLinkConf.getConfig();
}

string MonitorConf::getDownLinkConf() {
    return _downLinkConf.getConfig();

}


int MonitorConf::getMessageSourceType() {
    return(_downLinkConf.getType());
}

  
string MonitorConf::getRouteSetId() {
    return _routeConf.getRouteSetId();
}

string MonitorConf::getRouteSetSource() {
    return _routeConf.getSource();
}

bool MonitorConf::getFilter() {
    return _filter;
}

int MonitorConf::getFlow() {
    return _flow;
}
