package in.co.rays.proj4.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj4.bean.DigitalLockerBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.model.BaseModel;
import in.co.rays.proj4.util.JDBCDataSource;

public class DigitalLockerModel extends BaseModel<DigitalLockerBean> {

	@Override
	public long add(DigitalLockerBean bean) throws ApplicationException, DuplicateRecordException {

		DigitalLockerBean existbean = findByLockerCode(bean.getLockerCode());

		if (existbean != null) {

			throw new DuplicateRecordException("record already exist..");
		}

		Connection conn = null;
		long PK = 0;

		try {
			PK = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values( ?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, nextPk());
			pstmt.setString(2, bean.getLockerCode());
			pstmt.setString(3, bean.getLockerSize());
			pstmt.setString(4, bean.getBranchName());
			pstmt.setDouble(5, bean.getMonthlyRent());
			pstmt.setString(6, bean.getLockerStatus());
			pstmt.setString(7, bean.getCreatedBy());
			pstmt.setString(8, bean.getModifiedBy());
			pstmt.setTimestamp(9, bean.getCreatedDatetime());
			pstmt.setTimestamp(10, bean.getModifiedDatetime());

			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("insert data successfully " + i);

		} catch (Exception e) {

			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {

			JDBCDataSource.closeConnection(conn);
		}
		return PK;
	}

	@Override
	public void update(DigitalLockerBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;

		DigitalLockerBean existbean = findByLockerCode(bean.getLockerCode());

		if (existbean != null && existbean.getId() != bean.getId()) {

			throw new DuplicateRecordException("record already exist..");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(" update " + getTable()
					+ " SET locker_code=?, locker_size=?, branch_name=?, monthly_rent=?, locker_status=? where id=?");

			pstmt.setString(1, bean.getLockerCode());
			pstmt.setString(2, bean.getLockerSize());
			pstmt.setString(3, bean.getBranchName());
			pstmt.setDouble(4, bean.getMonthlyRent());
			pstmt.setString(5, bean.getLockerStatus());
			pstmt.setLong(6, bean.getId());

			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("update data successfully " + i);

		} catch (Exception e) {

			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {

			JDBCDataSource.closeConnection(conn);
		}

	}

	@Override
	public String getWhereClause(DigitalLockerBean bean) {

		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getLockerCode() != null && bean.getLockerCode().length() > 0) {
				sql.append(" and locker_code like '" + bean.getLockerCode() + "%'");
			}
			if (bean.getLockerSize() != null && bean.getLockerSize().length() > 0) {

				sql.append(" and locker_size like '" + bean.getLockerSize() + "%'");
			}
			if (bean.getBranchName() != null && bean.getBranchName().length() > 0) {

				sql.append(" and branch_name like '" + bean.getBranchName() + "%'");
			}
			if (bean.getMonthlyRent() > 0) {

				sql.append(" and monthly_rent =" + bean.getMonthlyRent());
			}
			if (bean.getLockerStatus() != null && bean.getLockerStatus().length() > 0) {

				sql.append(" and locker_status like '" + bean.getLockerStatus() + "%'");
			}
		}
		return sql.toString();
	}

	@Override
	public String getTable() {

		return "digital_locker";
	}

	@Override
	public DigitalLockerBean getBean() {

		return new DigitalLockerBean();
	}

	public DigitalLockerBean findByLockerCode(String lockerCode) {

		DigitalLockerBean bean = findByUniqueColumn("locker_code", lockerCode);

		return bean;
	}

}
