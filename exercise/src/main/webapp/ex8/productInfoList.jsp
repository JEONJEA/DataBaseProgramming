<%@ page contentType="text/html; charset=utf-8"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="ex8.Product"%>
<jsp:useBean id="productDAO" class="ex8.ProductRepository"
	scope="application" />
<html>
<head>
<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css">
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

			<c:forEach var="p" varStatus="i" items="${products}">
				<div class="col-md-4">
					<h3>${p.pname}</h3>
					<p>${p.description}</p>
					<p>${p.unitPrice}원</p>
					<p>
						<a href="/exercise/bmcontrol?action=productInfo&id=${p.productId}"
							class="btn btn-secondary" role="button"> 상세 정보 &raquo;</a>
					</p>
				</div>
			</c:forEach>
			
		</div>
		<hr>
	</div>
	<jsp:include page="footer.jsp" />
</body>
</html>
