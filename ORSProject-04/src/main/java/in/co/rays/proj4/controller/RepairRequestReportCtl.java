package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.RepairRequestBean;
import in.co.rays.proj4.model.RepairRequestModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/ctl/RepairRequestReportCtl")
public class RepairRequestReportCtl extends BaseReportCtl<RepairRequestBean> {

	@Override
	public String getView() {

		return ORSView.REPAIR_REQUEST_REPORT_VIEW;
	}

	@Override
	public String getCompiledReportKey() {

		return "REPAIE_REQUEST_LIST";
	}

	@Override
	public List<RepairRequestBean> getList() {

		RepairRequestBean bean = new RepairRequestBean();
		RepairRequestModel model = new RepairRequestModel();

		List<RepairRequestBean> list = model.search(bean, 1, 0);
		return list;
	}

}
