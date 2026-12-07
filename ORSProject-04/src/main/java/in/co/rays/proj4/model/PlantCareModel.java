package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.PlantCareBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class PlantCareModel extends BaseModel<PlantCareBean> {

	@Override
	public long add(PlantCareBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		long PK = 0;
		try {
			PK = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " value(?,?,?,?,?,?,?,?,?,?)");

			pstmt.setLong(1, PK);
			pstmt.setString(2, bean.getPlantName());
			pstmt.setString(3, bean.getPlantType());
			pstmt.setInt(4, bean.getWateringInterval());
			pstmt.setString(5, bean.getSunlightRequirement());
			pstmt.setDate(6, new java.sql.Date(bean.getPurchaseDate().getTime()));
			pstmt.setString(7, bean.getCreatedBy());
			pstmt.setString(8, bean.getModifiedBy());
			pstmt.setTimestamp(9, bean.getCreatedDatetime());
			pstmt.setTimestamp(10, bean.getModifiedDatetime());
			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("add data sucssesfully.." + i);

		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return PK;
	}

	@Override
	public void update(PlantCareBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("update " + getTable()
					+ " SET plant_name=?, plant_type=?, watering_interval=?, sunlight_requirement=?, purchase_date=? where id = ?");
			pstmt.setString(1, bean.getPlantName());
			pstmt.setString(2, bean.getPlantType());
			pstmt.setInt(3, bean.getWateringInterval());
			pstmt.setString(4, bean.getSunlightRequirement());
			pstmt.setDate(5, new java.sql.Date(bean.getPurchaseDate().getTime()));
			pstmt.setLong(6, bean.getId());
			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("Updated Successfully " + i);
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
			;
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public String getWhereClause(PlantCareBean bean) {

		StringBuffer sql = new StringBuffer("");
		if (bean != null) {
			if (bean.getPlantName() != null && bean.getPlantName().length() > 0) {
				sql.append(" and plant_name like '" + bean.getPlantName() + "%'");
			}
			if (bean.getPlantType() != null && bean.getPlantType().length() > 0) {
				sql.append(" and plant_type like '" + bean.getPlantType() + "%'");
			}
			if (bean.getWateringInterval() > 0) {
				sql.append(" and watering_interval like '" + bean.getWateringInterval() + "%'");
			}
			if (bean.getSunlightRequirement() != null && bean.getSunlightRequirement().length() > 0) {
				sql.append(" and sunlight_requirement like '" + bean.getSunlightRequirement() + "%'");
			}
			if (bean.getPurchaseDate() != null) {
				sql.append(" and purchase_date like '" + new java.sql.Date(bean.getPurchaseDate().getTime()));
			}
		}
		return sql.toString();
	}

	@Override
	public String getTable() {

		return "st_plant_care";
	}

	@Override
	public PlantCareBean getBean() {

		return new PlantCareBean();
	}

}
