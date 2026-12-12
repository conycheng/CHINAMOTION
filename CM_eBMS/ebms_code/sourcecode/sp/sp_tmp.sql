-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
create or replace procedure sp_tmp is 
  i number(4); 
  model varchar2(30); 
  cursor c_tmp is 
    select model_code  
      from model  
      where model_code like 'MBL%' 
        and model_code not in 
      ( 
        select model_code  
          from sale_plan_goods 
          where sale_plan_sn='GZ003'           
      ); 
 
begin 
  i:=329; 
  open c_tmp; 
  loop 
    i:=i+1; 
    fetch c_tmp into model; 
    exit when c_tmp%notfound; 
       insert into sale_plan_goods(sale_plan_sn, saleplan_goods_sn, model_code) 
         values('GZ003', i, model); 
  end loop; 
  commit; 
   
end sp_tmp; 
