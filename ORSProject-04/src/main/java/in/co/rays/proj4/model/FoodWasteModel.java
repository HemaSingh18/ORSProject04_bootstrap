package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj4.bean.DigitalLockerBean;
import in.co.rays.proj4.bean.FoodWasteBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class FoodWasteModel extends BaseModel<FoodWasteBean> {

	@Override
	public long add(FoodWasteBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		FoodWasteBean existbean = findByPickupLocation(bean.getPickupLocation());

		if (existbean != null) {

			throw new DuplicateRecordException("record already exist..");
		}
		long Pk = 0;

		try {
			Pk = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(? , ?, ?, ?, ?, ?, ?, ?, ?, ?)");
			pstmt.setLong(1, Pk);
			pstmt.setString(2, bean.getFoodName());
			pstmt.setDouble(3, bean.getQuantityKg());
			pstmt.setString(4, bean.getPickupLocation());
			pstmt.setDate(5, new java.sql.Date(bean.getExpiryTime().getTime()));
			pstmt.setString(6, bean.getDonationStatus());
			pstmt.setString(7, bean.getCreatedBy());
			pstmt.setString(8, bean.getModifiedBy());
			pstmt.setTimestamp(9, bean.getCreatedDatetime());
			pstmt.setTimestamp(10, bean.getModifiedDatetime());

			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("Add data succsessfuly " + i);
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return Pk;
	}

	@Override
	public void update(FoodWasteBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		FoodWasteBean existbean = findByPickupLocation(bean.getPickupLocation());

		if (existbean != null && existbean.getId() != bean.getId()) {

			throw new DuplicateRecordException("record already exist..");
		}
		long Pk = 0;

		try {
			Pk = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("update " + getTable()
					+ " SET food_name=? , quantity_kg=?, pickup_location=?, expiry_time=?, donation_status=? where id= ?");

			pstmt.setString(1, bean.getFoodName());
			pstmt.setDouble(2, bean.getQuantityKg());
			pstmt.setString(3, bean.getPickupLocation());
			pstmt.setDate(4, new java.sql.Date(bean.getExpiryTime().getTime()));
			pstmt.setString(5, bean.getDonationStatus());
			pstmt.setLong(6, bean.getId());
			int i = pstmt.executeUpdate();
			conn.commit();

			System.out.println("Update data succsessfuly " + i);
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

	}

	@Override
	public String getWhereClause(FoodWasteBean bean) {

		StringBuffer sql = new StringBuffer("");
		if (bean != null) {
			if (bean.getFoodName() != null && bean.getFoodName().length() > 0) {

				sql.append(" and food_name like '" + bean.getFoodName() + "%'");
			}
			if (bean.getQuantityKg() > 0) {

				sql.append(" and quantity_kg = " + bean.getQuantityKg());
			}
			if (bean.getPickupLocation() != null && bean.getPickupLocation().length() > 0) {

				sql.append(" and pickup_location like '" + bean.getPickupLocation() + "%'");
			}
			if (bean.getExpiryTime() != null) {

				sql.append(" and expiry_time like '" + new java.sql.Date(bean.getExpiryTime().getTime()) + "%'");
			}
			if (bean.getDonationStatus() != null && bean.getDonationStatus().length() > 0) {

				sql.append(" and donation_status like '" + bean.getDonationStatus() + "%'");
			}
		}
		return sql.toString();
	}

	@Override
	public String getTable() {

		return "st_food_waste";
	}

	@Override
	public FoodWasteBean getBean() {

		return new FoodWasteBean();
	}

	public FoodWasteBean findByPickupLocation(String pickupLocation) {

		FoodWasteBean bean = findByUniqueColumn("pickupLocation", pickupLocation);

		return bean;
	}
}
