<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>BookHub</title>
<link rel="stylesheet" href="../css/bootstrap.css"></link>
<link rel="stylesheet" href="../css/BookHub/account.css"></link>
</head>
<body>
	<%@include file="navbar.jsp"%>
	<div class="container-fluid accountScreen">
		<div class="title">Sign Up</div>
		<form>
			<div class="form-group">
				<label for="registerUsername">Username:</label> <input type="text"
					id="registerUsername" size="50" placeholder="Username">
			</div>
			<br>
			<div class="form-group">
				<label for="registerEmail">Email:</label> <input type="email"
					id="registerEmail" size="53" placeholder="Email">
			</div>
			<br>
			<div class="form-group">
				<label for="registerPassword">Password:</label> <input type="password"
					id="registerPassword" size="51" placeholder="Password">
			</div>
			<br>
			<button type="submit" class="btn btn-primary">Sign up</button>
		</form>
		<br> <a href="login.jsp">Already have an account? Login now</a>
	</div>
</body>
</html>