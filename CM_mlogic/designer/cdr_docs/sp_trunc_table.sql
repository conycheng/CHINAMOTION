-- CM_MLogic - China Motion middleware archive (1992-2004)
-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
-- Archived source code. No open-source license is granted.
-- See LICENSE and NOTICE for details.
/*****************************************
* 动态PL/SQL, 在存储过程里快速清空表
******************************************/

CREATE OR REPLACE PROCEDURE trunc_table
(p_tab    IN  VARCHAR2,
 p_status OUT NUMBER) IS

v_cursorid  INTEGER;
p_stmt varchar2(30);
p_rows number(30);

BEGIN
   p_stmt := 'truncate table '||p_tab;
   v_cursorid := DBMS_SQL.OPEN_CURSOR;
   p_status := 0;
   DBMS_SQL.PARSE(v_cursorid,p_stmt,DBMS_SQL.NATIVE);
   p_rows := DBMS_SQL.EXECUTE(v_cursorid);
   DBMS_SQL.CLOSE_CURSOR(v_cursorid);
EXCEPTION
   WHEN OTHERS THEN
      p_status := sqlcode;
      DBMS_SQL.CLOSE_CURSOR(v_cursorid);
END trunc_table;
/
