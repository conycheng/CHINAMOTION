@REM Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
@echo off
if not %JAVA_HOME%x==x goto set
echo JAVA_HOME not set
exit 1

:set
set JAVA=%JAVA_HOME%\bin\java

%JAVA%  -cp d:\bea\wlserver6.1\lib\weblogic.jar;mBSSClient.jar;symbeans.jar;framework.jar DemoUI