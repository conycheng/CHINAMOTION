-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace procedure set_seq is
cursor c1 is
       select equip_seq.nextval from dual;
cursor c2 is
       select rowid from backup_equipment_data where equipseq=99999;
i_seq number(15);
i_rowid  varchar2(20);

begin
    open c2;
    loop
       fetch c2 into i_rowid;
       exit when c2%notfound;
       open c1;
       fetch c1 into i_seq;
       update backup_equipment_data set equipseq=i_seq where rowid=i_rowid;
       close c1;
    end loop;
    close c2;
    commit;
end;
/