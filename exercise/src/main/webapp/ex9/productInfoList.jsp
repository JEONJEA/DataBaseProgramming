<%@ page contentType="text/html; charset=utf-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
	<link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css">
	<title>도서 정보 목록</title>
</head>
<body>
	<jsp:include page="menu.jsp" />
	<div class="jumbotron">
		<div class="container">
			<h1 class="display-3">도서목록</h1>
		</div>
	</div>

	<div class="container">
		<div class="row" align="center">
			<c:forEach var="b" varStatus="i" items="${books}">
				<div class="col-md-4">
					<h3>${b.pname}</h3>
					<p>${b.description}</p>
					<p>${b.unitPrice}원</p>
					<p><a href="/exercise/bm2control?action=productInfo&id=${b.productId}" class="btn btn-secondary" role="button"> 상세 정보 &raquo;</a></p>
				</div>
			</c:forEach>
		</div>
		<hr>
	</div>
	<jsp:include page="footer.jsp" />
</body>
</html>
