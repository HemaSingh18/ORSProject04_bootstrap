
<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.controller.LostAndFoundCtl"%>
<%@page import="in.co.rays.proj4.controller.GymCtl"%>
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

	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.LostAndFoundBean"
		scope="request"></jsp:useBean>

	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>

	<div align="center">

		<h1><%=bean != null && bean.getId() > 0 ? "Update Lost And Found" : "Add Lost And Found"%></h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>

		<form action="<%=ORSView.LOST_AND_FOUNT_CTL%>" method="post">
			<table>
				<tr>
					<th>Item Name</th>
					<td><input type="text" name="itmeName"
						placeholder="Enter your item name "
						value="<%=DataUtility.getStringData(bean.getItmeName())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("itmeName", request)%></td>
				</tr>

				<tr>
					<th>Item Color</th>
					<td><input type="text" name="itemColor"
						placeholder="Enter your item color "
						value="<%=DataUtility.getStringData(bean.getItemColor())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("itemColor", request)%></td>
				</tr>

				<tr>
					<th>Lost Location</th>
					<td><input type="text" name="lostLocation"
						placeholder="Enter your lost location "
						value="<%=DataUtility.getStringData(bean.getLostLocation())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lostLocation", request)%></td>
				</tr>
				<tr>
					<th>Date</th>
					<td><input type="Date" name="lostDate"
						placeholder="Enter lost date "
						value="<%=DataUtility.getDateString(bean.getLostDate())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lostDate", request)%></td>
				</tr>

				<tr>
					<th>Lost Contact</th>
					<td><input type="text" name="contactNo"
						placeholder="Enter your contact number "
						value="<%=DataUtility.getStringData(bean.getContactNo())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("contactNo", request)%></td>
				</tr>
				<tr>
					<input type="hidden" name="id" value="<%=bean.getId()%>">
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=LostAndFoundCtl.OP_SAVE%>"></td>
				</tr>
			</table>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>