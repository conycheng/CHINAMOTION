#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
echo "打包所有的运行文件，制作安装程序"

echo "============smmid Bin Program...=============="
tar cvf smmid-bin.tar \
                        bin-install.sh \
                        extmod/*.so    \
                        runtime/run.sh \
                        runtime/smmain \
                        svc/smpxml.dtd \
                        xmlparser/syntaxCheck \
			lib/libclntsh.so.8.0 \
                        lib/libicudt20l.so \
                        lib/libicuuc.so.20.2 \
                        lib/libxerces-c1_6_0.so \
			lib/libwtc8.so \
                        			   \
                	vslink/smlink \
        		vslink/Conf.xml \
		        vslink/attributes.xml \
		        vslink/attributevalues.xml \
		        vslink/run.sh \
		        vslink/check_task.ini \
		        vslink/check_task \
		        vslink/task_timer \
                        				\
                	console/tui \
		        console/common/clripc \
                        			\
                        gui2.0/gui \
                        gui2.0/conf.ini \
		        gui2.0/passwd \
		        gui2.0/gui \
		        gui2.0/gui.sh \
						\
			momt/momt     \
                	momt/momt.xml \
		        momt/attributes.xml \
		        momt/attributevalues.xml \
		        momt/run.sh \
		   					\
                	smsomc/smsomc \
                	smsomc/smsomc_check \
        		smsomc/smsomc_timer \
		        smsomc/smsomc_files \
		        smsomc/base.ini \
		        smsomc/check_task.ini \
		        smsomc/omc.xml \
		        smsomc/run.sh;
                           			        	
gzip smmid-bin.tar ;

echo "============   end   =============="
