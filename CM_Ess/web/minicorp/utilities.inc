<!-- Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. -->
<%
'***********************************************************
'
'	本文件包含所有页面调用的初始化过程、函数及
'	常量定义，非必要切勿修改！！！
'
'***********************************************************

'***********************************************************
'常量定义
'***********************************************************
CUT_SPACE="&nbsp;"
CUT_ERROR="**ERROR**"
SCRIPT_NAME=LCase(Request.ServerVariables("SCRIPT_NAME"))

'***********************************************************
'初始化过程
'***********************************************************
if (Instr(SCRIPT_NAME, "login")<=0) and (isNull(Session("company")) or Session("company")="") then
	Response.Redirect "login.asp"
end if
if Session("Conn")="" then
	Set Session("Conn")=Server.CreateObject("ADODB.Connection")
	Session("Conn").open "szdbs2","ess","eeeeee"
end if
Set Conn=Session("Conn")

'***********************************************************
'内部函数
'***********************************************************
function FUT_DoSearch(Sqlequipdetail)
dim RSequipdetail
Set RSequipdetail = Conn.Execute(Sqlequipdetail)
if not RSequipdetail.EOF then
	FUT_DoSearch=FUT_NullToSpace(RSequipdetail(0))
else
	FUT_DoSearch=CUT_ERROR
end if
RSequipdetail.Close
Set RSequipdetail=Nothing
end function

'***********************************************************
'function FUT_NullToSpace(source)
'如果source为空,返回空格
'***********************************************************
function FUT_NullToSpace(source)
if isNull(source) or source="" then
	FUT_NullToSpace=CUT_SPACE
else
	FUT_NullToSpace=source
end if
end function

'***********************************************************
'FUT_GetEquipDetail(equipno, equipdetail)
'根据equipno指定的设备编号查出设备名称、规格...
'***********************************************************
function FUT_GetEquipDetail(equipno, equipdetail)
dim Sqlequipdetail,RSequipdetail
if isNull(equipno) or equipno="" then
	FUT_GetEquipDetail=CUT_SPACE
	exit function
elseif equipdetail="equipname" then		'设备名称
	Sqlequipdetail="select name from ess.equipname,ess.equipment where (ess.equipment.id='"&equipno&"') and (equipname=ess.equipname.id)"
elseif equipdetail="equipspec" then	'设备规格
	Sqlequipdetail="select name from ess.equipspec,ess.equipment where ess.equipment.id='"&equipno&"' and ess.equipment.equipspec=ess.equipspec.id"
elseif equipdetail="freq" then		'设备频率
	Sqlequipdetail="select freq from ess.equipfreq,ess.equipment where ess.equipment.id='"&equipno&"' and ess.equipment.equipfreq=ess.equipfreq.id"
elseif equipdetail="freqseg" then	'设备频段
	Sqlequipdetail="select name from ess.FreqSeg,ess.equipment where ess.equipment.id='"&equipno&"' and ess.equipment.freqseg=ess.freqseg.id"
elseif equipdetail="outno" then	'出厂编号
	Sqlequipdetail="select outno from ess.equipment where id='"&equipno&"'"
elseif equipdetail="seriesno" then	'设备序列号
	Sqlequipdetail="select seriesno from ess.equipment where id='"&equipno&"'"
elseif equipdetail="station" then	'基站名
	Sqlequipdetail="select name from ess.station,ess.equipment where ess.equipment.id='"&equipno&"' and ess.equipment.stationid=ess.station.id"
else
	FUT_GetEquipDetail=CUT_ERROR
	exit function
end if
FUT_GetEquipDetail=FUT_DoSearch(Sqlequipdetail)
if FUT_GetEquipDetail=CUT_ERROR then
	Set RSequipdetail=conn.Execute("select * from ess.equipment where id='"&equipno&"'")
	if not RSequipdetail.EOF then
		FUT_GetEquipDetail=CUT_SPACE
	end if
	RSequipdetail.Close
	Set RSequipdetail=Nothing
end if
end function

'***********************************************************
'FUT_GetEquipDetailFormID(detailid, equipdetail)
'根据detailid指定的属性编号查出属性名称
'***********************************************************
function FUT_GetEquipDetailFromID(detailid, equipdetail)
dim Sqlequipdetail
if detailid="" or isNull(detailid) then
	FUT_GetEquipDetailFromID=CUT_SPACE
	exit function
