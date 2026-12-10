<%@page import="in.co.rays.proj4.controller.PlantCareCtl"%>
<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj4.bean.PlantCareBean"%>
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

	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	List<PlantCareBean> list = ServletUtility.getList(request);

	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<PlantCareBean> it = list.iterator();
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1>Plant List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>

		<form action="<%=ORSView.PLANT_CARE_LIST_CTL%>" method="post">

			<table>
				<tr>
					<th>Plant Type</th>
					<td><input type="text" name="plantType" value=""></td>
					<th>Plant Name</th>
					<td><input type="text" name="plantName" value=""><input
						type="submit" name="operation" value="<%=PlantCareCtl.OP_SEARCH%>"></td>
				</tr>
			</table>

			<table border="5px" width="100%">

				<tr style="background: skyblue">

					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>
					<th>S.No</th>
					<th>Plant Name</th>
					<th>Plant Type</th>
					<th>Watering Interval</th>
					<th>Sunlight Requirement</th>
					<th>Purchase Date</th>
					<th>Edit</th>

				</tr>
				<%
				while (it.hasNext()) {
					PlantCareBean bean = it.next();
				%>

				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getPlantName()%></td>
					<td><%=bean.getPlantType()%></td>
					<td><%=bean.getWateringInterval()%></td>
					<td><%=bean.getSunlightRequirement()%></td>
					<td><%=bean.getPurchaseDate()%></td>

					<td><a
						href="<%=ORSView.PLANT_CARE_CTL + " ?id=" + bean.getId()%>">Edit</a></td>
				</tr>
				<%
				}
				%>



			</table>
			<%@include file="ListFooter.jsp"%>

		</form>
	</div>
	<%@include file="Footer.jsp"%>

</body>
</html>