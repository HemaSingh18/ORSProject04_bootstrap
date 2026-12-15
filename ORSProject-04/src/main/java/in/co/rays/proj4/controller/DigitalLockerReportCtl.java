package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.DigitalLockerBean;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/ctl/DigitalLockerReportCtl")
public class DigitalLockerReportCtl extends BaseReportCtl<DigitalLockerBean> {

	@Override
	public String getView() {

		return ORSView.DIGITAL_LOCKER_REPORT_VIEW;
	}

	@Override
	public String getCompiledReportKey() {

		return "DIGITAL_LOCKER_REPORT";
	}

	@Override
	public List<DigitalLockerBean> getList() {
		DigitalLockerBean bean = new DigitalLockerBean();
		DigitalLockerModel model = new DigitalLockerModel();

		List<DigitalLockerBean> list = model.search(null, 1, 0);

		return list;
	}

}
