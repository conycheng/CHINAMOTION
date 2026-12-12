# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
c++ task_timer.cpp -o task_timer ../omclog/cShm.o ../omclog/omclog.o
c++  -lpthread check_task.cpp ../omclog/omclog.cpp -o check_task
mv check_task ../.
mv task_timer ../.

