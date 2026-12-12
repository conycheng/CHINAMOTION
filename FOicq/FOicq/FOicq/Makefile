sk: sk.o qqtmp.o friendlist.o qqproto.o
	gcc -o sk sk.o friendlist.o qqproto.o qqtmp.o

qqtmp.o: qqtmp.asm
	nasm -f elf qqtmp.asm

sk.o: sk.c
	gcc -c -g sk.c

friendlist.o: friendlist.c
	gcc -c -g friendlist.c

qqproto.o: qqproto.c
	gcc -c -g qqproto.c

