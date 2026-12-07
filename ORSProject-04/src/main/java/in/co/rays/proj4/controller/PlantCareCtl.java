package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.PlantCareBean;
import in.co.rays.proj4.model.PlantCareModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/PlantCareCtl")
public class PlantCareCtl extends BaseCtl<PlantCareBean, PlantCareModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("plantName"))) {

			request.setAttribute("plantName", "plant name is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("plantType"))) {

			request.setAttribute("plantType", "plant type is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("wateringInterval"))) {

			request.setAttribute("wateringInterval", "watering Interval is required");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("sunlightRequirement"))) {

			request.setAttribute("sunlightRequirement", "sunlight requirement");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("purchaseDate"))) {

			request.setAttribute("purchaseDate", "purchase date is required");
			pass = false;
		}
		return pass;
	}

	@Override
	protected PlantCareBean populateBean(HttpServletRequest request) {

		PlantCareBean bean = new PlantCareBean();

		bean.setId(DataUtility.getInt(request.getParameter("id")));
		bean.setPlantName(DataUtility.getString(request.getParameter("plantName")));
		bean.setPlantType(DataUtility.getString(request.getParameter("plantType")));
		bean.setWateringInterval(DataUtility.getInt(request.getParameter("wateringInterval")));
		bean.setSunlightRequirement(DataUtility.getString(request.getParameter("sunlightRequirement")));
		bean.setPurchaseDate(DataUtility.getDate(request.getParameter("purchaseDate")));

		populateDTO(bean, request);
		return bean;
	}

	@Override
	public PlantCareModel getModel() {

		return new PlantCareModel();
	}

	@Override
	public String getView() {

		return ORSView.PLANT_CARE_VIEW;
	}

}
