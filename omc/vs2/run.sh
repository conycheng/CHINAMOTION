# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
killall -9 task_timer 
killall -9 smlink
nohup smlink 1>/dev/null 2>/dev/null & 
nohup task_timer 1>/dev/null 2>/dev/null &
