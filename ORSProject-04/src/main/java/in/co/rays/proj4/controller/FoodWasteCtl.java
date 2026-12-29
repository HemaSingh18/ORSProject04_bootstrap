package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.FoodWasteBean;
import in.co.rays.proj4.model.FoodWasteModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/FoodWasteCtl")
public class FoodWasteCtl extends BaseCtl<FoodWasteBean, FoodWasteModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("foodName"))) {

			request.setAttribute("foodName", "food name is required");
			pass = false;
		}else if(!DataValidator.isName(request.getParameter("foodName"))) {
			
			request.setAttribute("foodName", "food name is must alphabetical");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("quantityKg"))) {

			request.setAttribute("quantityKg", "quantity kg is required");
			pass = false;
		}else if(!DataValidator.isDouble(request.getParameter("quantityKg"))){
			
			request.setAttribute("quantityKg", "quantity kg is invalid");
			pass = false;
		}
		
		if (DataValidator.isNull(request.getParameter("pickupLocation"))) {

			request.setAttribute("pickupLocation", "pickup location is required");
			pass = false;
		}else if(!DataValidator.isName(request.getParameter("pickupLocation"))) {
			
			request.setAttribute("pickupLocation", "pickup location is invalid");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("expiryTime"))) {

			request.setAttribute("expiryTime", "expiry time is required");
			pass = false;
		}else if(!DataValidator.isDate(request.getParameter("expiryTime"))) {
			
			request.setAttribute("expiryTime", "expiry time is invalid");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("donationStatus"))) {

			request.setAttribute("donationStatus", "donation status is required");
			pass = false;
		}else if(!DataValidator.isName(request.getParameter("donationStatus"))) {
			
			request.setAttribute("donationStatus", "donation status is invalid");
			pass = false;
		}
		return pass;
	}

	@Override
	protected FoodWasteBean populateBean(HttpServletRequest request) {

		FoodWasteBean bean = new FoodWasteBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setFoodName(DataUtility.getString(request.getParameter("foodName")));
		bean.setQuantityKg(DataUtility.getDouble(request.getParameter("quantityKg")));
		bean.setPickupLocation(DataUtility.getString(request.getParameter("pickupLocation")));
		bean.setExpiryTime(DataUtility.getDate(request.getParameter("expiryTime")));
		bean.setDonationStatus(DataUtility.getString(request.getParameter("donationStatus")));

		populateDTO(bean, request);
		return bean;
	}

	@Override
	public FoodWasteModel getModel() {

		return new FoodWasteModel();
	}

	@Override
	public String getView() {

		return ORSView.FOOD_WASTE_VIEW;
	}

}
