/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageBody.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "MessageBody.h"
#include "Logger.h"

MessageBody::MessageBody() {
    _bodyString = NULL;
    _length = 0;
    _bodyFields = (MessageFields *)NULL;

}

MessageBody::MessageBody(int length, pOctets bodyString,
			MessageFields* fields) {
    _length = length;
    _bodyString = new Octet[length];
    memcpy(_bodyString, bodyString, length);
    _bodyFields = fields;
}

MessageBody::~MessageBody() {
    //Logger::Debug("MessageBody Deconstructor");
    if (_bodyString != NULL) {
    	//Logger::Debug("release bodyString: %p", _bodyString);
    	delete [] _bodyString;
	_bodyString = NULL;
    }
    if (_bodyFields != (MessageFields *)NULL) {
	// delete Attribute/Value pairs first
	MessageFields::iterator iter = _bodyFields->begin();
	while (iter != _bodyFields->end()) {
    	    //Logger::Debug("release field: %p", iter->second);
	    delete iter->second;
	    iter->second = 0;
	    iter++;
	}
	_bodyFields->clear();
    	//Logger::Debug("release bodyFields: %p", _bodyFields);
    	delete _bodyFields;
	_bodyFields = NULL;
    }
}

MessageBody::MessageBody(const MessageBody& bodyItem) {

    _bodyString = bodyItem._bodyString;
    _length = bodyItem._length;
    _bodyFields = new MessageFields;
    *_bodyFields = *(bodyItem._bodyFields);
}

int MessageBody::getBodyString(pOctets bodyString) {
    memcpy(bodyString, _bodyString, _length);
    return _length;
}

int MessageBody::getLength() {
    return _length;
}

void MessageBody::setBodyString(pOctets bodyString, int bodyLength) {

    _length = bodyLength;

    if (_length == 0) {
	_bodyString = new Octet[bodyLength];
    } else if (_length < bodyLength) {
	delete [] _bodyString;
	_bodyString = new Octet[bodyLength];
    }

    memcpy(_bodyString, bodyString, bodyLength);
}

void MessageBody::setBodyFields(MessageFields* fields) {
    if (_bodyFields != (MessageFields *)NULL) {
	delete _bodyFields;
    }
    _bodyFields = fields;
}

SMGAttrValuePair* MessageBody::getFieldByType(Octet attrType) {
    if (_bodyFields == (MessageFields *)NULL) {
	/* No fields currently */
	return (SMGAttrValuePair *)NULL;
    }

    //MessageFields::iterator iter;
    if ((*_bodyFields).find(attrType) != (*_bodyFields).end()) {
	//Logger::Debug("getFiledByType: pair: %p", (*_bodyFields)[attrType]);

	return ((*_bodyFields)[attrType]);
    }
    
    return (SMGAttrValuePair *)NULL;
}

int MessageBody::addField(Octet attrType, SMGAttrValuePair* field) {

    if (_bodyFields == (MessageFields *)NULL) {
        /* No fields currently */
	_bodyFields = new MessageFields;
	(*_bodyFields).insert(make_pair(attrType, field));

	return 0;
    }

    // Check if there is already one
    if ((*_bodyFields).find(attrType) != (*_bodyFields).end()) {
        return SMG_EEXIST;
    }

    (*_bodyFields).insert(make_pair(attrType, field));

    return 0;
}

int MessageBody::removeFieldByType(Octet attrType) {

    if (_bodyFields == (MessageFields *)NULL) {
        /* No fields currently */
 	return -2;
    }

    /*
     * Check if there is one
     */
    if ((*_bodyFields).find(attrType) == (*_bodyFields).end()) {
        return -3;
    }

    delete (*_bodyFields)[attrType]; 
    (*_bodyFields)[attrType] = 0;

    (*_bodyFields).erase(attrType);

    return 0;
}

MessageFields* MessageBody::getAllFields() {

    return _bodyFields;

}
