<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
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
<!-- Main Content-->
<div class="container px-4 px-lg-5">
	<div class="row gx-4 gx-lg-5 justify-content-center">
		<div class="col-md-10 col-lg-8 col-xl-7">
			<c:forEach var="board" items="${page.content}">
				<!-- Post preview-->
				<div class="post-preview">
					<a href="/${board.boardNo}">
						<h2 class="post-title">${board.title}</h2>
						<h3 class="post-subtitle">${board.content}</h3>
					</a>
					<p class="post-meta">
						Posted by
						<a href="#!">${board.writer}</a>
						on ${board.updateDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))}
					</p>
				</div>
				<!-- Divider-->
				<hr class="my-4"/>
			</c:forEach>
			<div class="d-flex justify-content-end mb-4">
				<a class="btn btn-primary text-uppercase" href="/write">Posting →</a>
			</div>
			<!-- Pager-->
			<div class="d-flex justify-content-center mb-4">
				<nav aria-label="Page navigation example">
					<ul class="pagination">
						<li class="page-item ${startPage > 1 ? '' : 'disabled'}">
							<a class="page-link" href="?page=${startPage - 1}" aria-label="Previous">
								<span aria-hidden="true">&laquo;</span>
							</a>
						</li>
						<c:forEach begin="${startPage}" end="${endPage}" var="i">
							<li class="page-item ${i eq currentPage ? 'active' : ''}">
								<a class="page-link" href="?page=${i}">${i}</a>
							</li>
						</c:forEach>
						<li class="page-item ${endPage < totalPages ? '' : 'disabled'}">
							<a class="page-link" href="?page=${endPage + 1}" aria-label="Next">
								<span aria-hidden="true">&raquo;</span>
							</a>
						</li>
					</ul>
				</nav>
			</div>
			<!-- Search -->
			<div class="d-flex justify-content-center mb-4">
				<nav class="navbar navbar-expand-lg navbar-light bg-light">
					<div class="container-fluid">
						<div class="collapse navbar-collapse" id="navbarSupportedContent">
							<form class="d-flex">
								<select class="form-select me-2" name="category">
									<option value="title_content">제목 + 내용</option>
									<option value="title">제목</option>
									<option value="content">내용</option>
									<option value="writer">작성자</option>
								</select>
								<input class="form-control me-2" name="keyword" type="search" placeholder="Search" aria-label="Search">
								<button class="btn btn-outline-success" type="submit">Search</button>
							</form>
						</div>
					</div>
				</nav>
			</div>
		</div>
	</div>
</div>
<!-- Footer-->
<%@ include file="include/footer.jsp" %>
<!-- Script -->
<%@ include file="include/script.jsp" %>
</body>
</html>
