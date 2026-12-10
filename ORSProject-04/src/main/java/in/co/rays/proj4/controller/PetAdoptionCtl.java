package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.PetAdoptionBean;
import in.co.rays.proj4.model.PetAdoptionModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/PetAdoptionCtl")
public class PetAdoptionCtl extends BaseCtl<PetAdoptionBean, PetAdoptionModel> {

	@Override
	protected boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("petName"))) {

			request.setAttribute("petName", "pet name is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("petType"))) {

			request.setAttribute("petType", "pet type is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("breed"))) {

			request.setAttribute("breed", "breed is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("age"))) {

			request.setAttribute("age", "age is required");

			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("adoptionStatus"))) {

			request.setAttribute("adoptionStatus", "adoption status required");

			pass = false;
		}
		return pass;
	}

	@Override
	protected PetAdoptionBean populateBean(HttpServletRequest request) {

		PetAdoptionBean bean = new PetAdoptionBean();
		bean.setId(DataUtility.getLong(request.getParameter("id")));
		bean.setPetName(DataUtility.getString(request.getParameter("petName")));
		bean.setPetType(DataUtility.getString(request.getParameter("petType")));
		bean.setBreed(DataUtility.getString(request.getParameter("breed")));
		bean.setAge(DataUtility.getInt(request.getParameter("age")));
		bean.setAdoptionStatus(DataUtility.getString(request.getParameter("adoptionStatus")));

		populateDTO(bean, request);
		return bean;
	}

	@Override
	public PetAdoptionModel getModel() {

		return new PetAdoptionModel();
	}

	@Override
	public String getView() {

		return ORSView.PET_ADOPTION_VIEW;
	}

}
