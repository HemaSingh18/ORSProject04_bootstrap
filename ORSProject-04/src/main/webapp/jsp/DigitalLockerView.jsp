<%@page import="in.co.rays.proj4.controller.DigitalLockerCtl"%>

<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>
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

	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.DigitalLockerBean"
		scope="request"></jsp:useBean>

	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>

	<div align="center">

		<h1><%=bean != null && bean.getId() > 0 ? "Update Digital Locker" : "Add Digital Locker"%></h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>

		<form action="<%=ORSView.DIGITAL_LOCKER_CTL%>" method="post">
			<input type="hidden" name="id" value="<%=bean.getId()%>">

			<table>
				<tr>
					<th>Locker Code</th>
					<td><input type="text" name="lockerCode"
						placeholder="enter your locker Code "
						value="<%=DataUtility.getStringData(bean.getLockerCode())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lockerCode", request)%></td>
				</tr>

				<tr>
					<th>Locker Size</th>
					<td><input type="text" name="lockerSize"
						placeholder="enter locker size "
						value="<%=DataUtility.getStringData(bean.getLockerSize())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lockerSize", request)%></td>
				</tr>

				<tr>
					<th>Branch Name</th>
					<td><input type="text" name="branchName"
						placeholder="enter branch name "
						value="<%=DataUtility.getStringData(bean.getBranchName())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("branchName", request)%></td>
				</tr>
				<tr>
					<th>Monthly Rent</th>
					<td><input type="number" name="monthlyRent"
						placeholder="enter monthly rent"
						value="<%=DataUtility.getStringData(bean.getMonthlyRent())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("monthlyRent", request)%></td>
				</tr>

				<tr>
					<th>Locker Status</th>
					<td><input type="text" name="lockerStatus"
						placeholder="Enter locker Status "
						value="<%=DataUtility.getStringData(bean.getLockerStatus())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lockerStatus", request)%></td>
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=DigitalLockerCtl.OP_SAVE%>"></td>
				</tr>
			</table>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>