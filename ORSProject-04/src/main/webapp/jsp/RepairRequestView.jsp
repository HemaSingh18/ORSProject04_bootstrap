<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.controller.RepairRequestCtl"%>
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

	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.RepairRequestBean"
		scope="request"></jsp:useBean>

	<%
	String suss = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>

	<div align="center">

		<h1><%=bean != null && bean.getId() > 0 ? "Update Repair Request" : "Add Repair Request"%></h1>
		<h3 style="color: green"><%=suss%></h3>
		<h3 style="color: red"><%=error%></h3>

		<form action="<%=ORSView.REPAIR_REQUEST_CTL%>" method="post">
			<table>
				<tr>
					<th>Device Name</th>
					<td><input type="text" name="deviceName"
						placeholder="enter divice name"
						value="<%=DataUtility.getStringData(bean.getDeviceName())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("deviceName", request)%></td>
				</tr>
				<tr>
					<th>Device Brand</th>
					<td><input type="text" name="deviceBrand"
						placeholder="enter device brand"
						value="<%=DataUtility.getStringData(bean.getDeviceBrand())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("deviceBrand", request)%></td>
				</tr>
				<tr>
					<th>Problem Description</th>
					<td><input type="text" name="problemDescription"
						placeholder="enter problem description"
						value="<%=DataUtility.getStringData(bean.getProblemDescription())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("problemDescription", request)%></td>
				</tr>
				<tr>
					<th>repairCost</th>
					<td><input type="text" name="repairCost"
						placeholder="enter repair cost"
						value="<%=DataUtility.getStringData(bean.getRepairCost())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("repairCost", request)%></td>
				</tr>
				<tr>
					<th>Repair Status</th>
					<td><input type="text" name="repairStatus"
						placeholder="enter repair status"
						value="<%=DataUtility.getStringData(bean.getRepairStatus())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("repairStatus", request)%></td>
				</tr>
				<tr>
					<input type="hidden" name="id" value="<%=bean.getId()%>">
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=RepairRequestCtl.OP_SAVE%>"></td>
				</tr>
			</table>
		</form>
	</div>

	<%@include file="Footer.jsp"%>
</body>
</html>