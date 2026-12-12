<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：		格式：有关如何做前端的实例
Designed：		深圳润迅信息技术有限公司eBMS项目组
Parameter：	   无
Author：			刘文锋
Updated：		
Date：				2001-3-20
Remark:			第一阶段注意套用格式,并把页面调通,有一些需要各个人自己去修改,在第二阶段需要各
						个人自己添加XML的DTD文档资料和一些SERVLET文件,在第三阶段需要各个人与EJB联调
-->

<%@ page contentType="text/html;charset=gb2312" %>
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
%>

<%	
	if ("POST".equals(request.getMethod())){	
		if (St_ReviewPage.equals("0101.jsp")) {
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
	//分段编码长度限制
	int i_EveryUnitCount[] =	{
					3,
					3,
					3,
					3,
					3,
					0,
					0
					};
	int i_count=0;  //编码总长度
	int i;				

	int k;
	String ST_Temp2="";
	String[][] ST_ArrayValues=new String[1][1];
	String[] ST_Value=new String[1];
	boolean b_error=false;			

	for (i=0;i<i_EveryUnitCount.length;i++) i_count+=i_EveryUnitCount[i];	
	ST_Value=new String[i_EveryUnitCount.length];		
	for (i=0;i<ST_Value.length;i++)	ST_Value[i]="";	
%>

<%
	if (St_ReviewPage.equals("060101.jsp")){
	   ////System.out.println("060101.jsp");
		ST_Temp2=(String)request.getParameter("Hidden_Check");
		////System.out.println(ST_Temp2);
		ST_ArrayValues=(String[][])session.getAttribute("cm.ebms.cmc.lwf.TmpValues");
		if (ST_ArrayValues==null) {//新增第一次可能是空指针
		   ////System.out.println("ST_ArrayValues==null");
			ST_ArrayValues=new String[1][1];
			i=0;
			ST_ArrayValues[i][0]="";
			ST_Temp2="";
			}
		else{
			i=Integer.valueOf(ST_Temp2).intValue();
			////System.out.println("ST_ArrayValues!=null");
			////System.out.println(ST_Temp2);
			////System.out.println("i=");
			////System.out.println(i);
			if (i>=ST_ArrayValues.length) {//新增操作时新的位置
			    ////System.out.println("i>=ST_ArrayValues.length");
			    ////System.out.println(ST_ArrayValues.length);
				String[][] ST_ArrayValues2=new String[ST_ArrayValues.length+1][ST_ArrayValues[0].length];
				for (i=0;i<ST_ArrayValues.length;i++)	ST_ArrayValues2[i]=ST_ArrayValues[i];
				for (i=i;i<ST_ArrayValues2.length;i++){
					for (k=0;k<ST_ArrayValues2[i].length;k++) ST_ArrayValues2[i][k]="";
					}
				ST_ArrayValues=ST_ArrayValues2;
				i=Integer.valueOf(ST_Temp2).intValue();
				}
			ST_Temp2=ST_ArrayValues[i][0].trim();
			////System.out.println(ST_ArrayValues[i][0]);
			////System.out.println("ST_Temp2=ST_ArrayValues[i][0].trim();");
			////System.out.println(ST_Temp2);
			}
			session.setAttribute("cm.ebms.cmc.lwf.CheckValues",(String)request.getParameter("Hidden_Check"));
			////System.out.println("cm.ebms.cmc.lwf.CheckValues");
			////System.out.println((String)request.getParameter("Hidden_Check"));
		}
	if (St_ReviewPage.equals("06011301.jsp")){
		ST_Temp2=(String)request.getParameter("Hidden_Value");
		////System.out.println("Hidden_Value");
		////System.out.println(ST_Temp2);
		}
	if (ST_Temp2.length()>0){
	   ////System.out.println("ST_Temp2.length()>0");
		//if (ST_Temp2.length()!=i_count) b_error=true;
		//it will be never happen since it is always false
		if (!b_error){
		   ////System.out.println("!b_error");
			k=0;
			for (i=0;i<ST_Value.length;i++)	{
			   if (k<ST_Temp2.length()) {
					ST_Value[i]=ST_Temp2.substring(k,k+i_EveryUnitCount[i]);
				} else {
					ST_Value[i]=new String("");
				}	
				k+=i_EveryUnitCount[i];
				}
			}
		}
%>

<%
String ST_choosepl = new String("");
String ST_maduan  = new String("");
String ST_len3 = new String("   ");
String ST_len15 = new String("               ");
if (St_ReviewPage.equals("0101.jsp")) {
    ST_choosepl = (String)request.getParameter("choosepl");	 
}
if (St_ReviewPage.equals("06011301.jsp")) {
    ST_choosepl = (String)session.getAttribute("lwf_choosepl");
}

if (St_ReviewPage.equals("060101.jsp")) {
   for (i=0;i<ST_Value.length;i++)	{ 
		ST_choosepl = ST_choosepl.concat(ST_Value[i]) ;
	}
}

if (ST_choosepl==null) {
	ST_choosepl = "";
}
if (ST_choosepl.equals(ST_len15)) {
	ST_choosepl = "";
}
int ibegin=0, iend=0, ilen=0;
ilen=ST_choosepl.length();
%>
	
<html>

<head>

<title>商品打包</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="../../../zth2.js"></script>
<%
	AprilDisplay AprilDisplay_020713 = new AprilDisplay();
	AprilDisplay_020713.Show_fNextPrevBackHref(response, out);
%>

<script language="javascript">
function chk_validmd() {
	var md_value;
	<%	
	for (i=0;i<i_EveryUnitCount.length;i++){
	%>
			md_value=form1.maduan<%=i%>.value;
			if (md_value.length!=0 ) {
				if (!CmcIsLetter(md_value)) {
					 form1.maduan<%=i%>.focus();
				 	 return false;
				}	
			}
	<%
	}
	%>
	return true;
}	
function chk_maduan() {
	var element_value;
	var hidden_value="";
	var count=0;
	var m1="";
	var m2="";
    document.form1.Hidden_Model.value = hidden_value;
	<%	
	for (i=0;i<i_EveryUnitCount.length;i++){
	%>
	//JS..........
		element_value=form1.maduan<%=i%>.value;
		if  (element_value.length==0) {
				<%
					for (int i_Conuts=0;i_Conuts<i_EveryUnitCount[i];i_Conuts++){
				%>
					hidden_value+=" ";
				<%
					}
				%>		
		} else {
				hidden_value+=element_value;
		}		
		count+=element_value.length;
		if (element_value.length!=0) {
			if (element_value.length!=<%=i_EveryUnitCount[i]%>)	{
				alert("码段<%=i+1%>应该输入<%=i_EveryUnitCount[i]%>位编码!");
				form1.maduan<%=i%>.focus();
				return false;
			}		
		}
		m1=form1.maduan<%=i%>.value;
		<%	int ii=i+1; %>
		<% if(ii==i_EveryUnitCount.length) {	%>
				m2=form1.maduan<%=i%>.value;
		<%} else{%>		
				m2=form1.maduan<%=ii%>.value;
		<% } %>
	//JS..........
	<%
		}
		i=0;
	%>
   document.form1.Hidden_Model.value = hidden_value;
   document.form1.Hidden_Check.value=hidden_value;
	return true;
}

function href()
{
//window.location.href="0101.jsp"
//window.returnValue="No selection"
//window.close()
	if ( chk_maduan() ) {
		form1.action="0101.jsp";
		form1.submit();
	}	
}

function ftijiao() {
	if (!chk_validmd()) { return; }
	if ( chk_maduan() ) {
		form1.action="06011301.jsp";
		form1.submit();
	}	

}

</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center"> 

    <td><span class="pt11blue">品 类 选 择</span><br>

      <form method="post" action="020114.jsp" name="form1">
        <br>
        <table width="374" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt11" width="39">序列</td>
            <td class="pt11" width="130">商品编码位段名称</td>
            <td class="pt11" width="80">代码</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">1</td>
            <td class="pt9">码段1</td>
            <td class="pt9" align="center"> 
            <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			iend = ibegin +  i_EveryUnitCount[0];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>                        
              <input type="text" name="maduan0" class="pt9" size="6" onfocus="next(this)" value="<%=ST_maduan%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">2</td>
            <td class="pt9">码段2</td>
            <td class="pt9" align="center"> 
            <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			for(i=0; i<1;i++) { ibegin =  ibegin + i_EveryUnitCount[i]; }
            			iend = ibegin +  i_EveryUnitCount[1];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>                        
              <input type="text" name="maduan1" class="pt9" size="6" onfocus="next(this)" value="<%=ST_maduan%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">3</td>
            <td class="pt9">码段3</td>
            <td class="pt9" align="center"> 
            <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			for(i=0; i<2;i++) { ibegin =  ibegin + i_EveryUnitCount[i]; }
            			iend = ibegin +  i_EveryUnitCount[2];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>                        
              <input type="text" name="maduan2" class="pt9" size="6" onfocus="next(this)" value="<%=ST_maduan%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">4</td>
            <td class="pt9">码段4</td>
            <td class="pt9" align="center"> 
            <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			for(i=0; i<3;i++) { ibegin =  ibegin + i_EveryUnitCount[i]; }
            			iend = ibegin +  i_EveryUnitCount[3];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>                        
              <input type="text" name="maduan3" class="pt9" size="6" onfocus="next(this)" value="<%=ST_maduan%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">5</td>
            <td class="pt9">码段5</td>
            <td class="pt9" align="center"> 
            <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			for(i=0; i<4;i++) { ibegin =  ibegin + i_EveryUnitCount[i]; }
            			iend = ibegin +  i_EveryUnitCount[4];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>                        
              <input type="text" name="maduan4" class="pt9" size="6" onfocus="next(this)" value="<%=ST_maduan%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">6</td>
            <td class="pt9">码段6</td>
            <td class="pt9" align="center"> 
            <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			for(i=0; i<5;i++) { ibegin =  ibegin + i_EveryUnitCount[i]; }
            			iend = ibegin +  i_EveryUnitCount[5];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>                        
              <input type="text" name="maduan5" class="pt9" size="6" onfocus="next(this)" value="<%=ST_maduan%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">7</td>
            <td class="pt9">码段7</td>
            <td class="pt9" align="center"> 
            <%
            		if (ST_choosepl!="") {
            		    ibegin = 0;
            			for(i=0; i<6;i++) { ibegin =  ibegin + i_EveryUnitCount[i]; }
            			iend = ibegin +  i_EveryUnitCount[6];
            			if (ilen >= iend ) {
            				ST_maduan = ST_choosepl.substring(ibegin, iend);
            			} else {
            			   if (ibegin > ilen) {
            			      ST_maduan = "";
            			   } else {
            			   		ST_maduan = ST_choosepl.substring(ibegin, ilen);
            			   }		
            			}	
            		}
            		if (ST_maduan.equals(ST_len3)) { ST_maduan = ""; }
            %>                        
              <input type="text" name="maduan6" class="pt9" size="6" onfocus="next(this)" value="<%=ST_maduan%>">
            </td>
          </tr>
        </table>
        <br>

        <table border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 

            <td class="pt11"> 
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt11" onClick=ftijiao()>
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick=back("060101.jsp")>
  				<input type="hidden" name="Hidden_Check" value="">
  				<input type="hidden" name="Hidden_Button" value="">               
  				<input type="hidden" name="Hidden_Model" value="">                             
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
