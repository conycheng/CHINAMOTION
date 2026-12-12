/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: XMLParseHelper.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "XMLParseHelper.h"

bool 	XMLParseHelper::_doNamespaces          = false;
bool 	XMLParseHelper::_doSchema              = false;
bool 	XMLParseHelper::_schemaFullChecking    = false;
bool 	XMLParseHelper::_doCreate              = false;
XMLCh* 	XMLParseHelper::_encodingName          = 0;
DOMParser::ValSchemes  XMLParseHelper::_valScheme = DOMParser::Val_Auto;


XMLParseHelper::XMLParseHelper() {

}

XMLParseHelper::~XMLParseHelper() {

}

int XMLParseHelper::initXmlParser(DOMParser** parser,
		DOMTreeErrorReporter** errReporter) {

    // Initialize the XML4C2 system
    try
    {
        XMLPlatformUtils::Initialize();
    }

    catch(const XMLException& toCatch)
    {
        cerr << "Error during Xerces-c Initialization.\n"
             << "  Exception message:"
             << DOMString(toCatch.getMessage()) << endl;
        return 1;
    }

    //
    //  Create our parser, then attach an error handler to the parser.
    //  The parser will call back to methods of the ErrorHandler if it
    //  discovers errors during the course of parsing the XML document.
    //
    *parser = new DOMParser;
    if (*parser == NULL) {
	cerr << "initXmlParser: no memory" << endl;
 	exit(3);
    }
    (*parser)->setValidationScheme(_valScheme);
    (*parser)->setDoNamespaces(_doNamespaces);
    (*parser)->setDoSchema(_doSchema);
    (*parser)->setValidationSchemaFullChecking(_schemaFullChecking);

    *errReporter = new DOMTreeErrorReporter();
    if (*errReporter == NULL) {
	cerr << "initXmlParser: no memory" << endl;
	exit(3);
    }

    (*parser)->setErrorHandler(*errReporter);
    (*parser)->setCreateEntityReferenceNodes(_doCreate);
    (*parser)->setToCreateXMLDeclTypeNode(true);

    return 0;
}

int XMLParseHelper::termXmlParser(DOMParser** parser,
                DOMTreeErrorReporter** errReporter) {

    //
    //  Clean up the error handler. The parser does not adopt handlers
    //  since they could be many objects or one object installed for multiple
    //  handlers.
    //
    delete *errReporter;
    *errReporter = 0;

    //
    //  Delete the parser itself.  Must be done prior to calling Terminate, below.
    //
    delete *parser;
    *parser = 0;

    // And call the termination method
    XMLPlatformUtils::Terminate();

    return 0;
}



ostream& operator << (ostream& target, const DOMString& s) {
    char *p = s.transcode();
    target << p;
    delete [] p;
    return target;
}


string XMLParseHelper::getTextValue(DOM_Node& aNode) {
    DOM_Node 	child;
    string	textValue;

    child = aNode.getFirstChild();

    textValue = child.getNodeValue().transcode();

    return textValue;
}

