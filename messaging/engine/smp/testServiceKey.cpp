/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "../include/inc.h"
#include "../include/base.h"

ServiceKey CreateKey(){
     ServiceKey key;
     key.command[0] = 'X';
     key.seperate = '|';
     key.paramcounts = 1;
    
     return key;
    
}

void main(){
   ServiceKey key;
   key = CreateKey();
   cout << key.command <<" " << key.seperate << " " << key.paramcounts << endl;
   return 0;
}
