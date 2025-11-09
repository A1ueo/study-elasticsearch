<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
	<%@ include file="include/head.jsp" %>
</head>
<body>
<!-- Navigation-->
<%@ include file="include/nav.jsp" %>
<!-- Page Header-->
<header class="masthead" style="background-image: url('assets/img/home-bg.jpg')">
	<div class="container position-relative px-4 px-lg-5">
		<div class="row gx-4 gx-lg-5 justify-content-center">
			<div class="col-md-10 col-lg-8 col-xl-7">
				<div class="site-heading">
					<h1>Clean Blog</h1>
					<span class="subheading">A Blog Theme by Start Bootstrap</span>
				</div>
			</div>
		</div>
	</div>
</header>
<!--Content-->
<div class="container px-4 px-lg-5">
	<div class="row gx-4 gx-lg-5 justify-content-center">
		<div class="col-md-10 col-lg-8 col-xl-7">
			<form method="post">
				<label for="title">Title</label>
				<input type="text" class="form-control" name="title" id="title">
				<hr/>
				<label for="writer">Writer</label>
				<input type="text" class="form-control" name="writer" id="writer">
				<hr/>
				<label for="content">Content</label>
				<textarea class="form-control" name="content" id="content" style="resize: none; height: 150px;"></textarea>
				<hr/>
				<button class="btn btn-primary">Submit</button>
			</form>
		</div>
	</div>
</div>
<!-- Footer-->
<%@ include file="include/footer.jsp" %>
<!-- Script -->
<%@ include file="include/script.jsp" %>
</body>
</html>

