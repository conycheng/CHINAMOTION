/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: XMLParseHelper.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */


#ifndef XMLPARSEHELPER_H
#define XMLPARSEHELPER_H

#include <xercesc/util/PlatformUtils.hpp>
#include <xercesc/util/TranscodingException.hpp>
#include <xercesc/dom/DOM_DOMException.hpp>
#include <xercesc/parsers/DOMParser.hpp>
#include <xercesc/dom/DOM.hpp>
#include <string>
#include "DOMTreeErrorReporter.h"

class XMLParseHelper {
public:
    /**
     * Constructor and Deconstructor
     */
    XMLParseHelper();

    ~XMLParseHelper();

    /**
     * Xerces-C Platform Initialization,
     * and build XML parser
     */
    static int initXmlParser(DOMParser** parser,
                DOMTreeErrorReporter** errReporter);

    /**
     * clear XML parser,
     * and terminate Xerces-C Platform
     */
    static int termXmlParser(DOMParser** parser,
                DOMTreeErrorReporter** errReporter);

    /**
     * Get the child node text value of Element type like:
     * <Attribute>Text Value</Attribute>
     *
     */
    static string getTextValue(DOM_Node& aNode);

    /**
     * Parse Monitor Config file
     */
    //static int XMLParseMonConf(MonitorConf& monConf, string confFile);

    friend ostream& operator<< (ostream& target, const DOMString& s);

    /**
     * For testing ...
     */
    //static void test(DOM_Node& startNode);

private:
    static bool				_doNamespaces;
    static bool				_doSchema;
    static bool				_schemaFullChecking;
    static bool				_doCreate;
    static XMLCh*			_encodingName;
    static DOMParser::ValSchemes	_valScheme;

};

#endif
