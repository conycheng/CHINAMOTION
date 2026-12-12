<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>
<%
 if (!LoginCheck.isTruely(request,response))  return;
%>
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();
	
	if ("POST".equals(request.getMethod())){	
		if (St_ReviewPage.equals("060150.jsp")) {
      		String ST_SALE_PLAN_SN=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_SN"));                 //计划编号
      		String ST_SALE_PLAN_NAME=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_NAME"));         //计划名称
          String ST_ALL_DIAN_MIAN=(String)charType.UnicodeToGB(request.getParameter("ALL_DIAN_MIAN"));               //所有店面
          String ST_choosedm=(String)charType.UnicodeToGB(request.getParameter("choosedm"));         								//店面选择
          String ST_ALL_PIN_LEI=(String)charType.UnicodeToGB(request.getParameter("ALL_PIN_LEI"));         //所有品类
          String ST_choosepl=(String)charType.UnicodeToGB(request.getParameter("choosepl"));         //品类选择
          String ST_ALL_ROLE=(String)charType.UnicodeToGB(request.getParameter("ALL_ROLE"));         //所有角色
          String ST_choosejs=(String)charType.UnicodeToGB(request.getParameter("choosejs"));         //角色选择
          String ST_SALE_PLAN_UNITPRICE=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_UNITPRICE"));         //售价
          String ST_SALE_PLAN_START_DATE=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_START_DATE"));         //开始时间
          String ST_SALE_PLAN_LOW_PRICE=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_LOW_PRICE"));         //最低下限
          String ST_SALE_PLAN_END_DATE=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_END_DATE"));         //结束时间
          String ST_SALE_PLAN_HIGH_PRICE=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_HIGH_PRICE"));         //最高上限
          String ST_SALE_PLAN_DESC=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_DESC"));         //备注      
          String ST_JIE_SUAN_JIA=(String)charType.UnicodeToGB(request.getParameter("JIE_SUAN_JIA"));         //结算价
          String ST_SALE_PLAN_DISCOUNT_MONEY=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_DISCOUNT_MONEY"));         //折扣
          String ST_SALE_PLAN_DISCOUNT_RATE=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_DISCOUNT_RATE"));         //折扣率
          String ST_ZUI_DI_ZHE_KOU=(String)charType.UnicodeToGB(request.getParameter("ZUI_DI_ZHE_KOU"));         //最高折扣

					if (ST_SALE_PLAN_SN==null ) {                ST_SALE_PLAN_SN=new String(""); } 
					if (ST_SALE_PLAN_NAME==null ) {              ST_SALE_PLAN_NAME=new String(""); }
					if (ST_ALL_DIAN_MIAN==null ) {               ST_ALL_DIAN_MIAN=new String(""); }
					if (ST_choosedm==null ) {                    ST_choosedm=new String(""); }
					if (ST_ALL_PIN_LEI==null ) {                 ST_ALL_PIN_LEI=new String(""); }
					if (ST_choosepl==null ) {                    ST_choosepl=new String(""); }
					if (ST_ALL_ROLE==null ) {                    ST_ALL_ROLE=new String(""); }
					if (ST_choosejs==null ) {                    ST_choosejs=new String(""); }
					if (ST_SALE_PLAN_UNITPRICE==null ) {         ST_SALE_PLAN_UNITPRICE=new String(""); }
					if (ST_SALE_PLAN_START_DATE==null ) {        ST_SALE_PLAN_START_DATE=new String(""); }
					if (ST_SALE_PLAN_LOW_PRICE==null ) {         ST_SALE_PLAN_LOW_PRICE=new String(""); }
					if (ST_SALE_PLAN_END_DATE==null ) {          ST_SALE_PLAN_END_DATE=new String(""); }
					if (ST_SALE_PLAN_HIGH_PRICE==null ) {        ST_SALE_PLAN_HIGH_PRICE=new String(""); }
					if (ST_SALE_PLAN_DESC==null ) {              ST_SALE_PLAN_DESC=new String(""); }
					if (ST_JIE_SUAN_JIA==null ) {                ST_JIE_SUAN_JIA=new String(""); }
					if (ST_SALE_PLAN_DISCOUNT_MONEY==null ) {    ST_SALE_PLAN_DISCOUNT_MONEY=new String(""); }
					if (ST_SALE_PLAN_DISCOUNT_RATE==null ) {     ST_SALE_PLAN_DISCOUNT_RATE=new String(""); }
					if (ST_ZUI_DI_ZHE_KOU==null ) {              ST_ZUI_DI_ZHE_KOU=new String(""); }
      
      		Vector Vector_temp=new Vector();
      		Vector_temp.add((String)ST_SALE_PLAN_SN);
      		Vector_temp.add((String)ST_SALE_PLAN_NAME);
      		Vector_temp.add((String)ST_ALL_DIAN_MIAN);
      		Vector_temp.add((String)ST_choosedm);
      		Vector_temp.add((String)ST_ALL_PIN_LEI);
      		Vector_temp.add((String)ST_choosepl);
      		Vector_temp.add((String)ST_ALL_ROLE);
      		Vector_temp.add((String)ST_choosejs);
      		Vector_temp.add((String)ST_SALE_PLAN_UNITPRICE);
      		Vector_temp.add((String)ST_SALE_PLAN_START_DATE);
      		Vector_temp.add((String)ST_SALE_PLAN_LOW_PRICE);
      		Vector_temp.add((String)ST_SALE_PLAN_END_DATE);
      		Vector_temp.add((String)ST_SALE_PLAN_HIGH_PRICE);
      		Vector_temp.add((String)ST_SALE_PLAN_DESC);
      		Vector_temp.add((String)ST_JIE_SUAN_JIA);
      		Vector_temp.add((String)ST_SALE_PLAN_DISCOUNT_MONEY);
      		Vector_temp.add((String)ST_SALE_PLAN_DISCOUNT_RATE);
      		Vector_temp.add((String)ST_ZUI_DI_ZHE_KOU);
      
      		session.setAttribute("overall",Vector_temp);		
		}
	}
