#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
ftp -n<<!
open 192.168.100.98
user devp devp
binary
cd /home/devp/smmid/runtime
get smmain smmain.new
exit
