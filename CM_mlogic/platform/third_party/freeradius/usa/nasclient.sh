nasclient: nasclient.o
	$(CC) -g -I./ -lpthread  -L./ nasclient.o -o nasclient
nasclient.o: nasclient.c
	$(CC)  -g -I./ -c nasclient.c
clean:
	rm -irf *.o
