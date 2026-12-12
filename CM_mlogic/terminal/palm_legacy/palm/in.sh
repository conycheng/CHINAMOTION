#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.

gcc -g -fPIC -o insurance.o -c insurance.c
gcc -g -shared -o libGetSbInfo.so insurance.o
