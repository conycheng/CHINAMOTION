-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*
**  检查用户是否已定制过某项包月服务
**  History:
**    01. 2003/07/21 Created by lauhwa
*/
create or replace procedure check_user_orders 
 (p_mobile_number in  varchar2,
  p_service_ind   in  varchar2,
  rtn_state       out varchar2,
  rtn_packet_id   out varchar2,
  rtn_fee_code    out varchar2,
  rtn_code        out varchar2
 )
is
cursor c1(this_mobile varchar2) is
  select packet_id from customer_orders
    where mobile_number = this_mobile
    and status = 0;

cursor c2(this_packet_id varchar2, this_service_ind varchar2) is
  select service_ind from packet_detail
    where packet_id = this_packet_id
    and service_ind = this_service_ind;

have_ordered varchar2(1);
c_packet_id customer_orders.packet_id%type;
c_service_ind packet_detail.service_ind%type;
begin
  have_ordered := '0';
  open c1(p_mobile_number);
  loop
    fetch c1 into c_packet_id;
    exit when c1%notfound;
    rtn_packet_id := c_packet_id;
    open c2(c_packet_id, p_service_ind);
    fetch c2 into c_service_ind;
    if c2%found then
      have_ordered := '1';
    else
      begin
        select fee_code into rtn_fee_code
          from servicepack_list where packet_id = c_packet_id;
        exception
          when no_data_found then
            rtn_fee_code := '500';   -- defualt 5yuan/month
      end;
    end if;
    close c2;
  end loop;
  close c1;
  rtn_state := have_ordered;
  rtn_code := '0';

  if c_packet_id is null or c_packet_id = '' then
    begin
      select packet_id into c_packet_id from packet_detail
        where service_ind = p_service_ind and mult_flag='0';
      exception
        when no_data_found then
          rtn_code := '1';
    end;
    begin
      select fee_code into rtn_fee_code from servicepack_list
        where packet_id = c_packet_id;
      exception
        when no_data_found then
          rtn_fee_code := '500';
    end;
  end if;
  rtn_packet_id := c_packet_id;
exception
  when others then
    if c1%isopen then
      close c1;
    end if;
    if c2%isopen then
      close c2;
    end if;
    rtn_code := '1';
end;
/
show errors;

