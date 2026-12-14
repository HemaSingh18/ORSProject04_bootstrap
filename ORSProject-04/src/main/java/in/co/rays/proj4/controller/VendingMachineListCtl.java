package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.VendingMachineBean;
import in.co.rays.proj4.model.VendingMachineModel;
import in.co.rays.proj4.util.DataUtility;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
@WebServlet("/ctl/VendingMachineListCtl")
public class VendingMachineListCtl extends BaseListCtl<VendingMachineBean, VendingMachineModel>{

	
	@Override
	protected VendingMachineBean populateBean(HttpServletRequest request) {
		VendingMachineBean bean = new VendingMachineBean();
		
		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setMachineCode(DataUtility.getString(request.getParameter("machineCode")));
		bean.setMachineLocation(DataUtility.getString(request.getParameter("machineLocation")));
		bean.setTotalSlots(DataUtility.getInt(request.getParameter("totalSlots")));
		bean.setAvailableProducts(DataUtility.getInt(request.getParameter("availableProducts")));
		bean.setMachineStatus(DataUtility.getString(request.getParameter("machineStatus")));
		
		return bean;
	}
	
	@Override
	public VendingMachineModel getModel() {
		
		return new VendingMachineModel();
	}

	@Override
	public String getView() {

		return ORSView.VENDING_MACHINE_LIST_VIEW;
	}

}
