#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.

echo "========================================================="
echo "=   先建立smrun用户，拷贝smmid-bin.tar.gz 到临时目录    ="
echo "=   然后解开smmid-bin.tar.gz,以root用户执行安装脚本     ="
echo "=   bin-install.sh 完成安装. 系统以smrun用户运行。      ="
echo "========================================================="

#HOME_PATH=/home/smrun
INSTALL_PATH=/home/smrun/smmid

echo "															"
echo "拷贝中间件文件......"
if [ -d $INSTALL_PATH ]; then
  echo "  安装目录已经存在"
else
  mkdir  $INSTALL_PATH
fi
cp -r -f  *  $INSTALL_PATH

echo "															"
echo "改变执行权限......"
chmod +x  $INSTALL_PATH/runtime/smmain
chmod +x  $INSTALL_PATH/runtime/run.sh
chmod +x  $INSTALL_PATH/vslink/smlink
chmod +x  $INSTALL_PATH/console/tui
chmod +x  $INSTALL_PATH/gui2.0/gui
chmod +x  $INSTALL_PATH/xmlparser/syntaxCheck

echo "															"
echo "拷贝文件......"
cp -f $INSTALL_PATH/lib/libclntsh.so.8.0     /usr/local/lib
cp -f $INSTALL_PATH/lib/libxerces-c1_6_0.so  /usr/local/lib
cp -f $INSTALL_PATH/lib/libicudt20l.so       /usr/local/lib
cp -f $INSTALL_PATH/lib/libicuuc.so.20.2     /usr/local/lib
cp -f $INSTALL_PATH/lib/libwtc8.so           /usr/local/lib

echo "															"
echo "安装库......"
ln -s /usr/local/lib/libclntsh.so.8.0    /usr/local/lib/libclntsh.so
ln -s /usr/local/lib/libxerces-c1_6_0.so /usr/local/lib/libxerces-c.so
ln -s /usr/local/lib/libicuuc.so.20.2    /usr/local/lib/libicuuc.so.20

echo  "/usr/local/lib" >> /etc/ld.so.conf 
/sbin/ldconfig

echo "															"
echo "改变组......"
chown -R smrun:smrun $INSTALL_PATH

echo "==================安装完毕==============================="

