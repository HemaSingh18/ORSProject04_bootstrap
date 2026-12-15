package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.DigitalLockerBean;
import in.co.rays.proj4.util.DataUtility;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/DigitalLockerListCtl")
public class DigitalLockerListCtl extends BaseListCtl<DigitalLockerBean, DigitalLockerModel> {

	@Override
	protected DigitalLockerBean populateBean(HttpServletRequest request) {

		DigitalLockerBean bean = new DigitalLockerBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setLockerCode(DataUtility.getString(request.getParameter("lockerCode")));
		bean.setLockerSize(DataUtility.getString(request.getParameter("lockerSize")));
		bean.setBranchName(DataUtility.getString(request.getParameter("branchName")));
		bean.setMonthlyRent(DataUtility.getDouble(request.getParameter("monthlyRent")));
		bean.setLockerStatus(DataUtility.getString(request.getParameter("lockerStatus")));
		return bean;

	}

	@Override
	public DigitalLockerModel getModel() {

		return new DigitalLockerModel();
	}

	@Override
	public String getView() {

		return ORSView.DIGITAL_LOCKER_LIST_VIEW;
	}

}
