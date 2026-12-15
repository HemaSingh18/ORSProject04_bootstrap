package in.co.rays.proj4.bean;

import java.sql.ResultSet;
import java.sql.SQLException;

public class DigitalLockerBean extends BaseBean {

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
	public void setResultSet(ResultSet rs) {

		try {
			setLockerCode(rs.getString("locker_code"));
			setLockerSize(rs.getString("locker_size"));
			setBranchName(rs.getString("branch_name"));
			setMonthlyRent(rs.getDouble("monthly_rent"));
			setLockerStatus(rs.getString("locker_status"));

		} catch (SQLException e) {

			e.printStackTrace();
		}
		super.setResultSet(rs);
	}

	@Override
	public String getValue() {

		return null;
	}

}
