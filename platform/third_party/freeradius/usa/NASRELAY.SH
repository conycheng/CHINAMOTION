nasrelay: nasrelay.o
	$(CC) -g -I./ -lpthread  -L./ nasrelay.o -o nasrelay
nasrelay.o: nasrelay.c
	$(CC)  -g -I./ -c nasrelay.c
clean:
	rm -irf *.o
