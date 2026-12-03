package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.LostAndFoundBean;
import in.co.rays.proj4.model.LostAndFoundModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/LostAndFoundCtl")
public class LostAndFoundCtl extends BaseCtl<LostAndFoundBean, LostAndFoundModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {

		boolean pass = true;
		if (DataValidator.isNull(request.getParameter("itmeName"))) {
			request.setAttribute("itmeName", "item name is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("itemColor"))) {

			request.setAttribute("itemColor", "item color is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("lostLocation"))) {

			request.setAttribute("lostLocation", "lost location is required");
		}
		if (DataValidator.isNull(request.getParameter("lostDate"))) {

			request.setAttribute("lostDate", "lost date is required");
		}
		if (DataValidator.isNull(request.getParameter("contactNo"))) {
			request.setAttribute("contactNo", "contact number is required");
		}

		return pass;
	}

	@Override
	protected LostAndFoundBean populateBean(HttpServletRequest request) {

		LostAndFoundBean bean = new LostAndFoundBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setItmeName(DataUtility.getString(request.getParameter("itmeName")));
		bean.setItemColor(DataUtility.getString(request.getParameter("itemColor")));
		bean.setLostLocation(DataUtility.getString(request.getParameter("lostLocation")));
		bean.setLostDate(DataUtility.getDate(request.getParameter("lostDate")));
		bean.setContactNo(DataUtility.getString(request.getParameter("contactNo")));

		populateDTO(bean, request);

		return bean;
	}

	@Override
	public LostAndFoundModel getModel() {

		return new LostAndFoundModel();
	}

	@Override
	public String getView() {

		return ORSView.LOST_AND_FOUNT_VIEW;
	}

}
