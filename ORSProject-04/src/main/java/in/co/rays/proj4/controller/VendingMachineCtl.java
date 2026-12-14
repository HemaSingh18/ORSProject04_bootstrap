package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.VendingMachineBean;
import in.co.rays.proj4.model.VendingMachineModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/VendingMachineCtl")
public class VendingMachineCtl extends BaseCtl<VendingMachineBean, VendingMachineModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("machineCode"))) {

			request.setAttribute("machineCode", "Machine Code");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("machineLocation"))) {

			request.setAttribute("machineLocation", "Machine Location is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("totalSlots"))) {

			request.setAttribute("totalSlots", "Total Slots is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("availableProducts"))) {

			request.setAttribute("availableProducts", "Available Products is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("machineStatus"))) {

			request.setAttribute("machineStatus", "Machine Status is required");
			pass = false;
		}
		return pass;
	}

	@Override
	protected VendingMachineBean populateBean(HttpServletRequest request) {

		VendingMachineBean bean = new VendingMachineBean();
		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setMachineCode(DataUtility.getString(request.getParameter("machineCode")));
		bean.setMachineLocation(DataUtility.getString(request.getParameter("machineLocation")));
		bean.setTotalSlots(DataUtility.getInt(request.getParameter("totalSlots")));
		bean.setAvailableProducts(DataUtility.getInt(request.getParameter("availableProducts")));
		bean.setMachineStatus(DataUtility.getString(request.getParameter("machineStatus")));

		populateDTO(bean, request);
		
		return bean;
	}

	@Override
	public VendingMachineModel getModel() {

		return new VendingMachineModel();
	}

	@Override
	public String getView() {

		return ORSView.VENDING_MACHINE_VIEW;
	}

}
