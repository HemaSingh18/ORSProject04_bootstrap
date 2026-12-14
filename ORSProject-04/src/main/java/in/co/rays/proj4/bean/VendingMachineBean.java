package in.co.rays.proj4.bean;

import java.sql.ResultSet;

public class VendingMachineBean extends BaseBean{

	private String machineCode;
	private String machineLocation;
	private int totalSlots;
	private int availableProducts;
	private String machineStatus;
	
	public String getMachineCode() {
		return machineCode;
	}
	public void setMachineCode(String machineCode) {
		this.machineCode = machineCode;
	}
	public String getMachineLocation() {
		return machineLocation;
	}
	public void setMachineLocation(String machineLocation) {
		this.machineLocation = machineLocation;
	}
	public int getTotalSlots() {
		return totalSlots;
	}
	public void setTotalSlots(int totalSlots) {
		this.totalSlots = totalSlots;
	}
	public int getAvailableProducts() {
		return availableProducts;
	}
	public void setAvailableProducts(int availableProducts) {
		this.availableProducts = availableProducts;
	}
	public String getMachineStatus() {
		return machineStatus;
	}
	public void setMachineStatus(String machineStatus) {
		this.machineStatus = machineStatus;
	}
	
	public void setResultSet(ResultSet rs) {
		
		try {
		setMachineCode(rs.getString("machine_code"));
		setMachineLocation(rs.getString("machine_location"));
		setTotalSlots(rs.getInt("total_slots"));
		setAvailableProducts(rs.getInt("available_products"));
		setMachineStatus(rs.getString("machine_status"));
		}catch(Exception e) {
			
			e.printStackTrace();
		}
		super.setResultSet(rs);
		
	}
	@Override
	public String getValue() {
		
		return null;
	}
	
	
}
