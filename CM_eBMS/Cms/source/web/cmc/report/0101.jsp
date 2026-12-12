<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %><%@page import="cm.*"%>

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

<title>库存查询报表</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="../../../ebms.css">

</head>



<body>

		<table width=520  border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" align="center">

			<tr align=center><td><b class="pt11"><font color="#0000FF">库存查询条件</font></b> </td></tr>

		</table>

		

		<form name="form1" method="post" action="010101.jsp">

			<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099"  align="center">

			  <tr  height="30">

			  	

      <td width=50%  bgcolor="#F5E8FD" class="pt11"  align="center" colspan=2>库存汇总报表</td>

				</tr>				

			  <tr  height="30"> 

		      <td width=50%  bgcolor="#FFFFFF" class="pt11"  align="left" colspan=2>

		      	营业点类型：

		      	<select name="stock" class="pt9">

							<option value="C">仓库</option>

							<option value="Z">自营点</option>

							<option value="P">批发点</option>

							<option value="T">专柜</option>

							<option value="D">代销点</option>

						</select>						

						品类类型

		      	<select name="model" class="pt9">
		      		<option value="MBL">移动电话</option>
							<option value="DMV">移动卡（入网卡，SIM卡，充值卡）</option>
							<option value="CAR">普通卡类</option>
							<option value="CHG">充电器</option>
							<option value="MBT">手机电池</option>
							<option value="MPJ">手机小配件</option>
							<option value="MWX">手机维修配件</option>
							<option value="TPJ">普通电池</option>
							<option value="WEB">上网卡</option>
							<option value="BPG">BP机裸机</option>
							<option value="BPJ">BP机配件</option>
							<option value="COM">电脑</option>
							<option value="MBT">手机电池</option>
							<option value="PDA">商务通/掌上电脑</option>
							<option value="MDL">展示品</option>
							<option value="TCM">其他通信产品</option>
							<option value="OTH">其他类产品</option>
						</select>			

						<input type="submit" name="b_query" value="生成报表" class="pt11"  >			

		      </td>

			  </tr>

			</table>

		</form>

		

		<br>

		<form name="form2" method="post" action="010102.jsp">

			<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099"  align="center">

			  <tr  height="30">

			  	

      <td width=50%  bgcolor="#F5E8FD" class="pt11"  align="center" colspan=2>单店库存查询报表</td>

				</tr>				

			  <tr  height="30"> 

		      <td width=50%  bgcolor="#FFFFFF" class="pt11"  align="left" colspan=2>

		      	营业点代码：

						<!--<input type="text" name="stock" size=10>-->

						<select name="stock">

							<%for(int i=1;i<=store_count;i++){%>

          		<option value="<%=store_res.getCell("stor_id",i)%>"><%=store_res.getCell("stor_id",i) + "-" + store_res.getCell("stor_name",i) %></option>

          	<%}%>

						</select>

						<input type="submit" name="b_query" value="生成报表" class="pt11"  >			

		      </td>

			  </tr>				

			</table>

		</form>

		

		<br>

		<form name="form3" method="post" action="010103.jsp">

			<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099"  align="center">

			  <tr  height="30">

			  	

      <td width=50%  bgcolor="#F5E8FD" class="pt11"  align="center" colspan=2>供应商库存查询报表</td>

				</tr>				

			  <tr  height="30"> 

		      <td width=50%  bgcolor="#FFFFFF" class="pt11"  align="left" colspan=2>

		      	供应商代码：

						<!--<input type="text" name="supply" size=10>-->

						<select name="supply">

							<%for(int i=1;i<=supply_count;i++){%>

          		<option value="<%=supply_res.getCell("supply_id",i)%>"><%=supply_res.getCell("supply_id",i) + "-" + supply_res.getCell("supply_name",i) %></option>

          	<%}%>

						</select>

		      	营业点类型：

		      	<select name="stock" class="pt9">
							<option value="C">仓库</option>
							<option value="Z">自营点</option>
							<option value="0">所有仓库及自营点</option>
							<option value="P">批发点</option>
							<option value="T">专柜</option>
							<option value="D">代销点</option>
						</select>

						<input type="submit" name="b_query" value="生成报表" class="pt11"  >			

		      </td>

			  </tr>				

			</table>

		</form>

		<br>

		<form name="form3" method="post" action="010104.jsp">
			<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099"  align="center">
			  <tr  height="30">
      <td width=50%  bgcolor="#F5E8FD" class="pt11"  align="center" colspan=2>商品库存结构报表</td>
				</tr>				
			  <tr  height="30"> 
		      <td width=50%  bgcolor="#FFFFFF" class="pt11"  align="left" colspan=2>
		      	仓库类型：
		      	<select name="stock" class="pt9">
							<option value="0">所有营业点</option>
							<option value="C">仓库</option>
							<option value="Z">自营点</option>
							<option value="P">批发点</option>
							<option value="T">专柜</option>
							<option value="D">代销点</option>
						</select>
		      	商品类型：
		      	<select name="model" class="pt9">
							<option value="0">全部商品</option>
							<option value="MBL">移动电话</option>
							<option value="DMV">移动卡（入网卡，SIM卡，充值卡）</option>
							<option value="CAR">普通卡类</option>
							<option value="CHG">充电器</option>
							<option value="MBT">手机电池</option>
							<option value="MPJ">手机小配件</option>
							<option value="MWX">手机维修配件</option>
							<option value="TPJ">普通电池</option>
							<option value="WEB">上网卡</option>
							<option value="BPG">BP机裸机</option>
							<option value="BPJ">BP机配件</option>
							<option value="COM">电脑</option>
							<option value="MBT">手机电池</option>
							<option value="PDA">商务通/掌上电脑</option>
							<option value="MDL">展示品</option>
							<option value="TCM">其他通信产品</option>
							<option value="OTH">其他类产品</option>
						</select>
						品牌
						<select name="brand" class="pt9">
								<option value="0">全部品牌</option>
								<option value="A00">爱立信  </option> 					
								<option value="B00">波导    </option> 					
								<option value="BS0">博世    </option> 					
								<option value="C00">三星    </option> 					
								<option value="CM0">润迅    </option> 					
								<option value="CT0">协通    </option> 					
								<option value="D00">东信    </option> 					
								<option value="DN0">DNET    </option> 					
								<option value="DS0">德赛    </option> 					
								<option value="E00">NEC     </option> 					
								<option value="F00">熊猫    </option> 					
								<option value="FS0">福声    </option> 					
								<option value="GP0">超霸    </option> 					
								<option value="GV0">GVC     </option> 					
								<option value="H00">厦新    </option> 					
								<option value="J00">科健    </option> 					
								<option value="JC0">京瓷    </option> 					
								<option value="JL0">经理人  </option> 					
								<option value="K00">康佳    </option> 					
								<option value="L00">松下    </option> 					
								<option value="LT0">中联通  </option> 					
								<option value="LX0">联想    </option> 					
								<option value="M00">摩托罗拉</option> 					
								<option value="N00">诺基亚  </option> 					
								<option value="OT0">阿尔卡特</option> 					
								<option value="P00">飞利浦  </option> 					
								<option value="PK0">皮尔卡丹</option> 					
								<option value="S00">西门子  </option> 					
								<option value="SL0">三菱    </option> 					
								<option value="SW0">商务通  </option> 					
								<option value="TCL">TCL     </option> 					
								<option value="TD0">铁达信  </option> 					
								<option value="TS0">天时达  </option> 					
								<option value="WB0">巨无霸  </option> 					
								<option value="X00">中兴    </option> 					
								<option value="Y00">索尼    </option> 					
								<option value="YT0">中移通  </option> 					
								<option value="T00">公话公司</option> 					
								<option value="TC0">腾讯    </option> 					
								<option value="NY0">诺亚舟  </option> 					
						</select>
						<input type="submit" name="b_query" value="生成报表" class="pt11"  >
		      </td>
			  </tr>
			</table>
		</form> 
		        
		<br>    
		        
		<form name="form3" method="post" action="010105.jsp">
			<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099"  align="center">
			  <tr  height="30">
      <td width=50%  bgcolor="#F5E8FD" class="pt11"  align="center" colspan=2>供应商商品库存结构明细报表</td>
				</tr>				
			  <tr  height="30"> 
		      <td width=50%  bgcolor="#FFFFFF" class="pt11"  align="left" colspan=2>
		      	供应商：
						<select name="supply">
							<%for(int i=1;i<=supply_count;i++){%>
          		<option value="<%=supply_res.getCell("supply_id",i)%>"><%=supply_res.getCell("supply_id",i) + "-" + supply_res.getCell("supply_name",i) %></option>
          	<%}%>
						</select><br>
						商品名称：<input type="text" name="model" size=15>
						<input type="submit" name="b_query" value="生成报表" class="pt11"  >
		      </td>
			  </tr>
			</table>
		</form>

		<br>
		
		<form name="form3" method="post" action="010199.jsp">
					<input type="submit" name="b_query" value="测试" class="pt11"  >
		</form>

		

</body>

</html>