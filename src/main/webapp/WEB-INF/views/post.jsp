<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<html>
<head>
	<%@ include file="include/head.jsp" %>
</head>
<body>
<!-- Navigation-->
<%@ include file="include/nav.jsp" %>
<!-- Page Header-->
<header class="masthead" style="background-image: url('assets/img/post-bg.jpg')">
	<div class="container position-relative px-4 px-lg-5">
		<div class="row gx-4 gx-lg-5 justify-content-center">
			<div class="col-md-10 col-lg-8 col-xl-7">
				<div class="post-heading">
					<h1>${board.title}</h1>
<%--					<h2 class="subheading">Problems look mighty small from 150 miles up</h2>--%>
					<span class="meta">
                                Posted by
                                <a href="#!">${board.writer}</a>
                                on ${board.updateDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))}
                            </span>
				</div>
			</div>
		</div>
	</div>
</header>
<!-- Post Content-->
<article class="mb-4">
	<div class="container px-4 px-lg-5">
		<div class="row gx-4 gx-lg-5 justify-content-center">
			<div class="col-md-10 col-lg-8 col-xl-7">
				${board.content}
			</div>
		</div>
	</div>
</article>
<!-- Footer-->
<%@ include file="include/footer.jsp" %>
<!-- Script -->
<%@ include file="include/script.jsp" %>
</body>
</html>

