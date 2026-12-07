package in.co.rays.proj4.bean;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class PlantCareBean extends BaseBean {

	private String plantName;
	private String plantType;
	private int wateringInterval;
	private String sunlightRequirement;
	private Date purchaseDate;

	public String getPlantName() {
		return plantName;
	}

	public void setPlantName(String plantName) {
		this.plantName = plantName;
	}

	public String getPlantType() {
		return plantType;
	}

	public void setPlantType(String plantType) {
		this.plantType = plantType;
	}

	public int getWateringInterval() {
		return wateringInterval;
	}

	public void setWateringInterval(int wateringInterval) {
		this.wateringInterval = wateringInterval;
	}

	public String getSunlightRequirement() {
		return sunlightRequirement;
	}

	public void setSunlightRequirement(String sunlightRequirement) {
		this.sunlightRequirement = sunlightRequirement;
	}

	public Date getPurchaseDate() {
		return purchaseDate;
	}

	public void setPurchaseDate(Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}

	@Override
	public String getValue() {
		return null;
	}

	public void setResultSet(ResultSet rs) {

		try {
			setPlantName(rs.getString("plant_name"));
			setPlantType(rs.getString("plant_type"));
			setWateringInterval(rs.getInt("watering_interval"));
			setSunlightRequirement(rs.getString("sunlight_requirement"));
			setPurchaseDate(rs.getDate("purchase_date"));

		} catch (SQLException e) {
			e.printStackTrace();
		}
		super.setResultSet(rs);
	}

}
