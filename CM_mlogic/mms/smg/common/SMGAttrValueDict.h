/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGAttrValueDict.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGATTRVALUEDICT_H
#define SMGATTRVALUEDICT_H

#include <multimap.h>
#include "SMGDefs.h"
#include "SMGAttrValue.h"
#include "Logger.h"
#include "XMLParseHelper.h"

/* Attribute Value Dictionary Map */
typedef std::multimap<String, SMGAttrValue*> SMGAttrValueMap;

class SMGAttrValueDict
{
public:
    /*
     * Constructor
     */
    SMGAttrValueDict();

    /*
     * Deconstructor
     */
    ~SMGAttrValueDict();


    /*
     * Initialize Attribute Dictionary
     */
    static int init(string dictFile);

    /*
     * Get Value Item By Attribue Name and Value Name
     */
    //static SMGAttrValue* getValueByName(String attrName,
    //			String valueName);

    /*
     * Get Value Item by Attribute Name and Value Type
     */
    static SMGAttrValue* getValueByType(String attrName,
			UInt valueInt);

    /*
     * Reset the Dictionary
     */
    static void reset();

private:
    static bool			_initialized;
    static SMGAttrValueMap	_attrValues;

    /**
     * Parse Attribute Value Config XML file
     * to generate Attribute-Value Dictionary
     */
    static int parseDict(string dictFile);

    static void parseXML(DOM_Node& startNode);

    static void parseValueItem(String attrName, DOM_Node& attrNode);

};


#endif
