#!/usr/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.

echo "========================================================="
echo "=   先建立smrun用户，拷贝smmid-bin.tar.gz到smrun主目录  ="
echo "=   /home/smmrun下，在Home目录下以root用户执行smmid-in  ="
echo "=   stall.sh,完成安装.                                  ="
echo "========================================================="

HOME_PATH=/home/smrun
INSTALL_PATH=/home/smrun/smmid

echo "==================安装短信业务中间件======================"

echo "解开......"
cd     $HOME_PATH 
mkdir  $INSTALL_PATH
cp -f  smmid-bin.tar.gz $INSTALL_PATH
cd     $INSTALL_PATH
gunzip smmid-bin.tar.gz
tar    xvf smmid-bin.tar
rm -f  smmid-bin.tar

echo "改变执行权限......"

chmod +x  runtime/smmain
chmod +x  runtime/run.sh
chmod +x  vslink/sm
chmod +x  console/tui
chmod +x  gui/gui
chmod +x  xmlparser/syntaxCheck

echo "拷贝文件......"
cp -f lib/libclntsh.so.8.0     /usr/local/lib
cp -f lib/libxerces-c1_6_0.so  /usr/local/lib
cp -f lib/libicudt20l.so       /usr/local/lib
cp -f lib/libicuuc.so.20.2     /usr/local/lib
cp -f lib/libwtc8.so           /usr/local/lib
echo "安装库......"

ln -s /usr/local/lib/libclntsh.so.8.0    /usr/local/lib/libclntsh.so
ln -s /usr/local/lib/libxerces-c1_6_0.so /usr/local/lib/libxerces-c.so
ln -s /usr/local/lib/libicuuc.so.20.2    /usr/local/lib/libicuuc.so.20

echo  "/usr/local/lib" >> /etc/ld.so.conf 
/sbin/ldconfig

echo "改变组......"
chown -R smrun:smrun $HOME_PATH

echo "==================安装完毕==============================="