%>	

<%
Vector Vector_overall=(Vector)session.getAttribute("overall");
int i=0;
int i_Head_Value_Length=18;//i_Head_Value_Length的初试化数值要各个人自己设定
if (Vector_overall==null){
	Vector_overall=new Vector();
	for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");//确保不空,页面调用Vector的数据不会错!
}   
i=0;
%>
<html>
<head>
<title>计划管理</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="../../../zth3.js"></script>
<%
	AprilDisplay AprilDisplay_06015010 = new AprilDisplay();
	AprilDisplay_06015010.Show_fNextPrevBackHref(response, out);
%>

<script language="javascript">
function href()
{
//window.location.href="060150.jsp"
form1.action="060150.jsp";
form1.submit();
}
</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue">销售计划管理<br>

      <form method="post" action="" name="form1">

        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td class="pt9">&nbsp;</td>
          </tr>
        </table>

      <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" bordercolor="#CCCCCC">
          <tr> 
            <td class="pt9" bgcolor="#003399"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" width="70" align="right">销售计划:</td>
                  <td class="pt9" width="190"><%=(String)Vector_overall.elementAt(i++)%> </td>
                  <td class="pt9" width="70">计划名称:</td>
                  <td class="pt9" width="190"><%=(String)Vector_overall.elementAt(i++)%> </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" height="14">所有店面:</td>
                  <td class="pt9" height="14"><%=(String)Vector_overall.elementAt(i++)%></td>
                  <td class="pt9" height="14">店面选择:</td>
                  <td class="pt9" height="14"><%=(String)Vector_overall.elementAt(i++)%> </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" height="26">所有品类:</td>
                  <td class="pt9" height="26"><%=(String)Vector_overall.elementAt(i++)%> </td>
                  <td class="pt9" height="26">品类选择:</td>
                  <td class="pt9" height="26"><%=(String)Vector_overall.elementAt(i++)%> </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">所有角色:</td>
                  <td class="pt9"><%=(String)Vector_overall.elementAt(i++)%> </td>
                  <td class="pt9">角色选择:</td>
                  <td class="pt9"><%=(String)Vector_overall.elementAt(i++)%> </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">售价:</td>
                  <td class="pt9"><%=(String)Vector_overall.elementAt(i++)%> </td>
                  <td class="pt9">开始时间:</td>
                  <td class="pt9"><%=(String)Vector_overall.elementAt(i++)%> </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">最低下限:</td>
                  <td class="pt9"><%=(String)Vector_overall.elementAt(i++)%> </td>
                  <td class="pt9">结束时间:</td>
                  <td class="pt9"><%=(String)Vector_overall.elementAt(i++)%></td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">最高上限:</td>
                  <td class="pt9"><%=(String)Vector_overall.elementAt(i++)%> </td>
                  <td class="pt9" rowspan="5">备注:</td>
                  <td class="pt9" rowspan="5"><%=(String)Vector_overall.elementAt(i++)%> </td>
                </tr>
                <tr bgcolor="#FFFFFF">
                  <td class="pt9" align="right">结算价:</td>
                  <td class="pt9"><%=(String)Vector_overall.elementAt(i++)%> </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">折扣金额:</td>
                  <td class="pt9"><%=(String)Vector_overall.elementAt(i++)%></td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">折扣率:</td>
                  <td class="pt9"><%=(String)Vector_overall.elementAt(i++)%> </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">最高折扣:</td>
                  <td class="pt9"><%=(String)Vector_overall.elementAt(i++)%></td>
                </tr>
              </table>
            </td>
          </tr>
        </table>

      <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" onClick=fNextStep("06015010_bridge.jsp") class="pt11">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11"  onClick=back("060150.jsp")>
  				<input type="hidden" name="Hidden_Check" value="">
  				<input type="hidden" name="Hidden_Button" value="">                      
            </td>
          </tr>
        </table>
      </form>
    </td>
  </tr>
</table>

</body>
</html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
