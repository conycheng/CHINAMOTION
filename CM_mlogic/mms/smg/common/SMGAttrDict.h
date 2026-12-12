/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGAttrDict.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGATTRDICT_H
#define SMGATTRDICT_H

#include <map>
#include "SMGDefs.h"
#include "SMGAttribute.h"
#include "XMLParseHelper.h"

/* Attribute Dictionary */
typedef std::map<Octet, SMGAttribute*> SMGAttrMap;

class SMGAttrDict
{
public:
    /*
     * Constructor
     */
    SMGAttrDict();

    /*
     * Deconstructor
     */
    ~SMGAttrDict();


    /*
     * Initialize Attribute Dictionary
     */
    static int init(string dictFile);

    /*
     * Get Attribute Item By Name
     */
    static SMGAttribute* getAttrByName(String name);

    /*
     * Get Attribute Item by Type
     */
    static SMGAttribute* getAttrByType(Octet type);

    /*
     * Reset the Dictionary
     */
    static void reset();

private:
    static bool		_initialized;
    static SMGAttrMap	_attributes;

    /**
     * Parse Attribute XML Config file to generate
     * Attributes Dictionary
     */
    static int parseDict(string dictFile);

    static void parseXML(DOM_Node& startNode);

    /**
     * Get Attribute Value Type by string
     */
    static AVType getValueType(string desc);

};


#endif
