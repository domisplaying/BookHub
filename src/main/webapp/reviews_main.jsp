<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Reviews</title>
<link rel="stylesheet" type="text/css" href="css/BookHub/mainReview.css"></link>
<link rel="stylesheet" href="css/bootstrap.css"></link>
<link rel="stylesheet" href="https://unpkg.com/swiper@7/swiper-bundle.min.css" />
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
</head>
<body>
	<%@include file="navbar.jsp" %>
	
		<h1 class="header">Reviews</h1>
	<div class="c">
		<a href="create_review.jsp" class="btn btn-primary">Create Review</a>
	</div>
	<br>
	<div class="book-wrapper" style="text-align: center;display: flex;">



    <div class="card" style="width: 13rem;padding-right: 10px;">
    <h5 class="card-title"><b>A Game of Thrones: Book 1</b></h5>
<img src="https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcTx7GVgbwgyw_ZT48e__QKg0cXi7bpfjiCbVnDf4kkamj27DaJ0ehg7VF_FBc7B7CHBwVyTFrrDmZwpCdzwKanKZWmlEFc68XipRSxvtdPbFoG2j456PQ03Zg&usqp=CAc" alt="...">
	    <div class="card-body">
	<p class="card-text">Action.</p>
	<p class="card-text">Summers span decades. Winter can last a lifetime. And the struggle for the Iron Throne has begun....</p>
	 <p>$12.47</p>
	 <a href="#" class="btn btn-primary">Reviews</a>
    </div>	
    </div>

    <div class="card" style="width: 13rem;">
	<h5 class="card-title"><b>Diary of the Wimpy kid</b></h5>
	<a href="#"><img src="https://m.media-amazon.com/images/I/51+ny7zH1-L._AC_SY580_.jpg" class="card-img-top" alt="..."></a>
	    <div class="card-body">
    <p class="card-text">Children.</p>
    <p class="card-text">It's a new school year, and Greg Heffley finds himself thrust into middle school, where ...</p>
    <p class="card-text">$16</p>
    <a href="reviews.jsp" class="btn btn-primary">Reviews</a>
    </div>
    </div>
    
    <div class="card" style="width: 13rem;">
	<h5 class="card-title"><b>Dee's Big Nuts</b></h5>
	<img src="https://m.media-amazon.com/images/I/41krfxDurQL._SY498_BO1,204,203,200_.jpg" alt="...">
	      <div class="card-body">
	<p class="card-text">Children.</p>
    <p class="card-text">Sit back and enjoy this children's book parody about a squirrel named Dee and his friends love for his big nuts.</p>
    <p class="card-text">$23.45</p>
    <a href="#" class="btn btn-primary">Reviews</a>
    </div>
    </div>
	
	</div>
</body>
</html>