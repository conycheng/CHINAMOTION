/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <cstdio>
#include <map>
#include <string>

typedef map<int, string> INT2STRING;

void main(){
   INT2STRING::iterator pi;
   INT2STRING m;
   m.insert(make_pair(0,"a"));
   cout << m.size() << endl;
   m.insert(make_pair(1,"b"));
   cout << m.size() << endl;
}
