package in.co.rays.proj4.bean;

import java.sql.ResultSet;
import java.sql.SQLException;

public class RepairRequestBean extends BaseBean {

	private String deviceName;
	private String deviceBrand;
	private String problemDescription;
	private double repairCost;
	private String repairStatus;

	public String getDeviceName() {
		return deviceName;
	}

	public void setDeviceName(String deviceName) {
		this.deviceName = deviceName;
	}

	public String getDeviceBrand() {
		return deviceBrand;
	}

	public void setDeviceBrand(String deviceBrand) {
		this.deviceBrand = deviceBrand;
	}

	public String getProblemDescription() {
		return problemDescription;
	}

	public void setProblemDescription(String problemDescription) {
		this.problemDescription = problemDescription;
	}

	public double getRepairCost() {
		return repairCost;
	}

	public void setRepairCost(double repairCost) {
		this.repairCost = repairCost;
	}

	public String getRepairStatus() {
		return repairStatus;
	}

	public void setRepairStatus(String repairStatus) {
		this.repairStatus = repairStatus;
	}

	@Override
	public String getValue() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setResultSet(ResultSet rs) {

		try {

			setDeviceName(rs.getString("DEVICE_NAME"));

			setDeviceBrand(rs.getString("DEVICE_BRAND"));

			setProblemDescription(rs.getString("PROBLEM_DESCRIPTION"));

			setRepairCost(rs.getDouble("REPAIR_COST"));

			setRepairStatus(rs.getString("REPAIR_STATUS"));

		} catch (Exception e) {

			e.printStackTrace();
		}
		super.setResultSet(rs);
	}

}
