<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<title>Reviews</title>
<link rel="stylesheet" type="text/css" href="css/BookHub/reviews.css" />
<link rel="stylesheet" href="css/bootstrap.css">
<link rel="stylesheet" href="https://unpkg.com/swiper@7/swiper-bundle.min.css" />
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
<link rel="stylesheet"
	href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
	integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
	crossorigin="anonymous">

</head>
<body>
	<%@include file="navbar.jsp" %>
	<div>
		<h1 class="header">Reviews</h1>
	</div>
	<section class="reviews" id="reviews">

    <h1 class="heading"> <span>client's reviews:</span> </h1>
    <a href="all_books.jsp" class="btn btn-primary">Buy it now!</a>
    <a href="create_review.jsp" class="btn btn-primary">Review a book!</a>
    <div class="swiper reviews-slider">

        <div class="swiper-wrapper">
			<c:forEach var="Review" items="${listReviews}">
            <div class="swiper-slide box">
                <h3><c:out value="${Review.username}"/></h3>
                <p><c:out value="${Review.reviewTxt}" /></p>
                <p>Rating: <c:out value="${Review.review_rating}"/></p>
                <a href="/BookHub/GetReview/edit?review_id=<c:out value='${Review.review_id}'/>">Edit</a>
								&nbsp;&nbsp;&nbsp;&nbsp; 
				<a href="/BookHub/GetReview/delete?review_id=<c:out value='${Review.review_id}' />">Delete</a>
            </div>
            </c:forEach>
        </div>

    </div>
</section>
</body>
	<script src="https://unpkg.com/swiper@7/swiper-bundle.min.js"></script>
	<script>
	var swiper = new Swiper(".reviews-slider", {
		  spaceBetween: 10,
		  grabCursor:true,
		  loop:true,
		  centeredSlides: true,
		  autoplay: {
		    delay: 9500,
		    disableOnInteraction: false,
		  },
		  breakpoints: {
		    0: {
		      slidesPerView: 1,
		    },
		    768: {
		      slidesPerView: 2,
		    },
		    1024: {
		      slidesPerView: 3,
		    },
		  },
		});
</script>
</html>