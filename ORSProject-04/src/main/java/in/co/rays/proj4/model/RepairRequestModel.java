package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj4.bean.RepairRequestBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class RepairRequestModel extends BaseModel<RepairRequestBean> {

	@Override
	public long add(RepairRequestBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		RepairRequestBean existbean = findbydevicename(bean.getDeviceName());

		if (existbean != null) {

			throw new DuplicateRecordException("Device name already exist..");
		}
		long PK = 0;
		try {
			PK = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " value(?,?,?,?,?,?,?,?,?,?)");

			pstmt.setLong(1, PK);
			pstmt.setString(2, bean.getDeviceName());
			pstmt.setString(3, bean.getDeviceBrand());
			pstmt.setString(4, bean.getProblemDescription());
			pstmt.setDouble(5, bean.getRepairCost());
			pstmt.setString(6, bean.getRepairStatus());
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
	public void update(RepairRequestBean bean) throws ApplicationException, DuplicateRecordException {

		RepairRequestBean existbean = findbydevicename(bean.getDeviceName());

		if (existbean != null && existbean.getId() != bean.getId()) {

			throw new DuplicateRecordException("Device name already exist..");
		}
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("update " + getTable()
					+ " SET DEVICE_NAME=?, DEVICE_BRAND=?, PROBLEM_DESCRIPTION=?, REPAIR_COST=?, REPAIR_STATUS=? where id = ?");
			pstmt.setString(1, bean.getDeviceName());
			pstmt.setString(2, bean.getDeviceBrand());
			pstmt.setString(3, bean.getProblemDescription());
			pstmt.setDouble(4, bean.getRepairCost());
			pstmt.setString(5, bean.getRepairStatus());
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
	public String getWhereClause(RepairRequestBean bean) {

		StringBuffer sql = new StringBuffer("");
		if (bean != null) {
			if (bean.getDeviceName() != null && bean.getDeviceName().length() > 0) {
				sql.append(" and DEVICE_NAME like '" + bean.getDeviceName() + "%'");
			}
			if (bean.getDeviceBrand() != null && bean.getDeviceBrand().length() > 0) {
				sql.append(" and DEVICE_BRAND like '" + bean.getDeviceBrand() + "%'");
			}
			if (bean.getProblemDescription() != null && bean.getProblemDescription().length() > 0) {
				sql.append(" and PROBLEM_DESCRIPTION like '" + bean.getProblemDescription() + "%'");
			}
			if (bean.getRepairCost() > 0) {
				sql.append(" and REPAIR_COST = " + bean.getRepairCost());
			}
			if (bean.getRepairStatus() != null && bean.getRepairStatus().length() > 0) {
				sql.append(" and REPAIR_STATUS like '" + bean.getRepairStatus());
			}
		}
		return sql.toString();
	}

	@Override
	public String getTable() {

		return "st_device";
	}

	@Override
	public RepairRequestBean getBean() {

		return new RepairRequestBean();
	}

	public RepairRequestBean findbydevicename(String deviceName) {

		RepairRequestBean bean = findByUniqueColumn("deviceName", deviceName);
		return bean;
	}
}