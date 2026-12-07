package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.PetAdoptionBean;
import in.co.rays.proj4.model.PetAdoptionModel;
import in.co.rays.proj4.util.DataUtility;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/PetAdoptionListCtl")
public class PetAdoptionListCtl extends BaseListCtl<PetAdoptionBean, PetAdoptionModel> {

	@Override
	protected PetAdoptionBean populateBean(HttpServletRequest request) {

		PetAdoptionBean bean = new PetAdoptionBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setPetName(DataUtility.getString(request.getParameter("petName")));
		bean.setPetType(DataUtility.getString(request.getParameter("petType")));
		bean.setBreed(DataUtility.getString(request.getParameter("breed")));
		bean.setAge(DataUtility.getInt(request.getParameter("age")));
		bean.setAdoptionStatus(DataUtility.getString(request.getParameter("adoptionStatus")));
		return bean;
	}

	@Override
	public PetAdoptionModel getModel() {
		return new PetAdoptionModel();
	}

	@Override
	public String getView() {
		return ORSView.PET_ADOPTION_LIST_VIEW;
	}

}
