<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@page import="cm.*"%>
<jsp:useBean id="query_bean" class="cm.ebms.cmc.report.ReportComm" scope="page" />
<%
	cm.Resultobj store_res = new cm.Resultobj();
	store_res = query_bean.getStoreInfo("0");
	int store_count = 0;
	if(store_res.getStatus()==0){
		store_count = store_res.getRows()-1;
	}
	
	cm.Resultobj supply_res = new cm.Resultobj();
	supply_res = query_bean.getSupplyInfo("0");
	int supply_count = 0;
	if(supply_res.getStatus()==0){
		supply_count = supply_res.getRows()-1;
	}
%>
<html>
<head>
<meta HTTP-EQUIV="Content-Type" CONTENT="text/html; charset=gb2312">
<LINK REL="stylesheet" TYPE="text/css" HREF="show.css">
</head>
<body topmargin="0" leftmargin="0">

<table border="0" width=600 cellspacing="0" cellpadding="0">
  <tr>
    <td width="100%">
	<td>
  </tr>
  <tr>
    <td width="100%">
  <table border="1" cellspacing="0" cellpadding="0" bordercolorlight="#0000ff" bordercolordark="#CCCCCC" width="100%" class=text height="116">
    <tr bgcolor="#6699ff" align="center">
      <td width="100%" height="17">
        <p align="left"><b><font color="#FFFFFF">业务查询-&gt;进销存</font></b></p>
      </td>
    </tr>

    <tr bgcolor="#ececFF">
      <td width="100%" height="15" valign="middle">    
      &nbsp;     
      </td> 
    </tr> 
     
    <tr bgcolor="#ececFF">
      <td width="100%" height="80" valign="middle">    
      <b><font color="#0000FF">按</font><font color="#FF0000">单店</font></b><font color="#0000FF"><b>查询</b></font>      
      <table border="0" cellpadding="0" cellspacing="0" width="634" class="text">
        <tr>
          <td width="235" valign="middle" align="left" height="50%">日期从<select name="begin_year" size="1"> 
	          <option value="2001" selected>2001年</option>
       </select><select name="begin_month" size="1">        
	          <option value="1">1月</option>
	          <option value="2">2月</option>
	          <option value="3">3月</option>
	          <option value="4">4月</option>
	          <option value="5">5月</option>
	          <option value="6">6月</option>
	          <option value="7">7月</option>
	          <option value="8" selected>8月</option>
	          <option value="9">9月</option>
	          <option value="10">10月</option>
	          <option value="11">11月</option>
	          <option value="12">12月</option>
        </select><select name="begin_day" size="1">        
	          <option value="1">1日</option>
	          <option value="2">2日</option>
	          <option value="3">3日</option>
	          <option value="4">4日</option>
	          <option value="5">5日</option>
	          <option value="6">6日</option>
	          <option value="7">7日</option>
	          <option value="8">8日</option>
	          <option value="9">9日</option>
	          <option value="10">10日</option>
	          <option value="11">11日</option>
	          <option value="12">12日</option>
	          <option value="13">13日</option>
	          <option value="14">14日</option>
	          <option value="15">15日</option>
	          <option value="16">16日</option>
	          <option value="17">17日</option>
	          <option value="18">18日</option>
	          <option value="19">19日</option>
	          <option value="20">20日</option>
	          <option value="21">21日</option>
	          <option value="22">22日</option>
	          <option value="23">23日</option>
	          <option value="24" selected>24日</option>
	          <option value="25">25日</option>
	          <option value="26">26日</option>
	          <option value="27">27日</option>
	          <option value="28">28日</option>
	          <option value="29">29日</option>
	          <option value="30">30日</option>
	          <option value="31">31日</option>
        </select>
          </td>
          <td width="395" valign="middle" align="left" height="100%" rowspan="2">
          <select name=sc onchange="diary_manage.submit();" size="1">         
         
        	<%for(int i=1;i<=store_count;i++){%>
          		<option value="<%=store_res.getCell("stor_id",i)%>"><%=store_res.getCell("stor_id",i) + "-" + store_res.getCell("stor_name",i) %></option>
          	<%}%>
         
            </select>　
            <select name=model onchange="diary_manage.submit();" size="1">
        
        	<option value="1" selected>手机</option>
        
         
              <option value="2">配件</option>
              <option value="3">卡类</option>
              <option value="4">其它</option>
            </select>　<input type=submit name="MadeDiary" value="查询"></td>
        </tr>
        <tr>
          <td width="235" valign="middle" align="left" height="50%">　　到<select name="begin_year" size="1"> 
	          <option value="2001" selected>2001年</option>
       </select><select name="begin_month" size="1">        
	          <option value="1">1月</option>
	          <option value="2">2月</option>
	          <option value="3">3月</option>
	          <option value="4">4月</option>
	          <option value="5">5月</option>
	          <option value="6">6月</option>
	          <option value="7">7月</option>
	          <option value="8" selected>8月</option>
	          <option value="9">9月</option>
	          <option value="10">10月</option>
	          <option value="11">11月</option>
	          <option value="12">12月</option>
        </select><select name="begin_day" size="1">        
	          <option value="1">1日</option>
	          <option value="2">2日</option>
	          <option value="3">3日</option>
	          <option value="4">4日</option>
	          <option value="5">5日</option>
	          <option value="6">6日</option>
	          <option value="7">7日</option>
	          <option value="8">8日</option>
	          <option value="9">9日</option>
	          <option value="10">10日</option>
	          <option value="11">11日</option>
	          <option value="12">12日</option>
	          <option value="13">13日</option>
	          <option value="14">14日</option>
	          <option value="15">15日</option>
	          <option value="16">16日</option>
	          <option value="17">17日</option>
	          <option value="18">18日</option>
	          <option value="19">19日</option>
	          <option value="20">20日</option>
	          <option value="21">21日</option>
	          <option value="22">22日</option>
	          <option value="23">23日</option>
	          <option value="24" selected>24日</option>
	          <option value="25">25日</option>
	          <option value="26">26日</option>
	          <option value="27">27日</option>
	          <option value="28">28日</option>
	          <option value="29">29日</option>
	          <option value="30">30日</option>
	          <option value="31">31日</option>
        </select>
          </td>
        </tr>
      </table>
      </td> 
    </tr> 
     
    <tr bgcolor="#ececFF">
      <td width="100%" height="80" valign="middle">    
      <b><font color="#0000FF">按</font><font color="#FF0000">区域</font></b><font color="#0000FF"><b>查询</b></font>      
      <table border="0" cellpadding="0" cellspacing="0" width="634" class="text">
        <tr>
          <td width="235" valign="middle" align="left" height="50%">日期从<select name="begin_year" size="1"> 
	          <option value="2001" selected>2001年</option>
       </select><select name="begin_month" size="1">        
	          <option value="1">1月</option>
	          <option value="2">2月</option>
	          <option value="3">3月</option>
	          <option value="4">4月</option>
	          <option value="5">5月</option>
	          <option value="6">6月</option>
	          <option value="7">7月</option>
	          <option value="8" selected>8月</option>
	          <option value="9">9月</option>
	          <option value="10">10月</option>
	          <option value="11">11月</option>
	          <option value="12">12月</option>
        </select><select name="begin_day" size="1">        
	          <option value="1">1日</option>
	          <option value="2">2日</option>
	          <option value="3">3日</option>
	          <option value="4">4日</option>
	          <option value="5">5日</option>
	          <option value="6">6日</option>
	          <option value="7">7日</option>
	          <option value="8">8日</option>
	          <option value="9">9日</option>
	          <option value="10">10日</option>
	          <option value="11">11日</option>
	          <option value="12">12日</option>
	          <option value="13">13日</option>
	          <option value="14">14日</option>
	          <option value="15">15日</option>
	          <option value="16">16日</option>
	          <option value="17">17日</option>
	          <option value="18">18日</option>
	          <option value="19">19日</option>
	          <option value="20">20日</option>
	          <option value="21">21日</option>
	          <option value="22">22日</option>
	          <option value="23">23日</option>
	          <option value="24" selected>24日</option>
	          <option value="25">25日</option>
	          <option value="26">26日</option>
	          <option value="27">27日</option>
	          <option value="28">28日</option>
	          <option value="29">29日</option>
	          <option value="30">30日</option>
	          <option value="31">31日</option>
        </select>
          </td>
          <td width="395" valign="middle" align="left" height="100%" rowspan="2"><select name=model onchange="diary_manage.submit();" size="1">
        
        	<option value="1" selected>手机</option>
        
         
              <option value="2">配件</option>
              <option value="3">卡类</option>
              <option value="4">其它</option>
            </select>　<input type=submit name="MadeDiary" value="查询"></td>
        </tr>
        <tr>
          <td width="235" valign="middle" align="left" height="50%">　　到<select name="begin_year" size="1"> 
	          <option value="2001" selected>2001年</option>
       </select><select name="begin_month" size="1">        
	          <option value="1">1月</option>
	          <option value="2">2月</option>
	          <option value="3">3月</option>
	          <option value="4">4月</option>
	          <option value="5">5月</option>
	          <option value="6">6月</option>
	          <option value="7">7月</option>
	          <option value="8" selected>8月</option>
	          <option value="9">9月</option>
	          <option value="10">10月</option>
	          <option value="11">11月</option>
	          <option value="12">12月</option>
        </select><select name="begin_day" size="1">        
	          <option value="1">1日</option>
	          <option value="2">2日</option>
	          <option value="3">3日</option>
	          <option value="4">4日</option>
	          <option value="5">5日</option>
	          <option value="6">6日</option>
	          <option value="7">7日</option>
	          <option value="8">8日</option>
	          <option value="9">9日</option>
	          <option value="10">10日</option>
	          <option value="11">11日</option>
	          <option value="12">12日</option>
	          <option value="13">13日</option>
	          <option value="14">14日</option>
	          <option value="15">15日</option>
	          <option value="16">16日</option>
	          <option value="17">17日</option>
	          <option value="18">18日</option>
	          <option value="19">19日</option>
	          <option value="20">20日</option>
	          <option value="21">21日</option>
	          <option value="22">22日</option>
	          <option value="23">23日</option>
	          <option value="24" selected>24日</option>
	          <option value="25">25日</option>
	          <option value="26">26日</option>
	          <option value="27">27日</option>
	          <option value="28">28日</option>
	          <option value="29">29日</option>
	          <option value="30">30日</option>
	          <option value="31">31日</option>
        </select>
          </td>
        </tr>
      </table>
      </td> 
    </tr> 
     
    <tr bgcolor="#ececFF">
      <td width="100%" height="80" valign="middle">    
      <b><font color="#0000FF">按</font><font color="#FF0000">品类</font></b><b><font color="#0000FF">查询（</font><font color="#FF0000">品类</font><font color="#0000FF">模糊查询）</font>      
      </b>      
      <table border="0" cellpadding="0" cellspacing="0" width="634" class="text">
        <tr>
          <td width="235" valign="middle" align="left" height="50%">日期从<select name="begin_year" size="1"> 
	          <option value="2001" selected>2001年</option>
       </select><select name="begin_month" size="1">        
	          <option value="1">1月</option>
	          <option value="2">2月</option>
	          <option value="3">3月</option>
	          <option value="4">4月</option>
	          <option value="5">5月</option>
	          <option value="6">6月</option>
	          <option value="7">7月</option>
	          <option value="8" selected>8月</option>
	          <option value="9">9月</option>
	          <option value="10">10月</option>
	          <option value="11">11月</option>
	          <option value="12">12月</option>
        </select><select name="begin_day" size="1">        
	          <option value="1">1日</option>
	          <option value="2">2日</option>
	          <option value="3">3日</option>
	          <option value="4">4日</option>
	          <option value="5">5日</option>
	          <option value="6">6日</option>
	          <option value="7">7日</option>
	          <option value="8">8日</option>
	          <option value="9">9日</option>
	          <option value="10">10日</option>
	          <option value="11">11日</option>
	          <option value="12">12日</option>
	          <option value="13">13日</option>
	          <option value="14">14日</option>
	          <option value="15">15日</option>
	          <option value="16">16日</option>
	          <option value="17">17日</option>
	          <option value="18">18日</option>
	          <option value="19">19日</option>
	          <option value="20">20日</option>
	          <option value="21">21日</option>
	          <option value="22">22日</option>
	          <option value="23">23日</option>
	          <option value="24" selected>24日</option>
	          <option value="25">25日</option>
	          <option value="26">26日</option>
	          <option value="27">27日</option>
	          <option value="28">28日</option>
	          <option value="29">29日</option>
	          <option value="30">30日</option>
	          <option value="31">31日</option>
        </select>
          </td>
          <td width="395" valign="middle" align="left" height="100%" rowspan="2"><p><input type="text" name="T1" size="9" value="V998">　<select name=sc onchange="diary_manage.submit();" size="1">         
         
        	<%for(int i=1;i<=store_count;i++){%>
          		<option value="<%=store_res.getCell("stor_id",i)%>"><%=store_res.getCell("stor_id",i) + "-" + store_res.getCell("stor_name",i) %></option>
          	<%}%>
         
            </select>　<input type=submit name="MadeDiary" value="单店查询">　<input type=submit name="MadeDiary" value="区域查询"></p>
          </td>
        </tr>
        <tr>
          <td width="235" valign="middle" align="left" height="50%">　　到<select name="begin_year" size="1"> 
	          <option value="2001" selected>2001年</option>
       </select><select name="begin_month" size="1">        
	          <option value="1">1月</option>
	          <option value="2">2月</option>
	          <option value="3">3月</option>
	          <option value="4">4月</option>
	          <option value="5">5月</option>
	          <option value="6">6月</option>
	          <option value="7">7月</option>
	          <option value="8" selected>8月</option>
	          <option value="9">9月</option>
	          <option value="10">10月</option>
	          <option value="11">11月</option>
	          <option value="12">12月</option>
        </select><select name="begin_day" size="1">        
	          <option value="1">1日</option>
	          <option value="2">2日</option>
	          <option value="3">3日</option>
	          <option value="4">4日</option>
	          <option value="5">5日</option>
	          <option value="6">6日</option>
	          <option value="7">7日</option>
	          <option value="8">8日</option>
	          <option value="9">9日</option>
	          <option value="10">10日</option>
	          <option value="11">11日</option>
	          <option value="12">12日</option>
	          <option value="13">13日</option>
	          <option value="14">14日</option>
	          <option value="15">15日</option>
	          <option value="16">16日</option>
	          <option value="17">17日</option>
	          <option value="18">18日</option>
	          <option value="19">19日</option>
	          <option value="20">20日</option>
	          <option value="21">21日</option>
	          <option value="22">22日</option>
	          <option value="23">23日</option>
	          <option value="24" selected>24日</option>
	          <option value="25">25日</option>
	          <option value="26">26日</option>
	          <option value="27">27日</option>
	          <option value="28">28日</option>
	          <option value="29">29日</option>
	          <option value="30">30日</option>
	          <option value="31">31日</option>
        </select>
          </td>
        </tr>
      </table>
      </td> 
    </tr> 
     
    <tr bgcolor="#ececFF">
      <td width="100%" height="80" valign="middle">    
      <b><font color="#0000FF">按</font><font color="#FF0000">供应商</font></b><font color="#0000FF"><b>查询</b></font>      
      <table border="0" cellpadding="0" cellspacing="0" width="634" class="text">
        <tr>
          <td width="235" valign="middle" align="left" height="50%">日期从<select name="begin_year" size="1"> 
	          <option value="2001" selected>2001年</option>
       </select><select name="begin_month" size="1">        
	          <option value="1">1月</option>
	          <option value="2">2月</option>
	          <option value="3">3月</option>
	          <option value="4">4月</option>
	          <option value="5">5月</option>
	          <option value="6">6月</option>
	          <option value="7">7月</option>
	          <option value="8" selected>8月</option>
	          <option value="9">9月</option>
	          <option value="10">10月</option>
	          <option value="11">11月</option>
	          <option value="12">12月</option>
        </select><select name="begin_day" size="1">        
	          <option value="1">1日</option>
	          <option value="2">2日</option>
	          <option value="3">3日</option>
	          <option value="4">4日</option>
	          <option value="5">5日</option>
	          <option value="6">6日</option>
	          <option value="7">7日</option>
	          <option value="8">8日</option>
	          <option value="9">9日</option>
	          <option value="10">10日</option>
	          <option value="11">11日</option>
	          <option value="12">12日</option>
	          <option value="13">13日</option>
	          <option value="14">14日</option>
	          <option value="15">15日</option>
	          <option value="16">16日</option>
	          <option value="17">17日</option>
	          <option value="18">18日</option>
	          <option value="19">19日</option>
	          <option value="20">20日</option>
	          <option value="21">21日</option>
	          <option value="22">22日</option>
	          <option value="23">23日</option>
	          <option value="24" selected>24日</option>
	          <option value="25">25日</option>
	          <option value="26">26日</option>
	          <option value="27">27日</option> 
	          <option value="28">28日</option>
	          <option value="29">29日</option>
	          <option value="30">30日</option>
	          <option value="31">31日</option>
        </select>
          </td>
          <td width="395" valign="middle" align="left" height="100%" rowspan="2"><p><select name=sc onchange="diary_manage.submit();" size="1">         
         
        	
          	<%for(int i=1;i<=supply_count;i++){%>
          		<option value="<%=supply_res.getCell("supply_id",i)%>"><%=supply_res.getCell("supply_id",i) + "-" + supply_res.getCell("supply_name",i) %></option>
          	<%}%>
         
            </select>　<select name=sc onchange="diary_manage.submit();" size="1">         
         
        	<%for(int i=1;i<=store_count;i++){%>
          		<option value="<%=store_res.getCell("stor_id",i)%>"><%=store_res.getCell("stor_id",i) + "-" + store_res.getCell("stor_name",i) %></option>
          	<%}%>
         
            </select>　<input type=submit name="MadeDiary" value="单店查询">　<input type=submit name="MadeDiary" value="区域查询"></p>
          </td>
        </tr>
        <tr>
          <td width="235" valign="middle" align="left" height="50%">　　到<select name="begin_year" size="1"> 
	          <option value="2001" selected>2001年</option>
       </select><select name="begin_month" size="1">        
	          <option value="1">1月</option>
	          <option value="2">2月</option>
	          <option value="3">3月</option>
	          <option value="4">4月</option>
	          <option value="5">5月</option>
	          <option value="6">6月</option>
	          <option value="7">7月</option>
	          <option value="8" selected>8月</option>
	          <option value="9">9月</option>
	          <option value="10">10月</option>
	          <option value="11">11月</option>
	          <option value="12">12月</option>
        </select><select name="begin_day" size="1">        
	          <option value="1">1日</option>
	          <option value="2">2日</option>
	          <option value="3">3日</option>
	          <option value="4">4日</option>
	          <option value="5">5日</option>
	          <option value="6">6日</option>
	          <option value="7">7日</option>
	          <option value="8">8日</option>
	          <option value="9">9日</option>
	          <option value="10">10日</option>
	          <option value="11">11日</option>
	          <option value="12">12日</option>
	          <option value="13">13日</option>
	          <option value="14">14日</option>
	          <option value="15">15日</option>
	          <option value="16">16日</option>
	          <option value="17">17日</option>
	          <option value="18">18日</option>
	          <option value="19">19日</option>
	          <option value="20">20日</option>
	          <option value="21">21日</option>
	          <option value="22">22日</option>
	          <option value="23">23日</option>
	          <option value="24" selected>24日</option>
	          <option value="25">25日</option>
	          <option value="26">26日</option>
	          <option value="27">27日</option>
	          <option value="28">28日</option>
	          <option value="29">29日</option>
	          <option value="30">30日</option>
	          <option value="31">31日</option>
        </select>
          </td>
        </tr>
      </table>
      </td> 
    </tr> 
     
    <tr bgcolor="#ececFF">
      <td width="100%" height="80" valign="middle">    
      <b><font color="#0000FF">按</font><font color="#FF0000">品牌</font></b><font color="#0000FF"><b>查询</b></font>      
      <table border="0" cellpadding="0" cellspacing="0" width="634" class="text">
        <tr>
          <td width="235" valign="middle" align="left" height="50%">日期从<select name="begin_year" size="1"> 
	          <option value="2001" selected>2001年</option>
       </select><select name="begin_month" size="1">        
	          <option value="1">1月</option>
	          <option value="2">2月</option>
	          <option value="3">3月</option>
	          <option value="4">4月</option>
	          <option value="5">5月</option>
	          <option value="6">6月</option>
	          <option value="7">7月</option>
	          <option value="8" selected>8月</option>
	          <option value="9">9月</option>
	          <option value="10">10月</option>
	          <option value="11">11月</option>
	          <option value="12">12月</option>
        </select><select name="begin_day" size="1">        
	          <option value="1">1日</option>
	          <option value="2">2日</option>
	          <option value="3">3日</option>
	          <option value="4">4日</option>
	          <option value="5">5日</option>
	          <option value="6">6日</option>
	          <option value="7">7日</option>
	          <option value="8">8日</option>
	          <option value="9">9日</option>
	          <option value="10">10日</option>
	          <option value="11">11日</option>
	          <option value="12">12日</option>
	          <option value="13">13日</option>
	          <option value="14">14日</option>
	          <option value="15">15日</option>
	          <option value="16">16日</option>
	          <option value="17">17日</option>
	          <option value="18">18日</option>
	          <option value="19">19日</option>
	          <option value="20">20日</option>
	          <option value="21">21日</option>
	          <option value="22">22日</option>
	          <option value="23">23日</option>
	          <option value="24" selected>24日</option>
	          <option value="25">25日</option>
	          <option value="26">26日</option>
	          <option value="27">27日</option>
	          <option value="28">28日</option>
	          <option value="29">29日</option>
	          <option value="30">30日</option>
	          <option value="31">31日</option>
        </select>
          </td>
          <td width="395" valign="middle" align="left" height="100%" rowspan="2"><p><select name=sc onchange="diary_manage.submit();" size="1">         
         
        	<option value="C001" selected>诺基亚</option> 
         
            </select>　<select name=sc onchange="diary_manage.submit();" size="1">         
         
        	<%for(int i=1;i<=store_count;i++){%>
          		<option value="<%=store_res.getCell("stor_id",i)%>"><%=store_res.getCell("stor_id",i) + "-" + store_res.getCell("stor_name",i) %></option>
          	<%}%>
         
            </select>　<input type=submit name="MadeDiary" value="单店查询">　<input type=submit name="MadeDiary" value="区域查询"></p>
          </td>
        </tr>
        <tr>
          <td width="235" valign="middle" align="left" height="50%">　　到<select name="begin_year" size="1"> 
	          <option value="2001" selected>2001年</option>
       </select><select name="begin_month" size="1">        
	          <option value="1">1月</option>
	          <option value="2">2月</option>
	          <option value="3">3月</option>
	          <option value="4">4月</option>
	          <option value="5">5月</option>
	          <option value="6">6月</option>
	          <option value="7">7月</option>
	          <option value="8" selected>8月</option>
	          <option value="9">9月</option>
	          <option value="10">10月</option>
	          <option value="11">11月</option>
	          <option value="12">12月</option>
        </select><select name="begin_day" size="1">        
	          <option value="1">1日</option>
	          <option value="2">2日</option>
	          <option value="3">3日</option>
	          <option value="4">4日</option>
	          <option value="5">5日</option>
	          <option value="6">6日</option>
	          <option value="7">7日</option>
	          <option value="8">8日</option>
	          <option value="9">9日</option>
	          <option value="10">10日</option>
	          <option value="11">11日</option>
	          <option value="12">12日</option>
	          <option value="13">13日</option>
	          <option value="14">14日</option>
	          <option value="15">15日</option>
	          <option value="16">16日</option>
	          <option value="17">17日</option>
	          <option value="18">18日</option>
	          <option value="19">19日</option>
	          <option value="20">20日</option>
	          <option value="21">21日</option>
	          <option value="22">22日</option>
	          <option value="23">23日</option>
	          <option value="24" selected>24日</option>
	          <option value="25">25日</option>
	          <option value="26">26日</option>
	          <option value="27">27日</option>
	          <option value="28">28日</option>
	          <option value="29">29日</option>
	          <option value="30">30日</option>
	          <option value="31">31日</option>
        </select>
          </td>
        </tr>
      </table>
      </td> 
    </tr> 
     
    <tr bgcolor="#ececFF">
      <td width="100%" height="80" valign="middle">    
      &nbsp; 
      </td> 
    </tr> 
     
    <tr bgcolor="#ececFF">
      <td width="100%" height="80" valign="middle">    
      &nbsp;&nbsp; 
      </td> 
    </tr> 
     
  </table> 
    </td> 
  </tr> 
</table> 
 
</body> 
</html> 
