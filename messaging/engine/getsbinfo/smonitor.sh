#!/bin/sh
# CM_MLogic - China Motion middleware archive (1992-2004)
# Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
# Archived source code. No open-source license is granted.
# See LICENSE and NOTICE for details.
programme=recvsbinfo
command="./run.sh"
writelog=monitor.log
(
trap	""	TERM
trap	""	HUP TSTP
trap	"echo \"`date`:exit\">>$writelog 2>/dev/null; exit 0"	INT
while :
do
	ps -C$programme 1>/dev/null 2>/dev/null
	if (test $? -ne 0);then
		$command
		ps -C$programme 1>/dev/null 2>/dev/null
		if (test $? -eq 0);then
			echo "[`date`]$programme died and restart success....">>$writelog 2>/dev/null
		else
			echo "[`date`]$programme died and restart failure....">>$writelog 2>/dev/null
		fi
	fi
	sleep 10 1>/dev/null 2>/dev/null
done
) &
