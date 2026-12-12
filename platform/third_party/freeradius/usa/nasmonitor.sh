#!/bin/sh
binpath=.
execbin=nas
programme="$execbin -f nas.conf"
command=$binpath/$programme
writelog=$binpath/monitor.log
PS3="[PLEASE INPUT 1~8 or OTHER COMMAND]"
shlist="start_sh stop_sh start_$execbin restart_$execbin stop_$execbin snoop_$execbin hup_$execbin exit";
echo -e "***************please input 1 to 8 or command*******************"
select operation in $shlist
do
	echo  "current command is:$REPLY"
	echo  "result is:"
ps -C$execbin &>/dev/null
case $operation in
start_sh)
echo "$0 is running as background"
(
trap	""	TERM
trap	""	HUP TSTP
trap	"echo \"`date`:exit\">>$writelog 2>/dev/null; exit 0"	INT
while :
do
	ps -C$execbin 1>/dev/null 2>/dev/null
	if (test $? -ne 0);then
		$command 1>/dev/null 2>/dev/null
		wait
		ps -C$execbin 1>/dev/null 2>/dev/null
		if (test $? -eq 0);then
			echo "[`date`]$programme died and restart success....">>$writelog 2>/dev/null
		else
			echo "[`date`]$programme died and restart failure....">>$writelog 2>/dev/null
		fi
	fi
	sleep 10 1>/dev/null 2>/dev/null
done
) &
;;
stop_$execbin)
	if (test $? -eq 0); then
		killall -TERM $execbin 1>/dev/null 2>/dev/null
		killall -KILL $execbin 1>/dev/null 2>/dev/null
		echo "stop success"
	else
		echo "process isn't existing"
	fi
;;
start_$execbin)
	if (test $? -eq 0) ;then
		echo "process is existing"
	else
		if !(test -x $execbin); then
			echo "not find nas"
			exit	
		fi
		$command
		ps -C$execbin 1>/dev/null 2>/dev/null
		if (test $? -eq 0); then
			echo "start success"
		else
			echo "start failure"
		fi
	fi
;;
restart_$execbin)
	if (test $? -ne 0); then
		echo "process isn't existing"
	else
		killall -TERM $execbin 2>/dev/null
		killall -KILL $execbin 2>/dev/null
	fi
	if !(test -x $execbin); then
		echo "not find nas"
	fi
	$command
	ps -C$execbin 1>/dev/null 2>/dev/null
	if (test $? -eq 0); then
		echo "restart success"
	else
		echo "restart failure"
	fi
;;
snoop_$execbin)
	if (test $? -eq 0);then
		echo "process is existing"
	else
		echo "process isn't existing"
	fi
;;
hup_$execbin)
	if (test $? -eq 0); then
		killall -HUP $execbin 2>/dev/null;
		echo "re-read configuration file success"
	else
		echo "process isn't existing"
	fi
;;
stop_sh)
trap "echo '0'>./counts.log" TERM KILL
killall -9 nasmonitor.sh 1>/dev/null 2>/dev/null
;;
exit)
	break;
;;
*)
#	echo -e "\nUsage:$0 start_sh|stop_sh|start_$execbin|restart_$execbin|stop_$execbin|snoop_$execbin|hup_$execbin";
(
	clear
	($REPLY)
)
;;
esac
echo -e "***************please input 1 to 8 or command*******************"
done
