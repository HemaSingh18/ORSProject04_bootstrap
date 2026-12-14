package in.co.rays.proj4.bean;

public class DigitalLockerBean extends BaseBean{

	private String lockerCode;
	private String lockerSize;
	private String branchName;
	private double monthlyRent;
	private String lockerStatus;
	
	
	
	public String getLockerCode() {
		return lockerCode;
	}



	public void setLockerCode(String lockerCode) {
		this.lockerCode = lockerCode;
	}



	public String getLockerSize() {
		return lockerSize;
	}



	public void setLockerSize(String lockerSize) {
		this.lockerSize = lockerSize;
	}



	public String getBranchName() {
		return branchName;
	}



	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}



	public double getMonthlyRent() {
		return monthlyRent;
	}



	public void setMonthlyRent(double monthlyRent) {
		this.monthlyRent = monthlyRent;
	}



	public String getLockerStatus() {
		return lockerStatus;
	}



	public void setLockerStatus(String lockerStatus) {
		this.lockerStatus = lockerStatus;
	}



	@Override
	public String getValue() {
		
		return null;
	}

}
