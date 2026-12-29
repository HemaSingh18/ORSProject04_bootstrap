package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.RepairRequestBean;
import in.co.rays.proj4.model.RepairRequestModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/RepairRequestCtl")
public class RepairRequestCtl extends BaseCtl<RepairRequestBean, RepairRequestModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("deviceName"))) {

			request.setAttribute("deviceName", "divice name is required");
			pass = false;

		} else if (!DataValidator.isName(request.getParameter("deviceName"))) {

			request.setAttribute("deviceName", "divice name must alphabet");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("deviceBrand"))) {

			request.setAttribute("deviceBrand", "divice brand is required");
			pass = false;

		} else if (!DataValidator.isName(request.getParameter("deviceBrand"))) {

			request.setAttribute("deviceBrand", "divice brand must alphabet");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("problemDescription"))) {

			request.setAttribute("problemDescription", "problem description is required");
			pass = false;

		} else if (!DataValidator.isName(request.getParameter("problemDescription"))) {

			request.setAttribute("problemDescription", "problem description must be alphabet");
			pass = false;

		}
		if (DataValidator.isNull(request.getParameter("repairCost"))) {

			request.setAttribute("repairCost", "repair cost is required");
			pass = false;

		} else if (!DataValidator.isDouble(request.getParameter("repairCost"))) {

			request.setAttribute("repairCost", "repair cost is invalid");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("repairStatus"))) {

			request.setAttribute("repairStatus", "repair status is required");
			pass = false;

		} else if (!DataValidator.isName(request.getParameter("repairStatus"))) {

			request.setAttribute("repairStatus", "repair status is invalid");
			pass = false;
		}
		return pass;
	}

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

		return ORSView.REPAIR_REQUEST_VIEW;
	}

}
