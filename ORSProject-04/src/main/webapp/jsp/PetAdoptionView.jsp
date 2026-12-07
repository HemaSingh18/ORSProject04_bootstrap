
<%@page import="in.co.rays.proj4.controller.PetAdoptionCtl"%>
<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%@include file="Header.jsp"%>

	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.PetAdoptionBean"
		scope="request"></jsp:useBean>

	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>

	<div align="center">

		<h1><%=bean != null && bean.getId() > 0 ? "Update Pet Adoption" : "Add Pet Adoption"%></h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>

		<form action="<%=ORSView.PET_ADOPTION_CTL%>" method="post">
			<table>
				<tr>
					<th>Pet Name</th>
					<td><input type="text" name="petName"
						placeholder="Enter your pet name "
						value="<%=DataUtility.getStringData(bean.getPetName())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("petName", request)%></td>
				</tr>

				<tr>
					<th>Pet Type</th>
					<td><input type="text" name="petType"
						placeholder="Enter your pet type "
						value="<%=DataUtility.getStringData(bean.getPetType())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("petType", request)%></td>
				</tr>

				<tr>
					<th>Breed</th>
					<td><input type="text" name="breed"
						placeholder="Enter your breed"
						value="<%=DataUtility.getStringData(bean.getBreed())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("breed", request)%></td>
				</tr>
				<tr>
					<th>Age</th>
					<td><input type="text" name="age" placeholder="Enter age "
						value="<%=DataUtility.getStringData(bean.getAge())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("age", request)%></td>
				</tr>

				<tr>
					<th>Adoption Status</th>
					<td><input type="text" name="adoptionStatus"
						placeholder="Enter your adoption status "
						value="<%=DataUtility.getStringData(bean.getAdoptionStatus())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("adoptionStatus", request)%></td>
				</tr>
				<tr>
					<input type="hidden" name="id" value="<%=bean.getId()%>">
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=PetAdoptionCtl.OP_SAVE%>"></td>
				</tr>
			</table>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>