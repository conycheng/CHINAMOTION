<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%@page session="true" errorPage="systemError.jsp" %>

<jsp:useBean id="controller" scope="session" class="ui.RequestController" />


<jsp:forward page="<%=controller.getNextPage(pageContext, request)%>"/>