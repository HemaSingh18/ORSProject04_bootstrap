<%@page import="in.co.rays.proj4.bean.DigitalLockerBean"%>
<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.util.HTMLUtility"%>
<%@page import="java.util.HashMap"%>
<%@page import="in.co.rays.proj4.controller.BaseCtl"%>

<%@page import="java.util.Iterator"%>

<%@page import="java.util.List"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<style>
    table {
        width: 90%;
        border-collapse: collapse;
    }

    th, td {
        border-bottom: 5px solid black;
        padding: 8px;
        text-align: center;
    }
</style>
<title>Insert title here</title>
</head>
<body>
	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.DigitalLockerBean"
		scope="request"></jsp:useBean>
	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	List<DigitalLockerBean> list = ServletUtility.getList(request);

	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<DigitalLockerBean> it = list.iterator();

	HashMap<String, String> map = new HashMap<String, String>();

	map.put("Active", "Active");
	map.put("Available", "Available");
	map.put("Inactive", "Inactive");
	%>


	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1>Digital Locker List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>

		<%---------------------------------Jsper Report--------------------------------- --%>
		<div class="d-flex gap-2 align-items-right justify-content-end mb=3">
			<a href="<%=ORSView.DIGITAL_LOCKER_REPORT_CTL%>" target="_blank"
				class="btn btn-sm btn-warning fw-semibold"> <i
				class="bi bi-file-earmark-pdf me-1"></i> Print PDF
			</a> <a href="<%=ORSView.DIGITAL_LOCKER_REPORT_CTL%>?type=doc"
				target="_blank" class="btn btn-sm btn-info fw-semibold"> <i
				class="bi bi-file-earmark-word me-1"></i> Print DOC
			</a>
		</div>


		<form action="<%=ORSView.DIGITAL_LOCKER_LIST_CTL%>" method="post">



			<table>
				<tr>

					<th>Locker Size</th>
					<td><input type="text" name="lockerSize"
						placeholder="search by locker size"></td>

					<th>Branch Name</th>
					<td><input type="text" name="branchName" value=""
						placeholder="search by branch name">
					<th>Locker Status</th>
					<td><%=HTMLUtility.getList("lockerStatus", DataUtility.getStringData(bean.getLockerStatus()), map)%>
					</td>

					<td><input type="submit" name="operation"
						value="<%=BaseCtl.OP_SEARCH%>"></td>
				</tr>
			</table>

			<table border="5px" width="100%">

				<tr style="background: skyblue; text-align: center">

					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>

					<th>S.NO</th>
					<th>Id</th>
					<th>Locker Code</th>
					<th>Locker Size</th>
					<th>Branch Name</th>
					<th>Monthly Rent</th>
					<th>Locker Status</th>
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
					<td><%=bean.getLockerCode()%>
					<td><%=bean.getLockerSize()%></td>
					<td><%=bean.getBranchName()%></td>
					<td><%=bean.getMonthlyRent()%></td>
					<td><%=bean.getLockerStatus()%></td>

					<td><a
						href="<%=ORSView.DIGITAL_LOCKER_CTL + "?id=" + bean.getId()%>">Edit</a></td>
				</tr>

				<%
				}
				%>
			</table>

			<%@ include file="ListFooter.jsp"%>
		</form>

	</div>

	<%@ include file="Footer.jsp"%>
</body>
</html>