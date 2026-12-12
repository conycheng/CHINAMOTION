-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
CREATE INDEX idx_ers_stinpage ON ers_repair(stn_id,page_no) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_lidgsmno ON ers_repair(lid_gsm_no) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_serialno ON ers_repair(serial_no) TABLESPACE indexes2
      STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);
CREATE INDEX idx_ers_imei ON ers_repair(imei) TABLESPACE indexes2
     STORAGE (INITIAL 1000K  NEXT 100K
               MINEXTENTS 1   MAXEXTENTS 121 PCTINCREASE 0);