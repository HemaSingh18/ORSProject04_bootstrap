package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.DigitalLockerBean;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/DigitalLockerCtl")
public class DigitalLockerCtl extends BaseCtl<DigitalLockerBean, DigitalLockerModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("lockerCode"))) {

			request.setAttribute("lockerCode", "locker Code is required");
			pass = false;

		}
		if (DataValidator.isNull(request.getParameter("lockerSize"))) {

			request.setAttribute("lockerSize", "locker size is required");
			pass = false;
		}else if(!DataValidator.isName(request.getParameter("lockerSize"))) {
			
			request.setAttribute("lockerSize", "lockerSize is must be alphabetical");
			pass = false;
			
		}
		if (DataValidator.isNull(request.getParameter("branchName"))) {

			request.setAttribute("branchName", "branch name is required");
			pass = false;
			
		}else if(!DataValidator.isName(request.getParameter("branchName"))) {
			
			request.setAttribute("branchName", "branch Name is invalid");
			pass = false;
		}
		
		if (DataValidator.isNull(request.getParameter("monthlyRent"))) {

			request.setAttribute("monthlyRent", "monthly rent is required");
			pass = false;
			
		}else if(!DataValidator.isInteger(request.getParameter("monthlyRent"))) {
			
			request.setAttribute("monthlyRent", "monthly rent is must be numerical");
			pass = false;
		}
		
		if (DataValidator.isNull(request.getParameter("lockerStatus"))) {

			request.setAttribute("lockerStatus", "locker status is required");
			pass = false;
		} else if(!DataValidator.isName(request.getParameter("lockerStatus"))) {
			
			request.setAttribute("lockerStatus", "lockerStatus is invalid");
			pass = false;
		}
		return pass;
	}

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

		return ORSView.DIGITAL_LOCKER_VIEW;
	}

}
