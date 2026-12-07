<%@page import="in.co.rays.proj4.controller.PlantCareCtl"%>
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

	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.PlantCareBean"
		scope="request"></jsp:useBean>

	<%
	String suss = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>

	<div align="center">

		<h1><%=bean != null && bean.getId() > 0 ? "Update Plant Care" : "Add Plant Care"%></h1>
		<h3 style="color: green"><%=suss%></h3>
		<h3 style="color: red"><%=error%></h3>

		<form action="<%=ORSView.PLANT_CARE_CTL%>" method="post">
			<table>
				<tr>
					<th>Plant Name</th>
					<td><input type="text" name="plantName"
						placeholder="enter plant name" value=""></td>
					<td><%=ServletUtility.getErrorMessage("plantName", request)%></td>
				</tr>
				<tr>
					<th>Plant Type</th>
					<td><input type="text" name="plantType"
						placeholder="enter plant type" value=""></td>
					<td><%=ServletUtility.getErrorMessage("plantType", request)%></td>
				</tr>
				<tr>
					<th>Watering Interval</th>
					<td><input type="text" name="wateringInterval"
						placeholder="enter watering Interval" value=""></td>
					<td><%=ServletUtility.getErrorMessage("wateringInterval", request)%></td>
				</tr>
				<tr>
					<th>Sunlight Requirement</th>
					<td><input type="text" name="sunlightRequirement"
						placeholder="enter Sunlight Requirement" value=""></td>
					<td><%=ServletUtility.getErrorMessage("sunlightRequirement", request)%></td>
				</tr>
				<tr>
					<th>Purchase Date</th>
					<td><input type="Date" name="purchaseDate"
						placeholder="enter Purchase Date" value=""></td>
					<td><%=ServletUtility.getErrorMessage("purchaseDate", request)%></td>
				</tr>
				<tr>
					<input type="hidden" name="id" value="<%=bean.getId()%>">
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=PlantCareCtl.OP_SAVE%>"></td>
				</tr>
			</table>
		</form>
	</div>

	<%@include file="Footer.jsp"%>
</body>
</html>