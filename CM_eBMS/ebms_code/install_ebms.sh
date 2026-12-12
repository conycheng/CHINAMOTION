# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.

echo ">>>>>>>>>>>>>>compile server class , please waiting ..."
javac -encoding gb2312 -d $SERVER_CLASSES ./javasource/ejbserver/*.java
echo ">>>>>>>>>>>>>>compile client class , please waiting ..."
javac -encoding gb2312 -d $CLIENT_CLASSES ./javasource/client/*.java
echo ">>>>>>>>>>>>>>compile servlet class , please waiting ..."

javac -encoding gb2312 -d $SERVLET_CLASSES ./javasource/servlet/*.java

echo ">>>>>>>>>>>>>>compile report class , please waiting ..."
javac -encoding gb2312 -d $SERVER_CLASSES ./javasource/report/*.java


echo ">>>>>>>>>>>>>>begin copy jsp file(s) to target"


cp -r ./jsp/* $MYSERVER/public_html

echo ">>>>>>>>>>>>>>begin copy dtd file(s) to target"

cp -r dtd $MYSERVER/public_html

echo ">>>>>>>>>>>>>>begin copy dtd file(s) to target"

cp -r image $MYSERVER/public_html
