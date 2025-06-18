<%@ page contentType="text/html; charset=utf-8"%>

<html>
<head>
<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css">
<title>도서 상세 정보</title>
</head>
<body>
	<jsp:include page="menu.jsp" />
	<div class="jumbotron">
		<div class="container">
			<h1 class="display-3">도서 정보</h1>
		</div>
	</div>
	<div class="container">
		<div class="row">
			<div class="col-md-6">
				<h3>${p.pname}</h3>
				<p>${p.description}</p>
				<p>
					<b>도서 코드 : </b><span class="badge
badge-danger">${p.productId}</span>
				</p>
				<p>
					<b>출판사</b> : ${p.manufacturer}
				</p>
				<p>
					<b>분류</b> : ${p.category}
				</p>
				<p>
					<b>재고 수</b> : ${p.unitsInStock}
				</p>
				<p>
					<b>상태</b> : ${p.condition}
				</p>
				<h4>${p.unitPrice}원</h4>
				<p>
					<a href="#" class="btn btn-info"> 도서 주문 &raquo;</a> <a
						href="/exercise/bmcontrol?action=productInfoList"
						class="btn btn-secondary"> 도서 목록 &raquo;</a>
			</div>
		</div>
		<hr>
	</div>
	<jsp:include page="footer.jsp" />
</body>
</html>
