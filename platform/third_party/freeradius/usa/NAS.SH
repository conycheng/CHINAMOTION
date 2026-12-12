nas: nas.o
	$(CC) -g -I./ -lpthread  -L./ nas.o -o nas
nas.o: nas.c
	$(CC) -g -I./ -c nas.c
clean:
	rm -irf *.o
