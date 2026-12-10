
<%@page import="in.co.rays.proj4.util.HTMLUtility"%>
<%@page import="java.util.HashMap"%>
<%@page import="javax.swing.plaf.basic.BasicListUI.ListSelectionHandler"%>
<%@page import="in.co.rays.proj4.controller.FoodWasteCtl"%>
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

	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.FoodWasteBean"
		scope="request"></jsp:useBean>

	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);

	HashMap<String, String> map = new HashMap<String, String>();
	map.put("Palasia, Indore", "Palasia, Indore");
	map.put("Bhawarkua, Indore", "Bhawarkua, Indore");
	map.put("Rajwada, Indore", "Rajwada, Indore");
	map.put("Annapurna Road, Indore", "Annapurna Road, Indore");
	map.put("Nipania", "Nipania");
	%>

	<div align="center">

		<h1><%=bean != null && bean.getId() > 0 ? "Update Food Waste" : "Add Food Waste"%></h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>

		<form action="<%=ORSView.FOOD_WASTE_CTL%>" method="post">
			<table>
				<tr>
					<th>Food Name</th>
					<td><input type="text" name="foodName"
						placeholder="Enter your food name "
						value="<%=DataUtility.getStringData(bean.getFoodName())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("foodName", request)%></td>
				</tr>

				<tr>
					<th>Quantity Kg</th>
					<td><input type="text" name="quantityKg"
						placeholder="Enter quantity Kg "
						value="<%=DataUtility.getStringData(bean.getQuantityKg())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("quantityKg", request)%></td>
				</tr>

				<tr>
					<th>Pickup Location</th>
					<%-- <td><input type="text" name="pickupLocation"
						placeholder="Enter your pickup location "
						value="<%=DataUtility.getStringData(bean.getPickupLocation())%>"></td>
				 --%>
					<td><%=HTMLUtility.getList("pickupLocation", DataUtility.getStringData(bean.getPickupLocation()), map)%></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("pickupLocation", request)%></td>
				</tr>
				<tr>
					<th>Expiry Time</th>
					<td><input type="Date" name="expiryTime"
						placeholder="Enter expiry time "
						value="<%=DataUtility.getDateString(bean.getExpiryTime())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("expiryTime", request)%></td>
				</tr>

				<tr>
					<th>Donation Status</th>
					<td><input type="text" name="donationStatus"
						placeholder="Enter your donation Status "
						value="<%=DataUtility.getStringData(bean.getDonationStatus())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("donationStatus", request)%></td>
				</tr>
				<tr>
					<input type="hidden" name="id" value="<%=bean.getId()%>">
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=FoodWasteCtl.OP_SAVE%>"></td>
				</tr>
			</table>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>