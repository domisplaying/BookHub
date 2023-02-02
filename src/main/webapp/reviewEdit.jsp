<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<title>BookHub</title>
<link rel="stylesheet"
	href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
	integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
	crossorigin="anonymous">
</head>
<body>
	<%@include file="navbar.jsp"%>
	<div class="container col-md-6">
		<br>
		<br>
		<div class="card">
			<div class="card-body">
				<form action="update" method="post">
					<h2>Edit ${Review.username}</h2>
					<fieldset class="form-group">
						<input type="hidden" name="oriName" value="${Review.username}" /> 
						<input type="hidden" name="oriId" value="${Review.review_id}" />
						<label>Username:</label> 
						<input name="adminUpdateUsername" value="${Review.username}" /><br>
					</fieldset>
					<fieldset class="form-group">
						<label>Book: </label> <input name="adminUpdateBook"value="${Review.bookName}" />
					</fieldset>
					<fieldset class="form-group">
						<label>Text: </label> <input name="adminUpdateText"value="${Review.reviewTxt}" />
					</fieldset>
					<fieldset class="form-group">
						<label>Rating: </label> <input name="adminUpdateRating"value="${Review.review_rating}" />
					</fieldset>
					<fieldset class="form-group">
					</fieldset>
					<button type="submit" class="btn btn-success">Update</button>
				</form>
			</div>
		</div>
	</div>
</body>
</html>