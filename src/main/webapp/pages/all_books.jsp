<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Books</title>
<link rel="stylesheet" href="../css/bootstrap.css"></link>
<link rel="stylesheet" href="../css/BookHub/all_books.css"></link>
<link rel="stylesheet" href="../css/BookHub/filter.css"></link>
<link rel="stylesheet" href="https://www.w3schools.com/w3css/4/w3.css">
<link rel="stylesheet" href="https://fonts.googleapis.com/css?family=Amatic+SC">
</head>
<body>
	<%@include file="navbar.jsp" %>
	<h1>All books</h1>
	<div class="c">
<a href="../pages/checkout.jsp">proceed to checkout</a>
</div>
	
	<input type="text" id="myInput" onkeyup="searchFunction()" placeholder="Search for Books" title="Type in a book">
	
	<ul id="myUL">
  <li><a href="#">Book 1</a></li>
  <li><a href="#">Book 2</a></li>
  <li><a href="#">Book 3</a></li>
</ul>

	<div class="dropdown" style="text-align: center">
  <button onclick="myFunction()" class="dropbtn">Categories</button>
  <div id="myDropdown" class="dropdown-content">
    <a href="#action">Action</a>
    <a href="#fantasy">Fantasy</a>
    <a href="#children">Children</a>
    <a href="#sci-fi">Sci-Fi</a>
  </div>
</div>

<script>
function searchFunction() {
    var input, filter, ul, li, a, i, txtValue;
    input = document.getElementById("myInput");
    filter = input.value.toUpperCase();
    ul = document.getElementById("myUL");
    li = ul.getElementsByTagName("li");
    for (i = 0; i < li.length; i++) {
        a = li[i].getElementsByTagName("a")[0];
        txtValue = a.textContent || a.innerText;
        if (txtValue.toUpperCase().indexOf(filter) > -1) {
            li[i].style.display = "";
        } else {
            li[i].style.display = "none";
        }
    }
}
/* When the user clicks on the button,
toggle between hiding and showing the dropdown content */
function myFunction() {
  document.getElementById("myDropdown").classList.toggle("show");
}

function filterFunction() {
  var input, filter, ul, li, a, i;
  filter = input.value.toUpperCase();
  div = document.getElementById("myDropdown");
  a = div.getElementsByTagName("a");
  for (i = 0; i < a.length; i++) {
    txtValue = a[i].textContent || a[i].innerText;
    if (txtValue.toUpperCase().indexOf(filter) > -1) {
      a[i].style.display = "";
    } else {
      a[i].style.display = "none";
    }
  }
}
</script>

<div class="book-wrapper" style="text-align: center">

    <div class="card" style="width: 13rem;">
    <h5 class="card-title"><b>A Game of Thrones: Book 1</b></h5>
<img src="https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcTx7GVgbwgyw_ZT48e__QKg0cXi7bpfjiCbVnDf4kkamj27DaJ0ehg7VF_FBc7B7CHBwVyTFrrDmZwpCdzwKanKZWmlEFc68XipRSxvtdPbFoG2j456PQ03Zg&usqp=CAc" alt="...">
	    <div class="card-body">
	<p class="card-text">Action.</p>
	<p class="card-text">Summers span decades. Winter can last a lifetime. And the struggle for the Iron Throne has begun....</p>
	 <p>$12.47</p>
    </div>	
    </div>

    <div class="card" style="width: 13rem;">
	<h5 class="card-title"><b>Diary of the Wimpy kid</b></h5>
	<a href="#"><img src="https://m.media-amazon.com/images/I/51+ny7zH1-L._AC_SY580_.jpg" class="card-img-top" alt="..."></a>
	    <div class="card-body">
    <p class="card-text">Children.</p>
    <p class="card-text">It's a new school year, and Greg Heffley finds himself thrust into middle school, where ...</p>
    <p class="card-text">$16</p>
    </div>
    </div>
    
    <div class="card" style="width: 13rem;">
	<h5 class="card-title"><b>Book 3</b></h5>
	<img src="https://m.media-amazon.com/images/I/51+ny7zH1-L._AC_SY580_.jpg" class="card-img-top" alt="...">
	      <div class="card-body">
	<span class="w3-tag w3-grey w3-round">Sci-Fi</span> <span class="w3-right w3-tag w3-dark-grey w3-round">$14.50</span>
	 <span class="w3-right w3-tag w3-dark-grey w3-round">Book 3 description...</span>
	</div>
	</div>
	
	</div>
	

</body>
</html>