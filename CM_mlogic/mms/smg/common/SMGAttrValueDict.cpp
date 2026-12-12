/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGAttrValueDict.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "SMGAttrValueDict.h"

bool SMGAttrValueDict::_initialized = false;

SMGAttrValueMap SMGAttrValueDict::_attrValues;

SMGAttrValueDict::SMGAttrValueDict() {

}

SMGAttrValueDict::~SMGAttrValueDict() {
    SMGAttrValueMap::iterator iter = _attrValues.begin();
    while (iter != _attrValues.end()) {
        delete iter->second;
	iter->second = NULL;
        iter++;
    }

    _attrValues.clear();
}

int SMGAttrValueDict::init(string dictFile)
{
    /*
     * Parse the XML format Value config file,
     * build the Attribute Value Dictionary.
     */
    if (!_initialized) {
        return parseDict(dictFile);
    }

    return 0;
}

int SMGAttrValueDict::parseDict(string dictFile) {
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

void SMGAttrValueDict::parseXML(DOM_Node& startNode) {
    DOM_Node    child;
    string      blank;

    //Logger::Debug("Parse Attributes Value ..." + blank);

    child = startNode.getFirstChild();

    while (child != 0) {
        // Look for Start-Tag <AttribueValue>.
        if (child.getNodeType() == DOM_Node::ELEMENT_NODE) {
            DOMString nodeName = child.getNodeName();
            if (nodeName.equals("AttributeValue")) {
                break;
            }
        }

        child = child.getNextSibling();
    }

    child = child.getFirstChild();

    while (child != 0) {

        DOMString  pNodeName = child.getNodeName();
        DOMString  pNodeValue;
        String  attrName;

        if (pNodeName.equals("Attribute")) {
            //Logger::Debug("Attribute:" + blank);
	    // get Attribute Name

            DOM_NamedNodeMap attributes = child.getAttributes();
            int attrCount = attributes.getLength();
            for (int i = 0; i < attrCount; i++) {
                DOM_Node  attribute = attributes.item(i);
                pNodeName = attribute.getNodeName();
                if (pNodeName.equals("name")) {
                    pNodeValue = attribute.getNodeValue();
                    attrName = pNodeValue.transcode();
                    //Logger::Debug("\tname:" + attrName);
                }
	    }

	    // get Attribute ValueItems
	    parseValueItem(attrName, child);

 	}

        child = child.getNextSibling();
    }

    //Logger::Debug(" ... Done." + blank);
}

void SMGAttrValueDict::parseValueItem(String attrName, DOM_Node& attrNode) {
    DOM_Node	child;
    String	blank;

    child = attrNode.getFirstChild();

    while( child != 0) {
	DOMString pNodeName = child.getNodeName();
	DOMString pNodeValue;

        if (pNodeName.equals("ValueItem")) {
            //Logger::Debug("\tValueItem:"+ blank);

    	    String	valueName;
    	    UInt	value = 0;

            DOM_NamedNodeMap attributes = child.getAttributes();
            int attrCount = attributes.getLength();
            for (int i = 0; i < attrCount; i++) {
                DOM_Node  attribute = attributes.item(i);
                pNodeName = attribute.getNodeName();
		pNodeValue = attribute.getNodeValue();
		string txt = pNodeValue.transcode();

                if (pNodeName.equals("name")) {
                    //Logger::Debug("\t\tname:" + txt);
                    valueName = txt;
                }

                if (pNodeName.equals("value")) {
                    //Logger::Debug("\t\tvalue:"+ txt);
		    if (txt.length() > 2) {
		        string base = txt.substr(0,2);
			if (base == "0x") {
			    // Hex
			    value = (UInt)strtol(txt.c_str(), NULL, 16);
			} else {
			    // Decimal
                            value = atoi(txt.c_str());
			}
		    } else {
			// Decimal
                        value = atoi(txt.c_str());
		    }
                }

            } // for

            // Put new Attribute in Dictionary
            SMGAttrValue* attrValue = 
		new SMGAttrValue(attrName, valueName, value);

            _attrValues.insert(make_pair(attrName, attrValue));

        } // ValueItem Element

	child = child.getNextSibling();
    }

}

SMGAttrValue* SMGAttrValueDict::getValueByType(String attrName,
			UInt valueInt)
{
    SMGAttrValueMap::iterator iter;
    //String lattrName;

    for (iter = _attrValues.begin(); iter != _attrValues.end(); iter++) {
	if (iter->first == attrName) {
	    if ((iter->second)->getValue() == valueInt) {
		return (iter->second);
	    }
	}
    }

    return (SMGAttrValue *)NULL; 
}

void SMGAttrValueDict::reset() {
    SMGAttrValueMap::iterator iter = _attrValues.begin();
    while (iter != _attrValues.end()) {
        delete iter->second;
	iter->second = NULL;
        iter++;
    }

    _attrValues.clear();
    _initialized = false;
}

