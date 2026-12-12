-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
/*
** intial test data by ess_hide
*/

insert into Groups values (0,'系统开发组','本系统的开发人员组，可做所有功能模块');
insert into Groups values (1,'系统管理员组','使用本系统的管理人员');
insert into Groups values (2,'工程部门管理人员组','部门管理者');
insert into Groups values (3,'工程部门业务人员组','部门业务员');
insert into Groups values (4,'查询用户组','只可做业务查询者');

insert into Users values (1,'Administrator','系统管理员','system','19980101','20101231','','');
insert into Users values (2,'Robert','卢韬','Robert123','','','Robert@cm.com.cn','');
insert into Users values (4,'Walter','骆文瑾','Walter123','','','Walter@cm.com.cn','');
insert into Users values (5,'Guest1','Guest1','Guest1','','','','');
insert into Users values (6,'Guest2','Guest2','Guest2','','','','');

insert into MudlAuth values ('001','Module1');
insert into MudlAuth values ('002','Module2');
insert into MudlAuth values ('003','Module3');
insert into MudlAuth values ('004','Module4');

insert into GroupAuth values (0,'001');
insert into GroupAuth values (0,'002');
insert into GroupAuth values (0,'003');
insert into GroupAuth values (0,'004');
insert into GroupAuth values (1,'001');
insert into GroupAuth values (1,'003');
insert into GroupAuth values (1,'004');
insert into GroupAuth values (2,'002');
insert into GroupAuth values (2,'003');
insert into GroupAuth values (3,'001');

insert into User_Group values (1,0);
insert into User_Group values (2,0);
insert into User_Group values (3,0);
insert into User_Group values (4,0);
insert into User_Group values (5,2);
insert into User_Group values (5,4);
insert into User_Group values (6,3);
insert into User_Group values (6,4);

commit;
