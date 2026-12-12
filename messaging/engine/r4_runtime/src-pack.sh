#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
echo "删除所有的 .o .tar .tar.gz等临时文件"

rm  -f                 \
    common/*.o         \
    sme/*.o			   \
    smp/*.o            \
    runtime/*.o        \
    extmod/*.o         \
    lib/*.o            \
    xmlparser/*.o      \
    vslink/obj/*.o     \
    vslink/common/*.o     \
    vslink/omclog/*.o     \
    console/common/*.o \
    gui2.0/TinyXML/*.o \
    gw-reader/gui/*.o  \
    momt/src/*.o       \
    
echo "打包所有原程序文件"
tar cvf smmid-src.tar  \
	include/ 		 \
	common/ 		 \
	sme/ 			 \
	smp/ 			 \
	runtime/         \
	extmod/          \
	lib/ 			 \
	svc/			 \
	xmlparser/       \
					 \
	Makefile 		 \
	Makefile.inc	 \
	smmid_install.sh \
					 \
 	vslink/         \
 					\
	console/ 		\
	gui2.0/			\
					\
 	gw-reader/      \
 	momt/           \
 					\
 	smsomc/
