 <%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>BookHub</title>
<link rel="stylesheet" href="css/bootstrap.css"></link>
<link rel="stylesheet" type="text/css" href="css/BookHub/createReview.css"></link>
<link rel="stylesheet" type="text/css" href="css/BookHub/account.css"></link>
</head>
<body>
	<%@include file="navbar.jsp"%>
	<div class="container-fluid accountScreen">
		<div class="title">Review a book:</div>
		<form action="ReviewServlet" method="post">
		<div class="form-group">
				<label for="userName"> User name:</label> <input type="text"
					id="userName" size="50" placeholder="User Name" name="userName">
			</div>
			<div class="form-group">
				<label for="bookName">Book Name:</label> <input type="text"
					id="bookName" size="50" placeholder="Book Name" name="bookName">
			</div>
			<br>
			<div class="form-group">
				<label for="reviewText">Review:</label> <input type="text"
					id="reviewTxt" size="50" placeholder="Review" name="reviewTxt">
			</div>
			<div class="form-group">
				<label for="reviewRating">Rating:</label> <input type="number"
					id="reviewRating" size="50" placeholder="Rating" name="reviewRating">
			</div>
			<br>
			<button id="createReview" type="submit" class="btn btn-primary" value="Call Servlet">Post</button>
		</form>
	</div>
</body>
<script>
document.addEventListener('DOMContentLoaded', function(){
    (function(){
        let sr = document.querySelectorAll('.my-star');
        let i = 0;
        while (i < sr.length){
            sr[i].addEventListener('click', function(){
                let cs = parseInt(this.getAttribute("data-star"));
                document.querySelector('#output').value = cs;
                let pre = cs;
                while(1 <= pre){
                    if(!document.querySelector('.star-'+pre).classList.contains('is-active')){
                        document.querySelector('.star-'+pre).classList.add('is-active');
                    }
                    --pre;
                }
                let succ = cs+1;
                while(5 >= succ){
                    if(document.querySelector('.star-'+succ).classList.contains('is-active')){
                        document.querySelector('.star-'+succ).classList.remove('is-active');
                    }
                    ++succ;
                }
            })
            i++;
        }
    })();
})
</script>
</html>