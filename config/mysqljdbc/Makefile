#
# Makefile for mm mysql drivers
# $Id: Makefile,v 1.2 1998/08/25 04:02:25 mmatthew Exp $
#

JAVAC = /usr/local/jdk118/bin/javac
JAVAC_FLAGS =-O -g 

all:
	$(JAVAC) $(JAVAC_FLAGS) org/gjt/mm/mysql/*.java

jar: all
	jar -cv0f mysql_uncomp.jar org/gjt/mm/mysql/*.class; jar -cvf mysql_comp.jar org/gjt/mm/mysql/*.class

clean:
	rm -f org/gjt/mm/mysql/*.class org/gjt/mm/mysql/*~

gjt:
	cp CHANGES README COPYING ../mm-for-gjt/java/org/gjt/mm/mysql; cp org/gjt/mm/mysql/*.java ../mm-for-gjt/java/org/gjt/mm/mysql
