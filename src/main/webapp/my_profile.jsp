<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>BookHub</title>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<link rel="stylesheet"
	href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
	integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
	crossorigin="anonymous">
	<link rel="stylesheet" type="text/css" href="../css/BookHub/account.css"></link>
</head>
<body>
	<%@include file="navbar.jsp"%>
	<div class="container-fluid accountScreen">
		<div class="title">My Profile</div>
		<table class="table">
				<thead>
					<tr>
						<th>Username</th>
						<th>Password</th>
						<th>Email</th>
					</tr>
				</thead>
				<tbody>
						<tr>
							<td><c:out value="${user.name}" /></td>
							<td><c:out value="${user.password}" /></td>
							<td><c:out value="${user.email}" /></td>
							<td><a href="edit?name=<c:out value='${user.name}'/>">Edit</a>
								&nbsp;&nbsp;&nbsp;&nbsp; <a
								href="delete?name=<c:out value='${user.name}' />">Delete</a></td>
						</tr>
				</tbody>
			</table>
	</div>
	
</body>
</html>