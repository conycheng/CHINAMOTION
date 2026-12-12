/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _XMLPARSER_H
#define _XMLPARSER_H

CService* LoadService(CServiceManager* pSvcManager,String xmlFile);
/* {
    return psvc;
    return 0;
}
*/
Bool UnloadService(CServiceManager* pSvcManager,String xmlFile);

#endif

