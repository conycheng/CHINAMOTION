/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageBody.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEBODY_H
#define MESSAGEBODY_H

#include <map>
#include "SMGAttrValuePair.h"
#include "MessageDefs.h"

/* Message Attribute Fields */
typedef std::map<Octet, SMGAttrValuePair*> MessageFields;

class MessageBody {
public:
    /**
     * Constructors
     */
    MessageBody();

    MessageBody(int length, pOctets bodyString, MessageFields* fields);

    /**
     * Deconstructor
     */
    ~MessageBody();

    /**
     * Copy constructor
     */
    MessageBody(const MessageBody& bodyItem);
 
    /** 
     * Get Message Body string, return Body length
     */
    int getBodyString(pOctets bodyString);

    /**
     * Get Body Length
     */
    int getLength();

    /**
     * Set Body string
     */
    void setBodyString(pOctets bodyString, int bodyLength);

    /**
     * Set Body Fields
     */
    void setBodyFields(MessageFields* fields);

    /**
     * Get Some field
     */
    SMGAttrValuePair* getFieldByType(Octet attrType);

    /**
     * Add some field
     */
    int addField(Octet attrType, SMGAttrValuePair* field);

    /**
     * Remove some field from Body fields
     */
    int removeFieldByType(Octet attrType);

    /**
     * Get All Fields
     */
    MessageFields* getAllFields();

private:
    pOctets		_bodyString;
    int			_length;
    MessageFields*	_bodyFields;

};

#endif
