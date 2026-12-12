#!/bin/bash
#
#   $Id: ServiceManagerTest.sh,v 1.1 2001/10/26 21:47:53 icahoon Exp $
#

MACHINE="$(uname).$(uname -m)"
APP=ServiceManagerTest
if [ -x ./bin.debug.${MACHINE} ]
then

for FLAGS in "-f"
do

echo -e "./bin.debug.${MACHINE}/${APP} $FLAGS"
echo "-----------------------------------------------------"

./bin.debug.${MACHINE}/${APP} ${FLAGS}

done

fi
