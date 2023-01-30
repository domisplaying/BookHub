<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>BookHub</title>
<link rel="stylesheet" href="css/bootstrap.css"></link>
<link rel="stylesheet" type="text/css" href="css/BookHub/account.css"></link>
</head>
<body>
	<%@include file="navbar.jsp"%>
	<div class="container-fluid accountScreen">
		<div class="title">Login</div>
		<form action="LoginServlet" method="post">
			<div class="form-group">
				<label for="loginUsername">Username:</label> <input
					type="text" id="loginUsername" size="50", name="loginUsername"
					 placeholder="Username">
			</div><br>
			<div class="form-group">
				<label for="loginPassword">Password:</label> <input
					type="password" id="loginPassword" size="51", name="loginPassword"
					placeholder="Password">
			</div><br>
			<button id="loginButton" type="submit" class="btn btn-primary" value="Call Servlet">Login</button>
		</form><br>
		<a href="sign_up.jsp">Don't have an account? Sign up now</a>	
	</div>
</body>
</html>