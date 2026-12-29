package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.RepairRequestBean;
import in.co.rays.proj4.model.RepairRequestModel;
import in.co.rays.proj4.util.DataUtility;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/RepairRequestListCtl")
public class RepairRequestListCtl extends BaseListCtl<RepairRequestBean, RepairRequestModel> {

	@Override
	protected RepairRequestBean populateBean(HttpServletRequest request) {

		RepairRequestBean bean = new RepairRequestBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setDeviceName(DataUtility.getString(request.getParameter("deviceName")));
		bean.setDeviceBrand(DataUtility.getString(request.getParameter("deviceBrand")));
		bean.setProblemDescription(DataUtility.getString(request.getParameter("problemDescription")));
		bean.setRepairCost(DataUtility.getDouble(request.getParameter("repairCost")));
		bean.setRepairStatus(DataUtility.getString(request.getParameter("repairStatus")));
		return bean;
	}

	@Override
	public RepairRequestModel getModel() {

		return new RepairRequestModel();
	}

	@Override
	public String getView() {

		return ORSView.REPAIR_REQUEST_LIST_VIEW;
	}

}
