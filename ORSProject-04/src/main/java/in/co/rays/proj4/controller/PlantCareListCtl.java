package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.PlantCareBean;
import in.co.rays.proj4.model.PlantCareModel;
import in.co.rays.proj4.util.DataUtility;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/PlantCareListCtl")
public class PlantCareListCtl extends BaseListCtl<PlantCareBean, PlantCareModel> {

	@Override
	protected PlantCareBean populateBean(HttpServletRequest request) {

		PlantCareBean bean = new PlantCareBean();
		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setPlantName(DataUtility.getString(request.getParameter("plantName")));
		bean.setPlantType(DataUtility.getString(request.getParameter("plantType")));
		bean.setWateringInterval(DataUtility.getInt(request.getParameter("wateringInterval")));
		bean.setSunlightRequirement(DataUtility.getString(request.getParameter("sunlightRequirement")));
		bean.setPurchaseDate(DataUtility.getDate(request.getParameter("purchaseDate")));

		return bean;
	}

	@Override
	public PlantCareModel getModel() {
		return new PlantCareModel();
	}

	@Override
	public String getView() {

		return ORSView.PLANT_CARE_LIST_VIEW;
	}

}
