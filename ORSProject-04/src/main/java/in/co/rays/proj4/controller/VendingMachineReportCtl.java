package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.VendingMachineBean;
import in.co.rays.proj4.model.VendingMachineModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/ctl/VendingMachineReportCtl")
public class VendingMachineReportCtl extends BaseReportCtl<VendingMachineBean>{

	@Override
	public String getView() {
		
		return ORSView.VENDING_MACHIN_REPORT_VIEW;
	}

	@Override
	public String getCompiledReportKey() {
		
		return "VENDING_MACHIN_LIST_REPORT";
	}

	@Override
	public List<VendingMachineBean> getList() {

		VendingMachineBean bean = new VendingMachineBean();
		VendingMachineModel model = new VendingMachineModel();
		 
		  List<VendingMachineBean> list =  model.search(null, 1, 0);
		    
		return list;
	}

}
