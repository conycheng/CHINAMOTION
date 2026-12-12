/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
LIB_DIR=${SMEROOT}/lib

CXX = g++
#CXXFLAGS = -ggdb -DDEBUG -DENLOG -Wall -Wno-sign-compare -O
CXXFLAGS = -DDEBUG -DENLOG -Wall -Wno-sign-compare -O

#=========== SUN PLATFORM============
#ifeq (${PLATFORM}, SOLARIS)
#	ORA_INCLUDES=-I/export/home/oracle/rdbms/demo -I/export/home/oracle/rdbms/public -I/export/home/oracle/plsql/public -I/export/home/oracle/network/public
#	ORA_LIBS=-L/export/home/oracle/lib/  -lclntsh  -lpthread -ldl -lm
#	XML_LIBS=-L/export/home/devp/smmid/xmlparser/lib/ -lxerces-c1_6_0
#	DLL_LIBS=-ldl -lsocket -lnsl
#endif

#=========== LINUX PLATFORM============
#ifeq (${PLATFORM}, LINUX)
	ORA_INCLUDES=-I/home/oracle/rdbms/demo -I/home/oracle/rdbms/public -I/home/oracle/plsql/public -I/home/oracle/network/public
	ORA_LIBS=-L/home/oracle/lib/  -lclntsh  -lpthread -ldl -lm
	XML_LIBS=-L/home/devp/smmid/xmlparser/lib/ -lxerces-c1_6_0
	DLL_LIBS=-ldl
#endif
