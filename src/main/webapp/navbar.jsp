	<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
		<a class="navbar-brand" href="<%=request.getContextPath()%>/index.jsp">BookHub</a>
		<button class="navbar-toggler" type="button" data-toggle="collapse"
			data-target="#navbarNav" aria-controls="navbarNav"
			aria-expanded="false" aria-label="Toggle navigation">
			<span class="navbar-toggler-icon"></span>
		</button>
		<div class="collapse navbar-collapse" id="navbarNav">
			<ul class="navbar-nav">
				<li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/all_books.jsp">All
						Books </a></li>
						<li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/categories.jsp">Categories</a></li>
				<li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/reviews_main.jsp">Reviews</a></li>
				<li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/sell_books.jsp">Sell
						Books</a></li>
				<li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/login.jsp">Login</a></li>
				<li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/UserServlet/dashboard">Admin Dashboard</a></li>
				<li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%>/ProfileServlet/dashboard">My Profile</a></li>
			</ul>
		</div>
	</nav>