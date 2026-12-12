#!/bin/sh

ps -Cnas 1>/dev/null 2>/dev/null
case $1 in
stop)
	if (test $? -eq 0); then
		killall -TERM nas 2>/dev/null
		killall -KILL nas 2>/dev/null
		echo "stop success"
	else
		echo "process isn't existing"
	fi
;;
start)
	if (test $? -eq 0) ;then
		echo "process is existing"
		exit;
	else
		if !(test -x nas); then
			echo "not find nas"
			exit	
		fi
		./nas -f nas.conf
		ps -Cnas 1>/dev/null 2>/dev/null
		if (test $? -eq 0); then
			echo "start success"
		else
			echo "start failure"
		fi
	fi
;;
restart)
	if (test $? -ne 0); then
		echo "process isn't existing"
	else
		killall -TERM nas 2>/dev/null
		killall -KILL nas 2>/dev/null
	fi
	if !(test -x nas); then
		echo "not find nas"
		exit	
	fi
	./nas -f nas.conf
	ps -Cnas 1>/dev/null 2>/dev/null
	if (test $? -eq 0); then
		echo "restart success"
	else
		echo "restart failure"
	fi
;;
snoop)
	if (test $? -eq 0);then
		echo "process is existing"
	else
		echo "process isn't existing"
	fi
;;
hup)
	if (test $? -eq 0); then
		killall -HUP nas 2>/dev/null;
		echo "re-read configuration file success"
	else
		echo "process isn't existing"
	fi
;;
*)
	echo "Usage:""$0" "stop|start|restart|hup|snoop"
;;
esac
