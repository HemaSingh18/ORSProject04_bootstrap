<%@page import="in.co.rays.proj4.controller.LostAndFoundCtl"%>
<%@page import="in.co.rays.proj4.bean.LostAndFoundBean"%>
<%@page import="in.co.rays.proj4.controller.RoleCtl"%>
<%@page import="in.co.rays.proj4.controller.BaseCtl"%>
<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj4.bean.RoleBean"%>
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
	List<LostAndFoundBean> list = ServletUtility.getList(request);
	List<LostAndFoundBean> nextList = (List<LostAndFoundBean>) request.getAttribute("nextList");
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<LostAndFoundBean> it = list.iterator();
	%>


	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1>Lost And Found List</h1>
		<h3 style="color: green"><%=succ%></h3>
		<h3 style="color: red"><%=error%></h3>


		<%---------------------------------Jsper Report--------------------------------- --%>
		<div class="d-flex gap-2 align-items-right justify-content-end mb=3">
			<a href="<%=ORSView.LOST_AND_FOUND_REPORT_CTL%>" target="_blank"
				class="btn btn-sm btn-warning fw-semibold"> <i
				class="bi bi-file-earmark-pdf me-1"></i> Print PDF
			</a> <a href="<%=ORSView.LOST_AND_FOUND_REPORT_CTL%>?type=doc"
				target="_blank" class="btn btn-sm btn-info fw-semibold"> <i
				class="bi bi-file-earmark-word me-1"></i> Print DOC
			</a>
		</div>


		<form action="<%=ORSView.LOST_AND_FOUNT_LIST_CTL%>" method="post">

			<table>

				<tr>
					<th>Item Name</th>
					<td><input type="text" name="itmeName" value=""
						placeholder="search by item name"></td>
					<th>Item Color</th>
					<td><input type="text" name="itemColor" value=""
						placeholder="search by item type"> <input type="submit"
						name="operation" value="<%=LostAndFoundCtl.OP_SEARCH%>"></td>
				</tr>
			</table>

			<table border="5px" width="100%">

				<tr style="background: skyblue; text-align: center">

					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">Select
						All</th>

					<th>S.NO</th>
					<th>Id</th>
					<th>Item Name</th>
					<th>Item Color</th>
					<th>Lost Location</th>
					<th>Lost Date</th>
					<th>Lost Contact</th>
					<th>Edit</th>
				</tr>

				<%
				while (it.hasNext()) {
					LostAndFoundBean bean = it.next();
				%>
				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getId()%></td>
					<td><%=bean.getItmeName()%>
					<td><%=bean.getItemColor()%></td>
					<td><%=bean.getLostLocation()%></td>
					<td><%=bean.getLostDate()%></td>
					<td><%=bean.getContactNo()%></td>

					<td><a
						href="<%=ORSView.LOST_AND_FOUNT_CTL + "?id=" + bean.getId()%>">Edit</a></td>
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