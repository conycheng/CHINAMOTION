/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageProduct.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

/*
 * Message is converted to MessageProducts at the end, and
 * write into database by MessageDeliver.
 */

#ifndef MESSAGEPRODUCT_H
#define MESSAGEPRODUCT_H

#include "SMGDefs.h"

class MessageProduct {
public:
    /*
     * Constructor
     */
    MessageProduct();

    /*
     * Deconstructor
     */
    ~MessageProduct();

    /*
     * Set/Get Sequence
     */
    void setSequence(UInt sequence);

    UInt getSequence();

    /*
     * Set/Get GW Sequence
     */
    void setGWSequence(UInt gwSequence);

    UInt getGWSequence();

    /*
     * Set/Get Block No when necessary
     */
    void setBlockNo(int blockNo);

    int getBlockNo();

    /*
     * Set/Get Queue 
     */
    void setQueue(int queue);

    int getQueue();

    /*
     * Set/Get Route Id
     */
    void setRouteId(int id);

    int getRouteId(int id);

    /*
     * Set/Get Message Type
     */
    void setMessageType(UInt msgType);

    UInt getMessageType();

    /*
     * Set/Get VSP Sequence
     */
    void setVSPSequence(UInt sequence);

    UInt getVSPSequence();

    /*
     * Set/Get VSP ID
     */
    void setVSPId(String vspid);

    String getVSPId();

    /*
     * Set/Get Source No
     */
    void setSourceNo(String sourceNo);

    String getSourceNo();

    /*
     * Set/Get Destination No
     */
    void setDestNo(String destNo);

    String getDestNo();

    /*
     * Set/Get register Delivery flag
     */
    void setRegDelivery(Octet regDelivery);
    
    Octet getRegDelivery();

    /*
     * Set Content octets and length
     */
    int setContent(pOctets content, UShort length);

    /*
     * Get Content Length
     */
    UShort getContentLength();

    /*
     * Get Content octets
     */
    pOctets getContent();
    
private:
    UInt		_sequence;
    UInt		_gwSequence;
    int			_blockNo;
    int			_queue;
    int			_routeId;
    UInt		_msgType;
    UInt		_VSPSequence;
    String		_VSPId;
    String		_sourceNo;
    String		_destNo;
    Octet		_regDelivery;
    pOctets		_content;
    UShort		_contentLength;
    
};

#endif
