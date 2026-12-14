package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.DigitalLockerBean;

public class DigitalLockerListCtl extends BaseListCtl<DigitalLockerBean, DigitalLockerModel>{

	@Override
	public DigitalLockerModel getModel() {
		// TODO Auto-generated method stub
		return new DigitalLockerModel();
	}

	@Override
	public String getView() {
		
		return null;
	}

}
