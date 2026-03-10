<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Users</title>
</head>
<body>
	<h2>Users</h2>
	
	<table border="1">
		<tr>
			<th>Name</th>
			<th>Username</th>
			<th>Mail</th>
		</tr>
		
		<s:iterator value="users">
			<tr>
				<td> <s:property value="name"/> </td>
				<td> <s:property value="username"/> </td>
				<td> <s:property value="mail"/> </td>
			</tr>
		</s:iterator>
	</table>
	
	<s:a action="user-form">Create new user</s:a>

</body>
</html>