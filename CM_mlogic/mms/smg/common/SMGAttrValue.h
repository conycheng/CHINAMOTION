/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGAttrValue.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGATTRVALUE_H
#define SMGATTRVALUE_H

#include <string.h>
#include "SMGDefs.h"

class SMGAttrValue
{
public:
    /*
     * Constructors
     */
    SMGAttrValue();

    SMGAttrValue(String attrName, String valueName,
		 UInt value);
    
    /*
     * Deconstructor
     */
    ~SMGAttrValue();

    /*
     * Get Value Name
     */
    String getValueName();

    /*
     * Get Value 
     */
    UInt 	getValue();

private:
    String 	_attrName;
    String 	_valueName;
    UInt 	_value;
};

#endif
