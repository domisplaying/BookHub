<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>BookHub</title>
<link rel="stylesheet" type="text/css" href="css/BookHub/home_screen.css" >
<link rel="stylesheet" href="css/bootstrap.css" >
<link rel="stylesheet" href="https://unpkg.com/swiper@7/swiper-bundle.min.css" >
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css" >

</head>
<body>
	<%@include file="navbar.jsp" %>
	<div class="container-fluid homeScreen">
		<div class="title">Get Started with BookHub!</div>
		
		<section class="home" id="home">
		<div class="row">
		<div class="content">
            <h3>up to 75% off</h3>
            <p>Get the latest books at the best prices!</p>
            <a href="all_books.jsp" class="btn btn-primary">shop now</a>
        </div>

        <div class="swiper books-slider">
            <div class="swiper-wrapper">
            	<a href="#" class="swiper-slide"><img src="https://m.media-amazon.com/images/I/41ZLnc34EiL._SY344_BO1,204,203,200_QL70_ML2_.jpg" alt=""></a>
                <a href="#" class="swiper-slide"><img src="https://m.media-amazon.com/images/I/51VC+Vru96L._SX320_BO1,204,203,200_.jpg" alt=""></a>
                <a href="#" class="swiper-slide"><img src="https://m.media-amazon.com/images/I/41mBCtaJ1XL._SY344_BO1,204,203,200_QL70_ML2_.jpg" alt=""></a>
                <a href="#" class="swiper-slide"><img src="https://m.media-amazon.com/images/I/51Zu0ZwT0jL._SY344_BO1,204,203,200_QL70_ML2_.jpg" alt=""></a>
                <a href="all_books.jsp" class="swiper-slide"><img src="https://m.media-amazon.com/images/I/41krfxDurQL._SY498_BO1,204,203,200_.jpg" alt=""></a>
                <a href="#" class="swiper-slide"><img src="https://m.media-amazon.com/images/I/414upnPMJ5L._SY344_BO1,204,203,200_QL70_ML2_.jpg" alt=""></a>
            </div>
            <br>
            <br>
            <img src="https://i.kisscc0.com/20180813/pgq/kisscc0-table-shelf-m-083vt-wood-cartoon-shelf-5b724fcfb59fb4.5129577115342181917439.png" class="stand" alt="">
        	</div>
        </div>
        	</section>
        
	       <section class="icons-container">
	
			    <div class="icons">
			        <i class="fas fa-shipping-fast"></i>
			        <div class="content">
			            <h3>free shipping</h3>
			            <p>order over $50</p>
			        </div>
			    </div>
			
			    <div class="icons">
			        <i class="fas fa-lock"></i>
			        <div class="content">
			            <h3>secure payment</h3>
			            <p>100% secure payment</p>
			        </div>
			    </div>
			
			    <div class="icons">
			        <i class="fas fa-redo-alt"></i>
			        <div class="content">
			            <h3>easy returns</h3>
			            <p>10 day returns</p>
			        </div>
			    </div>
			
			    <div class="icons">
			        <i class="fas fa-headset"></i>
			        <div class="content">
			            <h3>24/7 support</h3>
			            <p>call us any time</p>
			        </div>
			    </div>
		
			</section>
			<section class="reviews" id="reviews">
			
			    <h1 class="heading"> <span>client's reviews</span> </h1>
			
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
			    <div class="c">
					<a href="reviews_main.jsp" class="btn btn-primary">View More Reviews</a>
				</div>
			    
			</section>
			<div class="container-fluid logo slideshow-container">
			<div class="mySlides fade">
    			<div class="numbertext">1 / 3</div>
    			<img src="https://static01.nyt.com/images/2022/07/07/books/06BOOKABDELMAHMOUD/06BOOKABDELMAHMOUD-jumbo-v3.png" style="width:auto; height: 300px; object-fit: cover;">
    			<div class="text">Son Of Elsewhere</div>
  			</div>

  			<div class="mySlides fade">
    			<div class="numbertext">2 / 3</div>
    			<img src="https://shadycharacters.co.uk/wp/wp-content/uploads/2016/12/Book_IMG_1754-1-e1481474081467.jpg" style="width:auto; height: 300px; object-fit: cover;">
    			<div class="text">The Book</div>
  			</div>

  			<div class="mySlides fade">
    			<div class="numbertext">3 / 3</div>
    			<img src="https://m.media-amazon.com/images/I/51+ny7zH1-L._AC_SY580_.jpg" style="width:auto; height: 300px; object-fit: cover;">
    			<div class="text">Diary of A Wimpy Kid</div>
  			</div>

  
  				<a class="prev" onclick="plusSlides(-1)">&#10094;</a>
  				<a class="next" onclick="plusSlides(1)">&#10095;</a>
			</div>
			<br>


		<div style="text-align:center">
  			<span class="dot" onclick="currentSlide(1)"></span>
  			<span class="dot" onclick="currentSlide(2)"></span>
  			<span class="dot" onclick="currentSlide(3)"></span>
		</div>
		<div class="container-fluid version">Version 1.1</div>
	</div>
	
	<script src="https://unpkg.com/swiper@7/swiper-bundle.min.js"></script>
	<script>
		let slideIndex = 1;
		showSlides(slideIndex);

		function plusSlides(n) {
  			showSlides(slideIndex += n);
		}

		function currentSlide(n) {
  			showSlides(slideIndex = n);
		}

		function showSlides(n) {
  			let i;
  			let slides = document.getElementsByClassName("mySlides");
  			let dots = document.getElementsByClassName("dot");
  			if (n > slides.length) {slideIndex = 1}    
  			if (n < 1) {slideIndex = slides.length}
  			for (i = 0; i < slides.length; i++) {
    		slides[i].style.display = "none";  
  		}
  		for (i = 0; i < dots.length; i++) {
    		dots[i].className = dots[i].className.replace(" active", "");
  		}
  		slides[slideIndex-1].style.display = "block";  
  		dots[slideIndex-1].className += " active";
  		slides[slideIndex-1].className += " show";
  		
	}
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
		var swiper = new Swiper(".books-slider", {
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
	
</body>
<%%>
</html>
