<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>회원 정보 확인</title>
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<%
	request.setCharacterEncoding("UTF-8");

	String id = request.getParameter("m_id");
	String pw = request.getParameter("m_pw");
	String name = request.getParameter("m_name");

	String choice = request.getParameter("m_choice");
	String ph01 = request.getParameter("m_phone1");
	String ph02 = request.getParameter("m_phone2");
	String ph03 = request.getParameter("m_phone3");

	String gender = request.getParameter("m_gender");
	String[] hob = request.getParameterValues("m_hobby");
	String intro = request.getParameter("m_intro");
%>

<div class="container mt-5">
	<div class="mt-4 p-5 bg-primary text-white rounded">
		<h2 class="mb-4">가입 회원 정보 확인</h2>
	</div>
	<hr>
	<div class="bg-white p-4 rounded shadow-sm">
		<p class="text-bg-success"><strong>아이디:</strong> <%= id %></p>
		<p><strong>비밀번호:</strong> <%= pw %></p>
		<p class="text-bg-dark"><strong>이름:</strong> <%= name %></p>
		<p>연락처:</strong> <%= choice %> <%= ph01 %>-<%= ph02 %>-<%= ph03 %></p>
		<p class="text-bg-danger"><strong>성별:</strong> <%= gender %></p>
		<p style="color:blue"><strong>취미:</strong>
			<% if(hob != null){
				for(int count = 0; count < hob.length; count++){
					out.println(" " + hob[count]);
				}
			} %>
		</p>
		<p class="text-bg-info"><strong>본인 소개:</strong> <%= intro %></p>
		<p class="text-primary"><strong>가입 날짜:</strong> <%= java.time.LocalDate.now() %></p>
	</div>
</div>
</body>
</html>
