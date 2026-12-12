/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGRouteManager.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "SMGRouteManager.h"
#include "Logger.h"

SMGRouteManager::SMGRouteManager() {

}

SMGRouteManager::~SMGRouteManager() {

    _routeSetTable.clear();

}

int SMGRouteManager::buildRouteSetTable(string file) {
    // Parse XML config file to build a route set map.
    // Eache pair is composed by a route set string id
    // and a route item vector.

    int rt = 0;
    const char* xmlFile = file.c_str();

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
            cerr << "An error occurred during creation of output transcoder.  Msg is:"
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

void SMGRouteManager::parseXML(DOM_Node& startNode) {
    DOM_Node    child;
    string	blank;

    //Logger::Debug("Parsing RouteSet XML ..." + blank);

    child = startNode.getFirstChild();

    while (child != 0) {
        // Look for Start-Tag <RouteSets>.
        if (child.getNodeType() == DOM_Node::ELEMENT_NODE) {
            DOMString nodeName = child.getNodeName();
            if (nodeName.equals("RouteSets")) {
                break;
            }
        }

        child = child.getNextSibling();
    }

    child = child.getFirstChild();

    while (child != 0) {

        DOMString  pNodeName = child.getNodeName();
        DOMString  pNodeValue;
	string setId;

        if (pNodeName.equals("Update")) {
            //Logger::Debug("Update: " + XMLParseHelper::getTextValue(child));
        }

        if (pNodeName.equals("Set")) {
            //Logger::Debug("Set:" + blank);

            // get RouteSet Id
            DOM_NamedNodeMap attributes = child.getAttributes();
            int attrCount = attributes.getLength();
            for (int i = 0; i < attrCount; i++) {
                DOM_Node  attribute = attributes.item(i);
                pNodeName = attribute.getNodeName();
                if (pNodeName.equals("Id")) {
                    pNodeValue = attribute.getNodeValue();
                    const char* p = pNodeValue.transcode();
                    setId = p;
                    //Logger::Debug("\tID:" + setId);
		    break;
                }
            } // for

	    parseRouteSet(setId, child); 

        } // Set Element

        child = child.getNextSibling();
    }

    //Logger::Debug(" .... Done." + blank);
}

void SMGRouteManager::parseRouteSet(string setId, DOM_Node& setNode) {
    DOM_Node		child, child1;
    SMGRouteVector	routes;
    string		blank;

    child = setNode.getFirstChild();

    while (child != 0) {

        SMGRoute route;
        DOMString pNodeName = child.getNodeName();
        DOMString pNodeValue;
        int routeId = -1;


        if (pNodeName.equals("Route")) {
            //Logger::Debug("\t\tRoute:" + blank);

            SMGPrefixVector prefixs;
	    SMGStringVector services;
	    SMGStringVector sourceNos;
	    string feeType, prefix, service, sourceNo;
            int queue = 0;

            // get Route
            DOM_NamedNodeMap attributes = child.getAttributes();
            int attrCount = attributes.getLength();
            for (int i = 0; i < attrCount; i++) {
                DOM_Node  attribute = attributes.item(i);
                pNodeName = attribute.getNodeName();
                if (pNodeName.equals("Id")) {
                    pNodeValue = attribute.getNodeValue();
                    const char* p = pNodeValue.transcode();
		    string routeString = p;
                    //Logger::Debug("\t\tId:" + routeString);
		    routeId = atoi(p);
	    	    route.setId(routeId);
                }

                if (pNodeName.equals("FeeType")) {
                    pNodeValue = attribute.getNodeValue();
                    const char* p = pNodeValue.transcode();
                    feeType = p;
                    //Logger::Debug("\t\tFeeType:" + feeType);
                    route.setFeeType(feeType);
                }

                if (pNodeName.equals("Service")) {
                    pNodeValue = attribute.getNodeValue();
                    const char* p = pNodeValue.transcode();
                    service = p;
                    //Logger::Debug("\t\tService:" + service);
		    if (service.length() > 0) {
		        stringToToken(services, service);
		    }
                    route.setServices(services);
                }

                if (pNodeName.equals("Prefix")) {
                    pNodeValue = attribute.getNodeValue();
                    const char* p = pNodeValue.transcode();
                    prefix = p;
                    //`Logger::Debug("\t\tPrefix:" + prefix);
		    if (prefix.length() > 0) {
		        stringToToken(prefixs, prefix);
		    } else {
			//Logger::log(L_WARN, "Blank Prefix???");
			continue;
		    }
                    route.setPrefixs(prefixs);
                }

                if (pNodeName.equals("SourceNo")) {
                    pNodeValue = attribute.getNodeValue();
                    const char* p = pNodeValue.transcode();
                    sourceNo = p;
                    //Logger::Debug("\t\tSourceNo:" + sourceNo);
		    if (sourceNo.length() > 0) {
		        stringToToken(sourceNos, sourceNo);
		    } else {
			//Logger::log(L_WARN, "Blank SourceNo???");
			continue;
		    }
                    route.setSourceNos(sourceNos);
                }

            } // for

	    // get Queue id
            child1 = child.getFirstChild();
            while( child1 != 0) {
                pNodeName = child1.getNodeName();

                if (pNodeName.equals("Queue")) {
		    string queueString = XMLParseHelper::getTextValue(child1);
                    //Logger::Debug("\t\tQueue:" + queueString);
		    const char* p = queueString.c_str();
		    queue = atoi(p);
                    route.setQueue(queue);
		    break;
                }

                child1 = child1.getNextSibling();
            }

	    if (routeId == -1) {
	        cerr << "Error: parseRouteset: no route Id" << endl;
	    } else if (queue == 0) {
	        cerr << "parseRouteset: no Queue" << endl;
	    } else {
                routes.push_back(route);
	    }

        } // Route Element

        child = child.getNextSibling();
    }

    _routeSetTable.insert(make_pair(setId, routes));

}

void SMGRouteManager::stringToToken(SMGStringVector& strVector, string tokens) {
    const char* str;
    int 	i, length;
    string	token;

    str = tokens.c_str();
    if (strchr(str, ',') == NULL) {
	strVector.push_back(tokens);
	//Logger::Debug("Token:" + tokens);
	return;
    }

    i = 0;
    length = (int)tokens.length();
    //Logger::Debug("length:%d, String:[%s]", length, str);
    while (i <= length) {
	if (str[i] == '\n' || str[i] == ' ' || str[i] == '\t') {
	    // Skip '\n', '\t' and WhiteSpace characters
	    i++;
	    //Logger::Debug("Skip...continue");
	    continue;
	} else if (str[i] != ',' && str[i] != '\0') {
	    if (i == length) {
		// Sometimes the last terminate char is not null in string.
		//Logger::Debug("WARNING: Not NULL End!");
		strVector.push_back(token);
	        //Logger::Debug("Token:" + token);
		break;
	    }

	    token += str[i];
	} else {
	    strVector.push_back(token);
	    //Logger::Debug("Token:" + token);
	    token = "";
	}
	
	i++;

    }
}

SMGRouteVector* SMGRouteManager::getRouteSet(string setId) {
    SMGRouteVector set;

    if (_routeSetTable.find(setId) != _routeSetTable.end()) {
	return &_routeSetTable[setId];
    }

    return NULL;
}

SMGRoute* SMGRouteManager::getRoute(string setId, String service,
		String prefix, String feeType, String sourceNo) {

    if (_routeSetTable.find(setId) != _routeSetTable.end()) {
    	SMGRouteVector& set =  _routeSetTable[setId];

	SMGRouteVector::iterator iter = set.begin();
	for ( ; iter != set.end(); iter++) {
	    if ((*iter).isMatch(service, prefix, feeType, sourceNo)) {
		return &(*iter);
	    }
 	}	
    }

    return NULL;
}

SMGRoute* SMGRouteManager::getNextRoute(string setId, String service,
		String prefix, String feeType, String sourceNo, int curRouteId) {

    if (_routeSetTable.find(setId) != _routeSetTable.end()) {
        SMGRouteVector& set =  _routeSetTable[setId];

        SMGRouteVector::iterator iter = set.begin();
        for ( ; iter != set.end(); iter++) {
	    // Logger::Debug("Route Item: %d", (*iter).getId());

            if ((*iter).isMatch(service, prefix, feeType, sourceNo)) {
	        // Logger::Debug("Route Item Matched");
		if ((*iter).getId() > curRouteId) {
		    /* Get the Next */
                    return &(*iter);
		}
            }
        }
    }

    return NULL;

}
