<%@page pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Servlet/JSP Samples</title>
</head>
<body>
<h1>得点管理システム</h1>

<c:if test="${not empty sessionScope.teacher}">
	<p><span>${sessionScope.teacher.name}様</span></p>
    <a href="/sms/auth/Logout.action">ログアウト</a>
</c:if>
<hr>
