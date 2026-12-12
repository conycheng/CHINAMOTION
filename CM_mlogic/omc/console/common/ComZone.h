/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "ComZoneBase.h"


#define PERMS 0666

class CComZone:public CComZoneBase
{
public:
  CComZone ();
  virtual ~ CComZone ();

public:
  bool ReadServiceInfo (long index, COMZONE & comZone);
  bool WriteServiceInfo (long index, COMZONE comZone);

private:
  void Unlock (int i);
  void Lock (int i);

private:
    bool GetMem (int id);

private:
  void PrintError (char *mess);
  bool GetSem (int index = 0);
  void trace (string msg);
  bool Remove_s (int index);	//obsolete

private:
  int semid, shmid;
  LPCOMZONE zone;
};
