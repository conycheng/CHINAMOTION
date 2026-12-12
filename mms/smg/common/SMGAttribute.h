/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGAttribute.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGATTRIBUTE_H
#define SMGATTRIBUTE_H

#include "SMGDefs.h"

class SMGAttribute
{
public:
    /*
     * Constructor
     */
    SMGAttribute();

    /*
     * Constructor
     * param	name	Attribute Name
     * param	type	Attribute Type
     * param	valueType	Attribute Value Type
     */
    SMGAttribute(String name, Octet type,
		 AVType valueType);

    /*
     * Deconstructor
     */
    ~SMGAttribute();

    /*
     * Check equality by Attribute Name
     * param name	Name string
     *
     * return	True if this Name equals name,
     *		False if this Name not equals name.
     */
    bool equals(String name);

    /*
     * Check equality by Attribute Type
     */ 
    bool equals(Octet type);

    /*
     * get Attribute Name
     */
    String getName();
 
    /*
     * get Attribute Type
     */
    Octet getType();

    /*
     * get Attribute Value Type
     */
    AVType getValueType();
    

private:
    String		_name;
    Octet		_type;
    AVType		_valueType;

};

#endif
