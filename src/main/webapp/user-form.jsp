<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register User</title>
</head>
<body>
	<h1>Save user</h1>
	
	<s:form action="save-user">
		<s:textfield name="name" label="Name"></s:textfield>
		<s:textfield name="username" label="Username"></s:textfield>
		<s:textfield name="mail" label="Mail"></s:textfield>

		<s:submit value="Save"></s:submit>	
	</s:form>

</body>
</html>