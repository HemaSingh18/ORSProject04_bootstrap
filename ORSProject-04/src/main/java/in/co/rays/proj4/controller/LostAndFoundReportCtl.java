package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.LostAndFoundBean;
import in.co.rays.proj4.model.LostAndFoundModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/ctl/LostAndFoundReportCtl")
public class LostAndFoundReportCtl extends BaseReportCtl<LostAndFoundBean> {

	@Override
	public String getView() {

		return ORSView.LOST_AND_FOUND_REPORT_VIEW;
	}

	@Override
	public String getCompiledReportKey() {

		return "Lost_And_Found_List";
	}

	@Override
	public List<LostAndFoundBean> getList() {

		LostAndFoundModel model = new LostAndFoundModel();
		LostAndFoundBean bean = new LostAndFoundBean();

		List<LostAndFoundBean> list = model.search(bean, 1, 0);
		return list;
	}
}
