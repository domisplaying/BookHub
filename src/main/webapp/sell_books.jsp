<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<link rel="stylesheet" href="css/bootstrap.css"></link>
</head>
<body>
<%@include file="navbar.jsp" %>
<form action = "BookServlet" method = "post">

	<section class="vh-100" style="background-color: #508bfc;">
  <div class="container py-5 h-100">
    <div class="row d-flex justify-content-center align-items-center h-100">
      <div class="col-12 col-md-8 col-lg-6 col-xl-5">
        <div class="card shadow-2-strong" style="border-radius: 1rem;">
          <div class="card-body p-5 text-center">

            <h3 class="mb-5">Sell Your Preloved Books!</h3>

            <div class="form-outline mb-4">
              <input type="text" id="bookName" class="form-control form-control-lg" />
              <label class="form-label" for="typeEmailX-2">Book Name</label>
            </div>
            
             <div class="form-outline mb-4">
              <input type="text" id="author" class="form-control form-control-lg" />
              <label class="form-label" for="typeEmailX-2">Author</label>
            </div>

            <div class="form-outline mb-4">
              <input type="text" id="description" class="form-control form-control-lg" />
              <label class="form-label" for="typeEmailX-2">Book Description</label>
            </div>
            
            <div class="form-outline mb-4">
              <input type="number" id="price" class="form-control form-control-lg" />
              <label class="form-label" for="typeEmailX-2">Book Price</label>
            </div>
            
             <div class="form-outline mb-4">
              <input type="number" id="quantity" class="form-control form-control-lg" />
              <label class="form-label" for="typeEmailX-2">Book Quantity</label>
            </div>
      
            <br>
            <label> Book Category</label>
            <div class="form-check">
			  <input class="form-check-input" type="radio" name="category" id="category">
			  <label class="form-check-label" for="flexRadioDefault1">
			    Children
			  </label>
			</div>
			<div class="form-check">
			  <input class="form-check-input" type="radio" name="category" id="category" checked>
			  <label class="form-check-label" for="flexRadioDefault2">
			    Fantasy
			  </label>
			</div>

            <input type = "submit" value = "Call servlet" />


          </div>
        </div>
      </div>
    </div>
    </div>


</section>
</form>

	
</body>
</html>