package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.FoodWasteBean;
import in.co.rays.proj4.model.FoodWasteModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/ctl/FoodWasteReportCtl")
public class FoodWasteReportCtl extends BaseReportCtl<FoodWasteBean> {

	@Override
	public String getView() {

		return ORSView.FOOD_WASTE_REPORT_VIEW;
	}

	@Override
	public String getCompiledReportKey() {

		return "FOOD_WASTE_REPORT";
	}

	@Override
	public List<FoodWasteBean> getList() {

		FoodWasteBean bean = new FoodWasteBean();
		FoodWasteModel model = new FoodWasteModel();

		List<FoodWasteBean> list = model.search(bean, 1, 0);
		
		return list;
	}

}
