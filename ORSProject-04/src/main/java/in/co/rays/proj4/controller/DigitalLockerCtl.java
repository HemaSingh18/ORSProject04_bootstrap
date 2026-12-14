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

			request.setAttribute("lockerSize", "");
			pass = false;
		}
       if(DataValidator.isNull(request.getParameter("branchName"))) {
    	   
    	   request.setAttribute("branchName", "");
    	   pass = false;
       }
       if(DataValidator.isNull(request.getParameter("monthlyRent"))) {
    	   
    	   request.setAttribute("monthlyRent", "");
    	   pass = false;
       }
       if(DataValidator.isNull(request.getParameter("lockerStatus"))) {
    	   
    	   request.setAttribute("lockerStatus", "");
    	   pass = false;
       }
		return pass;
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
