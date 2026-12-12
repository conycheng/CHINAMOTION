/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
//#include "../vslink/tinyxml/tinyxml.h"
#include "TinyXML/tinyxml.h"
#include "TinyXML/tinystr.h"
#include <string>

bool loadUsers(string& userlist);
bool add(string name,string passwd);
bool upd(string name,string passwd);
bool del(string name);
bool getfiles(string dirname,string &fList);
