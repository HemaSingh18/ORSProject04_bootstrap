<%@page import="in.co.rays.proj4.controller.RepairRequestCtl"%>
<%@page import="in.co.rays.proj4.bean.RepairRequestBean"%>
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
	List<RepairRequestBean> list = ServletUtility.getList(request);

	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<RepairRequestBean> it = list.iterator();
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h1>Repair Request List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>

		<%---------------------------------Jsper Report--------------------------------- --%>
		<div class="d-flex gap-2 align-items-right justify-content-end mb=3">
			<a href="<%=ORSView.REPAIR_REQUEST_REPORT_CTL%>" target="_blank"
				class="btn btn-sm btn-warning fw-semibold"> <i
				class="bi bi-file-earmark-pdf me-1"></i> Print PDF
			</a> <a href="<%=ORSView.REPAIR_REQUEST_REPORT_CTL%>?type=doc"
				target="_blank" class="btn btn-sm btn-info fw-semibold"> <i
				class="bi bi-file-earmark-word me-1"></i> Print DOC
			</a>
		</div>

		<form action="<%=ORSView.REPAIR_REQUEST_LIST_CTL%>" method="post">

			<table>
				<tr>
					<th>Device Name</th>
					<td><input type="text" name="deviceName" value=""></td>
					<th>Device Brand</th>
					<td><input type="text" name="deviceBrand" value=""><input
						type="submit" name="operation"
						value="<%=RepairRequestCtl.OP_SEARCH%>"></td>
				</tr>
			</table>

			<table border="5px" width="100%">

				<tr style="background: skyblue; text-align: center">

					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>
					<th>S.No</th>
					<th>Device Name</th>
					<th>Device Brand</th>
					<th>Problem Description</th>
					<th>Repair Cost</th>
					<th>Repair Status</th>
					<th>Edit</th>

				</tr>
				<%
				while (it.hasNext()) {
					RepairRequestBean bean = it.next();
				%>

				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getDeviceName()%></td>
					<td><%=bean.getDeviceBrand()%></td>
					<td><%=bean.getProblemDescription()%></td>
					<td><%=bean.getRepairCost()%></td>
					<td><%=bean.getRepairStatus()%></td>

					<td><a
						href="<%=ORSView.REPAIR_REQUEST_CTL + " ?id=" + bean.getId()%>">Edit</a></td>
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