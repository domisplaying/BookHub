<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Reviews</title>
<link rel="stylesheet" type="text/css" href="css/BookHub/reviews.css" />
<link rel="stylesheet" href="css/bootstrap.css">
<link rel="stylesheet" href="https://unpkg.com/swiper@7/swiper-bundle.min.css" />
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
</head>
<body>
	<%@include file="navbar.jsp" %>
	<div>
		<h1 class="header">Reviews for Diary of a wimpy kid</h1>
	</div>
	<section class="reviews" id="reviews">

    <h1 class="heading"> <span>client's reviews</span> </h1>
    <a href="all_books.jsp" class="btn btn-primary">Buy it now!</a>
    <a href="create_review.jsp" class="btn btn-primary">Review this book!</a>
    <div class="swiper reviews-slider">

        <div class="swiper-wrapper">

            <div class="swiper-slide box">
                <img src="https://i.pinimg.com/736x/f1/5f/e4/f15fe4ad332733a773d8803da24a5a42.jpg" alt="">
                <h3>Haharith</h3>
                <p>I love this book highly recommended 10/10 changed my life after reading. I cant believe what it has taught me and i will carry it to my grave</p>
                <div class="stars">
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star-half-alt"></i>
                </div>
            </div>

            <div class="swiper-slide box">
                <img src="https://i.pinimg.com/originals/10/91/94/1091948c6b80b65b9eef8c163f0ae42a.jpg" alt="">
                <h3>Iman</h3>
                <p>I love this book highly recommended 10/10 changed my life after reading. I cant believe what it has taught me and i will carry it to my grave</p>
                <div class="stars">
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star-half-alt"></i>
                </div>
            </div>

            <div class="swiper-slide box">
                <img src="http://pm1.narvii.com/7599/2d8af2018a89aecd4b4ba2fb3957fe1c1041a8b0r1-640-640v2_uhq.jpg" alt="">
                <h3>Dominic</h3>
                <p>I love this book highly recommended 10/10 changed my life after reading. I cant believe what it has taught me and i will carry it to my grave</p>
                <div class="stars">
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star-half-alt"></i>
                </div>
            </div>
            <div class="swiper-slide box">
                <img src="https://thypix.com/wp-content/uploads/2021/10/anime-avatar-profile-picture-thypix-73-700x700.jpg" alt="">
                <h3>Lil Dil</h3>
                <p>I love this book highly recommended 10/10 changed my life after reading. I cant believe what it has taught me and i will carry it to my grave</p>
                <div class="stars">
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star-half-alt"></i>
                </div>
            </div>

            <div class="swiper-slide box">
                <img src="https://thypix.com/wp-content/uploads/2021/10/anime-avatar-profile-picture-thypix-91-700x700.jpg" alt="">
                <h3>Dan-yell</h3>
                <p>I love this book highly recommended 10/10 changed my life after reading. I cant believe what it has taught me and i will carry it to my grave</p>
                <div class="stars">
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star-half-alt"></i>
                </div>
            </div>

            <div class="swiper-slide box">
                <img src="https://images.hitpaw.com/topics/video-tips/cute-anime-1.jpg" alt="">
                <h3>Isack</h3>
                <p>I love this book highly recommended 10/10 changed my life after reading. I cant believe what it has taught me and i will carry it to my grave</p>
                <div class="stars">
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star"></i>
                    <i class="fas fa-star-half-alt"></i>
                </div>
            </div>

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