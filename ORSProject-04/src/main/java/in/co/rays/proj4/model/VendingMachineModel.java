package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj4.bean.VendingMachineBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class VendingMachineModel extends BaseModel<VendingMachineBean> {

	@Override
	public long add(VendingMachineBean bean) throws ApplicationException, DuplicateRecordException {

		VendingMachineBean existbean = findBymachineCode(bean.getMachineCode());
		if (existbean != null) {

			throw new DuplicateRecordException("Record already exist..");
		}
		Connection conn = null;
		long Pk = 0;

		try {
			Pk = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			pstmt.setLong(1, Pk);
			pstmt.setString(2, bean.getMachineCode());
			pstmt.setString(3, bean.getMachineLocation());
			pstmt.setInt(4, bean.getTotalSlots());
			pstmt.setInt(5, bean.getAvailableProducts());
			pstmt.setString(6, bean.getMachineStatus());
			pstmt.setString(7, bean.getCreatedBy());
			pstmt.setString(8, bean.getModifiedBy());
			pstmt.setTimestamp(9, bean.getCreatedDatetime());
			pstmt.setTimestamp(10, bean.getModifiedDatetime());

			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("Add data succssefully ...  " + i);

		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return Pk;
	}

	@Override
	public void update(VendingMachineBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		VendingMachineBean existbean = findBymachineCode(bean.getMachineCode());

		if (existbean != null && bean.getId() != existbean.getId()) {

			throw new DuplicateRecordException("record already exist ");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("update " + getTable()
					+ " SET machine_code=?, machine_location=?, total_slots=?, available_products=?, machine_status=? where id =?");

			pstmt.setString(1, bean.getMachineCode());
			pstmt.setString(2, bean.getMachineLocation());
			pstmt.setInt(3, bean.getTotalSlots());
			pstmt.setInt(4, bean.getAvailableProducts());
			pstmt.setString(5, bean.getMachineStatus());
			pstmt.setLong(6, bean.getId());

			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("update data " + i);
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public String getWhereClause(VendingMachineBean bean) {

		StringBuffer sql = new StringBuffer("");

		if (bean != null) {

			if (bean.getMachineCode() != null && bean.getMachineCode().length() > 0) {

				sql.append(" and machine_code like '" + bean.getMachineCode() + "%'");
			}
			if (bean.getMachineLocation() != null && bean.getMachineLocation().length() > 0) {

				sql.append(" and machine_location like '" + bean.getMachineLocation() + "%'");
			}
			if (bean.getTotalSlots() > 0) {

				sql.append(" and total_slots =" + bean.getTotalSlots());
			}
			if (bean.getAvailableProducts() > 0) {

				sql.append(" and available_products like '" + bean.getAvailableProducts() + "%'");
			}
			if (bean.getMachineStatus() != null && bean.getMachineStatus().length() > 0) {

				sql.append(" and machine_status like '" + bean.getMachineStatus() + "%'");
			}
		}
		return sql.toString();
	}

	@Override
	public String getTable() {

		return "st_vending_machine";
	}

	@Override
	public VendingMachineBean getBean() {

		return new VendingMachineBean();
	}

	public VendingMachineBean findBymachineCode(String machineCode) {

		VendingMachineBean vbean = findByUniqueColumn("machine_code", machineCode);

		return vbean;

	}

}
