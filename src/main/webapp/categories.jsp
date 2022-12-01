<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<link rel="stylesheet" href="css/bootstrap.css"></link>
<link rel="stylesheet" type="text/css" href="css/BookHub/filter.css"></link>
<link rel="stylesheet" href="https://www.w3schools.com/w3css/4/w3.css">
<link rel="stylesheet" href="https://fonts.googleapis.com/css?family=Amatic+SC">
</head>
<body>
	<%@include file="navbar.jsp" %>
	<h1>Categories</h1>
<div class="w3-container w3-black w3-padding-64 w3-xxlarge" id="categories">
  <div id="Category" class="w3-content">
  
    
    <div class="w3-row w3-center w3-border w3-border-dark-grey">
      <a href="javascript:void(0)" onclick="categoriesMenu(event, 'Action');" id="myLink">
        <div class="w3-col s4 tablink w3-padding-large w3-hover-red">Action</div>
      </a>
      <a href="javascript:void(0)" onclick="categoriesMenu(event, 'Children');">
        <div class="w3-col s4 tablink w3-padding-large w3-hover-red">Children</div>
      </a>  
    </div>
    
    <div id="Action" class="w3-container categories w3-padding-32 w3-white">
      <h1><b>Game of thrones Book 1</b> <span class="w3-right w3-tag w3-dark-grey w3-round">$12.50</span></h1>
    </div>
    
    <div id="Children" class="w3-container categories w3-padding-32 w3-white">
      <h1><b>Diary of the wimpy kid</b> <span class="w3-right w3-tag w3-dark-grey w3-round">$13.50</span></h1>   
      <h1><b>Deez Big Nuts</b> <span class="w3-right w3-tag w3-dark-grey w3-round">$23.45</span></h1>   
    </div>

    
  </div>
</div>

<script>
// Tabbed Menu
function categoriesMenu(evt,categoriesName) {
  var i, x, tablinks;
  x = document.getElementsByClassName("categories");
  for (i = 0; i < x.length; i++) {
     x[i].style.display = "none";
  }
  tablinks = document.getElementsByClassName("tablink");
  for (i = 0; i < x.length; i++) {
     tablinks[i].className = tablinks[i].className.replace(" w3-red", "");
  }
  document.getElementById(categoriesName).style.display = "block";
  evt.currentTarget.firstElementChild.className += " w3-red";
}
document.getElementById("myLink").click();
</script>

    
</body>
</html>