elseif equipdetail="equipname" then	'设备名称
	Sqlequipdetail="select name from ess.equipname where id='"&detailid&"'"
elseif equipdetail="equipspec" then	'设备规格
	Sqlequipdetail="select name from ess.equipspec where id='"&detailid&"'"
elseif equipdetail="freq" then		'设备频率
	Sqlequipdetail="select freq from ess.equipfreq where id='"&detailid&"'"
elseif equipdetail="freqseg" then	'设备频段
	Sqlequipdetail="select name from ess.FreqSeg where id='"&detailid&"'"
elseif equipdetail="inclass" then	'入库类型
	Sqlequipdetail="select name from ess.inclass where id='"&detailid&"'"
elseif equipdetail="outclass" then	'出库类型
	Sqlequipdetail="select name from ess.outclass where id='"&detailid&"'"
elseif equipdetail="moneykind" then	'币种类型
	Sqlequipdetail="select name from ess.moneykind where id='"&detailid&"'"
elseif equipdetail="sign" then	'资产性质
	Sqlequipdetail="select name from ess.sign where id='"&detailid&"'"
elseif equipdetail="station" then	'基站名
	Sqlequipdetail="select name from ess.station where id='"&detailid&"'"
elseif equipdetail="company" then	'公司名
	Sqlequipdetail="select name from ess.company where id='"&detailid&"'"
else
	FUT_GetEquipDetailFromID=CUT_ERROR
	exit function
end if
FUT_GetEquipDetailFromID=FUT_DoSearch(Sqlequipdetail)
end function

'***********************************************************
'FUT_GetEquipDetailFormIDName(detailid, equipdetail,equipname)
'根据detailid和equipname指定的属性编号查出属性名称
'***********************************************************
function FUT_GetEquipDetailFromIDName(detailid, equipdetail,equipname)
dim Sqlequipdetail
if detailid="" or isNull(detailid) then
	FUT_GetEquipDetailFromID=CUT_SPACE
	exit function
elseif equipdetail="freqseg" then	'设备频段
	Sqlequipdetail="select name from ess.FreqSeg where id='"&detailid&"' and EQUIPNAME = '"&equipname&"'"
response.write(Sqlequipdetail)
else
	FUT_GetEquipDetailFromID=CUT_ERROR
	exit function
end if
FUT_GetEquipDetailFromIDName=FUT_DoSearch(Sqlequipdetail)
end function


'***********************************************************
'function FUT_ListEquipDetail(equipdetail)
'返回指定的设备属性列表
'***********************************************************
function FUT_ListEquipDetail(detailid,equipdetail)
dim RSequipdetail,Sqlequipdetail
FUT_ListEquipDetail=""
if equipdetail="equipname" then		'设备名称
	if detailid="" then
		Sqlequipdetail="select id,name from ess.equipname order by id"
	elseif detailid="1" then
                Sqlequipdetail="select id,name from ess.equipname where type = 1 order by id"
	elseif detailid="0" then
                Sqlequipdetail="select id,name from ess.equipname where type = 0 order by id"
	else
		Sqlequipdetail="select id,name from ess.equipname where type='"&detailid&"' order by id"
	end if
elseif equipdetail="equipspec" then	'设备规格
	Sqlequipdetail="select id,name from ess.equipspec where nameid='"&detailid&"' order by id"
elseif equipdetail="freq" then		'设备频率
	Sqlequipdetail="select id,freq from ess.equipfreq order by id"
elseif equipdetail="freqseg" then	'设备频段
	Sqlequipdetail="select id,name from ess.FreqSeg where equipname='"&detailid&"' order by id"
elseif equipdetail="station" then	'基站名
	Sqlequipdetail="select id,name from ess.station where companyid='"&detailid&"' order by id"
elseif equipdetail="company" then	'公司名
	Sqlequipdetail="select id,name from ess.company order by id"
else
	exit function
end if
set RSequipdetail=conn.execute(Sqlequipdetail)
Do while not RSequipdetail.EOF
	FUT_ListEquipDetail=FUT_ListEquipDetail&Chr(10)&"<option value="""&RSequipdetail(0)&""">"&RSequipdetail(1)&"</option>"
	RSequipdetail.MoveNext
loop
RSequipdetail.Close
Set RSequipdetail=Nothing
end function

%>