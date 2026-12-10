package in.co.rays.proj4.bean;

import java.sql.ResultSet;
import java.util.Date;

public class FoodWasteBean extends BaseBean {

	private String foodName;
	private double quantityKg;
	private String pickupLocation;
	private Date expiryTime;
	private String donationStatus;

	public String getFoodName() {
		return foodName;
	}

	public void setFoodName(String foodName) {
		this.foodName = foodName;
	}

	public double getQuantityKg() {
		return quantityKg;
	}

	public void setQuantityKg(double quantityKg) {
		this.quantityKg = quantityKg;
	}

	public String getPickupLocation() {
		return pickupLocation;
	}

	public void setPickupLocation(String pickupLocation) {
		this.pickupLocation = pickupLocation;
	}

	public Date getExpiryTime() {
		return expiryTime;
	}

	public void setExpiryTime(Date expiryTime) {
		this.expiryTime = expiryTime;
	}

	public String getDonationStatus() {
		return donationStatus;
	}

	public void setDonationStatus(String donationStatus) {
		this.donationStatus = donationStatus;
	}

	@Override
	public String getValue() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setResultSet(ResultSet rs) {

		try {
			setFoodName(rs.getString("food_name"));
			setQuantityKg(rs.getDouble("quantity_kg"));
			setPickupLocation(rs.getString("pickup_location"));
			setExpiryTime(rs.getDate("expiry_time"));
			setDonationStatus(rs.getString("donation_status"));

		} catch (Exception e) {
			e.printStackTrace();
		}
		super.setResultSet(rs);
	}

}
