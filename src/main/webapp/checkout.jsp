<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Checkout</title>
<link rel="stylesheet" href="css/bootstrap.css"></link>
<link rel="stylesheet" type="text/css" href="css/BookHub/checkout.css"></link>
</head>
<%@include file="navbar.jsp"%>
<div class="row">
  <div class="col-75">
    <div class="container">
      <form>

        <div class="row">
          <div class="col-50">
            <h3>Billing Address</h3>
            <label for="fname"><i class="fa fa-user"></i> Full Name</label>
            <input type="text" id="fname" name="firstname" placeholder="Write name here">
            <label for="email"><i class="fa fa-envelope"></i> Email</label>
            <input type="text" id="email" name="email" placeholder="Write email here">
            <label for="adr"><i class="fa fa-address-card-o"></i> Country</label>
            <input type="text" id="adr" name="address" placeholder="Write what country u live in">
            <label for="city"><i class="fa fa-institution"></i> Address</label>
            <input type="text" id="city" name="city" placeholder="Write the address">
<input type="checkbox" checked="checked" name="sameadr"> Shipping address same as billing
        
        <div><input type="reset" value="Reset " 
                style="background-color: red; 
                        color: white" /></div>
  
          </div>
          <div class="col-50">
            <h3>Payment</h3>
            <label for="fname">Accepted Cards</label>
            <div class="icon-container">
              <img src="https://basyspro.com/wp-content/uploads/2017/02/Credit-Card-Logos.jpg" width="350" 
     height="75">
            </div>
            <label for="cname">Name on Card</label>
            <input type="text" id="cname" name="cardname" placeholder="Full name on your card">
            <label for="ccnum">Credit card number</label>
            <input type="text" id="ccnum" name="cardnumber" placeholder="1111-2222-3333-4444">
            <label for="expmonth">Exp Month</label>
            <input type="text" id="expmonth" name="expmonth" placeholder="What month does your card expire">

            <div class="row">
              <div class="col-50">
                <label for="expyear">Exp Year</label>
                <input type="text" id="expyear" name="expyear" placeholder="What year does your card expire">
              </div>
              <div class="col-50">
                <label for="cvv">CCV</label>
                <input type="text" id="cvv" name="cvv" placeholder="Write your CCV">
              </div>
            </div>
          </div>

        </div>
       <div>
       <a class="btn" href="#" onclick="myFunction()">Checkout</a>
</div>
<script>
function myFunction() {
  alert("You have purchased everything from the cart!");
}
</script>
      </form>
    </div>
  </div>

  <div class="col-25">
    <div class="container">
      <h4>Cart
        <span class="price" style="color:black">
          <i class="fa fa-shopping-cart"></i>
        </span>
      </h4>
      <p><a href="all_books.jsp">Product 1</a> <span class="price">$15</span></p>
      <hr>
      <p>Total <span class="price" style="color:black"><b>$15</b></span></p>
    </div>
  </div>
</div>