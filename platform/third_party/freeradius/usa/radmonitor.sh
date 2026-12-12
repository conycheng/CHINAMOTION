#!/bin/sh
binpath=/usr/local/sbin
programme=radiusd
command=$binpath/$programme
writelog=$binpath/monitor.log
(
trap	""	TERM
trap	""	HUP TSTP
trap	"echo \"`date`:exit\">>$writelog 2>/dev/null; exit 0"	INT
while :
do
	ps -C$programme 1>/dev/null 2>/dev/null
	if (test $? -ne 0);then
		$command 1>/dev/null 2>/dev/null
		wait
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
