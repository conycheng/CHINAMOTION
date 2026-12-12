options(errors=1000)
load data
infile 'data1.txt'
badfile 'err.txt'
insert into table members_personal
fields terminated by X'09'
TRAILING NULLCOLS
(members_id,
 login_name,
 like_name,
 password,
 birthday,
 question,
 answer,
 email,
 real_name,
 sex,
 country,
 area,
 city,
 status,
 created_date,
 nation,
 native,
 userlastip,
 modifydate
 )
 