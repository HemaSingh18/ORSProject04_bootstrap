<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.util.HTMLUtility"%>
<%@page import="java.util.HashMap"%>
<%@page import="in.co.rays.proj4.controller.BaseCtl"%>
<%@page import="in.co.rays.proj4.controller.FoodWasteCtl"%>
<%@page import="in.co.rays.proj4.bean.FoodWasteBean"%>

<%@page import="java.util.Iterator"%>

<%@page import="java.util.List"%>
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
	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.FoodWasteBean"
		scope="request"></jsp:useBean>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	List<FoodWasteBean> list = ServletUtility.getList(request);
	List<FoodWasteBean> nextList = (List<FoodWasteBean>) request.getAttribute("nextList");
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<FoodWasteBean> it = list.iterator();

	HashMap<String, String> map = new HashMap<String, String>();

	map.put("Palasia, Indore", "Palasia, Indore");
	map.put("Bhawarkua, Indore", "Bhawarkua, Indore");
	map.put("Rajwada, Indore", "Rajwada, Indore");
	map.put("Annapurna Road, Indore", "Annapurna Road, Indore");
	map.put("Nipania", "Nipania");
	%>


	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1>Food Waste List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>

		<%---------------------------------Jsper Report--------------------------------- --%>
		<div class="d-flex gap-2 align-items-right justify-content-end mb=3">
			<a href="<%=ORSView.FOOD_WASTE_REPORT_CTL%>" target="_blank"
				class="btn btn-sm btn-warning fw-semibold"> <i
				class="bi bi-file-earmark-pdf me-1"></i> Print PDF
			</a> <a href="<%=ORSView.FOOD_WASTE_REPORT_CTL%>?type=doc"
				target="_blank" class="btn btn-sm btn-info fw-semibold"> <i
				class="bi bi-file-earmark-word me-1"></i> Print DOC
			</a>
		</div>


		<form action="<%=ORSView.FOOD_WASTE_LIST_CTL%>" method="post">



			<table>
				<tr>
					<th>Expiry Time</th>
					<td><input type="date" name="expiryTime" value=""></td>

					<th>Food Name</th>
					<td><input type="text" name="foodName"
						placeholder="search by food name"></td>

					<th>Quantity Kg</th>
					<td><input type="text" name="quantityKg" value=""
						placeholder="search by Quantity KG">
					<th>Pickup Location</th>
					<td><%=HTMLUtility.getList("pickupLocation", DataUtility.getStringData(bean.getPickupLocation()), map)%>
					</td>

					<td><input type="submit" name="operation"
						value="<%=FoodWasteCtl.OP_SEARCH%>"></td>
				</tr>
			</table>

			<table border="5px" width="100%">

				<tr style="background: skyblue; text-align: center">

					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>

					<th>S.NO</th>
					<th>Id</th>
					<th>Food Name</th>
					<th>Quantity Kg</th>
					<th>Pickup Location</th>
					<th>Expiry Time</th>
					<th>Donation Status</th>
					<th>Edit</th>
				</tr>

				<%
				while (it.hasNext()) {
					bean = it.next();
				%>
				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getId()%></td>
					<td><%=bean.getFoodName()%>
					<td><%=bean.getQuantityKg()%></td>
					<td><%=bean.getPickupLocation()%></td>
					<td><%=bean.getExpiryTime()%></td>
					<td><%=bean.getDonationStatus()%></td>

					<td><a
						href="<%=ORSView.FOOD_WASTE_CTL + "?id=" + bean.getId()%>">Edit</a></td>
				</tr>

				<%
				}
				%>

			</table>

			<table width="100%">
				<input type="hidden" name="pageNo" value="<%=pageNo%>">
				<tr>
					<td><input type="submit" name="operation"
						<%=pageNo == 1 ? "disabled" : ""%>
						value="<%=BaseCtl.OP_PREVIOUS%>"></td>

					<td align="center"><input type="submit" name="operation"
						value="<%=BaseCtl.OP_DELETE%>"></td>

					<td align="right"><input type="submit" name="operation"
						<%=nextList.size() == 0 ? "disabled" : ""%>
						value="<%=BaseCtl.OP_NEXT%>"></td>
				</tr>
			</table>

		</form>

	</div>

	<%@ include file="Footer.jsp"%>
</body>
</html>