<%@ page contentType="text/html; charset=utf-8"%>
<%@ page import="java.util.Date"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width", initial-scale=1.0">
<link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css">
<title>Welcome</title>
</head>
<body>
	<nav class="navbar navbar-expand navbar-dark bg-dark">
		<div class="comtainer">
			<div class="navbar-header">
				<a class="navbar-brand" href="./welcome.jsp">Home</a>
			</div>
		</div>
	</nav>
	<div class="jumbotron">
		<div class="container">
			<h1 class="display-3">북스토어에 오신 것을 환영합니다</h1>
		</div>
	</div>
	<div class="container">
		<div class="container">
			<h3>Welcome to Book Market!</h3>
			<%! 
   				int pageCount = 0; 
   	 			void addCount() { 
     	  			pageCount++; 
    			} 
			%>
			<%  addCount();  %>
			
			<p> 이 사이트 방문은 <span style="color:red"> <%=pageCount%> </span> 번째 입니다.</p>
		</div>
	</div>
	<footer class="container">
		<p>Copyright&copy; BookMarket</p>
	</footer>
</body>
</html>