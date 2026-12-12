/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGAttrDict.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <fstream>
#include "SMGAttrDict.h"
#include "Logger.h"

bool SMGAttrDict::_initialized = false;

SMGAttrMap SMGAttrDict::_attributes;

SMGAttrDict::SMGAttrDict() {

}

SMGAttrDict::~SMGAttrDict() {
    SMGAttrMap::iterator iter = _attributes.begin();
    while (iter != _attributes.end()) {
	delete iter->second;
	iter->second = NULL;
	iter++;
    }
    _attributes.clear();
}

int SMGAttrDict::init(string dictFile) {
    // Parse XML format Attributes config file,
    // build Attribute dictionary.

    if (!_initialized) {
    // XML Parser and build Attributes map
        return parseDict(dictFile);
    }

    return 0;
}

int SMGAttrDict::parseDict(string dictFile) {
    // Parse XML file to generate configuration
    int rt = 0;
    const char* xmlFile = dictFile.c_str();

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

void SMGAttrDict::parseXML(DOM_Node& startNode) {
    DOM_Node    child, child1;
    string      blank;

    //Logger::Debug("Parse Attributes ..." + blank);

    child = startNode.getFirstChild();

    while (child != 0) {
        // Look for Start-Tag <Attributes>.
        if (child.getNodeType() == DOM_Node::ELEMENT_NODE) {
            DOMString nodeName = child.getNodeName();
            if (nodeName.equals("Attributes")) {
                break;
            }
        }

        child = child.getNextSibling();
    }

    child = child.getFirstChild();

    while (child != 0) {

        DOMString  pNodeName = child.getNodeName();
        DOMString  pNodeValue;
	Octet	attrType;
	String	attrName;
	AVType	valueType = AVDefault;

        if (pNodeName.equals("Attribute")) {
            //Logger::Debug("Attribute:" + blank);
            child1 = child.getFirstChild();
            while( child1 != 0) {
                pNodeName = child1.getNodeName();

                if (pNodeName.equals("Name")) {
                    //Logger::Debug("\tSource:"+
                    //    XMLParseHelper::getTextValue(child1));
                    attrName = XMLParseHelper::getTextValue(child1);
                }

                if (pNodeName.equals("Type")) {
                    //Logger::Debug("\tType:" +
                    //    XMLParseHelper::getTextValue(child1));
                    string typeString = XMLParseHelper::getTextValue(child1);
		    int i = atoi(typeString.c_str());
		    if ( i > 0xff ) {
			//Logger::log(L_WARN,
			//	"Attribute [%s] type (%d) > 255, Discard",
			//	attrName.c_str(), i);
			break;
		    }
		    attrType = i & 0xFF;
                }

                if (pNodeName.equals("ValueType")) {
                    //Logger::Debug("\tValueType:"+
                    //    XMLParseHelper::getTextValue(child1));
                    valueType =
			getValueType(XMLParseHelper::getTextValue(child1));
                }

                child1 = child1.getNextSibling();

            } // Attribute Element

	    // Put new Attribute in Dictionary
	    SMGAttribute* attr =
		new SMGAttribute(attrName, attrType, valueType); 

	    _attributes.insert(make_pair(attrType, attr));

        }

        child = child.getNextSibling();
    }

    //Logger::Debug("... Done." + blank);
}

AVType SMGAttrDict::getValueType(string desc) {

    if (desc == "Integer") {
	return AVInt;
    }

    if (desc == "String") {
	return AVString;
    }

    if (desc == "Octet") {
	return AVOctet;
    }

    if (desc == "Octets") {
	return AVOctets;
    }
}

SMGAttribute* SMGAttrDict::getAttrByName(String name) {
    //std::map<Octet, SMGAttribute>::iterator iter;
    SMGAttrMap::iterator iter;
    //String attrName;

    for (iter = _attributes.begin(); iter != _attributes.end(); iter++) {
        if ((iter->second)->getName() == name) {
            return(iter->second);
	}
    }

    return (SMGAttribute *)NULL;
}

SMGAttribute* SMGAttrDict::getAttrByType(Octet type) {
    if (_attributes.find(type) != _attributes.end()) {
        return(_attributes[type]);
    }

    return (SMGAttribute *)NULL;
}

void SMGAttrDict::reset() {
    SMGAttrMap::iterator iter = _attributes.begin();
    while (iter != _attributes.end()) {
        delete iter->second;
	iter->second = NULL;
        iter++;
    }

    _attributes.clear();
    _initialized = false;

}
