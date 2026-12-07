package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj4.bean.LostAndFoundBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class LostAndFoundModel extends BaseModel<LostAndFoundBean> {

	@Override
	public long add(LostAndFoundBean bean) throws ApplicationException, DuplicateRecordException {

		LostAndFoundBean existBean = finedByName(bean.getItmeName());
		if (existBean != null) {

			throw new DuplicateRecordException("record already exist");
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
			pstmt.setString(2, bean.getItmeName());
			pstmt.setString(3, bean.getItemColor());
			pstmt.setString(4, bean.getLostLocation());
			pstmt.setDate(5, new java.sql.Date(bean.getLostDate().getTime()));
			pstmt.setString(6, bean.getContactNo());
			pstmt.setString(7, bean.getCreatedBy());
			pstmt.setString(8, bean.getModifiedBy());
			pstmt.setTimestamp(9, bean.getCreatedDatetime());
			pstmt.setTimestamp(10, bean.getModifiedDatetime());

			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("Record Inserted Successfully " + i);
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return Pk;
	}

	@Override
	public void update(LostAndFoundBean bean) throws ApplicationException, DuplicateRecordException {

		LostAndFoundBean existBean = finedByName(bean.getItmeName());
		if (existBean != null && bean.equals(existBean)) {

			throw new DuplicateRecordException("record already exist");
		}
		Connection conn = null;

		try {
			conn = JDBCDataSource.getConnection();

			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("update " + getTable()
					+ " set itme_name=?, item_color=?, lost_location=?, lost_date=?, contact_no=? where id=?");

			pstmt.setString(1, bean.getItmeName());
			pstmt.setString(2, bean.getItemColor());
			pstmt.setString(3, bean.getLostLocation());
			pstmt.setDate(4, new java.sql.Date(bean.getLostDate().getTime()));
			pstmt.setString(5, bean.getContactNo());
			pstmt.setString(6, bean.getCreatedBy());
			pstmt.setString(7, bean.getModifiedBy());
			pstmt.setTimestamp(8, bean.getCreatedDatetime());
			pstmt.setTimestamp(9, bean.getModifiedDatetime());
			pstmt.setLong(10, bean.getId());

			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("Record Updated Successfully " + i);

		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public String getWhereClause(LostAndFoundBean bean) {

		StringBuffer sql = new StringBuffer("");

		if (bean != null) {

			if (bean.getItmeName() != null && bean.getItmeName().length() > 0) {
				sql.append(" and itme_name like '" + bean.getItmeName() + "%'");
			}
			if (bean.getItemColor() != null && bean.getItemColor().length() > 0) {
				sql.append(" and item_color like '" + bean.getItemColor() + "%'");
			}
			if (bean.getLostLocation() != null && bean.getLostLocation().length() > 0) {
				sql.append(" and lost_location like '" + bean.getLostLocation() + "%'");
			}
			if (bean.getLostDate() != null) {

				sql.append(" and lost_date like '" + new java.sql.Date(bean.getLostDate().getTime()) + "%'");
			}
			if (bean.getContactNo() != null && bean.getContactNo().length() > 0) {

				sql.append(" and contact_number like '" + bean.getContactNo() + "%'");

			}
		}

		return sql.toString();
	}

	public LostAndFoundBean finedByName(String itemName) {

		LostAndFoundBean bean = findByUniqueColumn("itme_name", itemName);

		if (bean != null) {
			System.out.println("Item  is found");
		} else {
			System.out.println("Item Not found");
		}
		return bean;

	}

	@Override
	public String getTable() {

		return "lost_and_found";
	}

	@Override
	public LostAndFoundBean getBean() {

		return new LostAndFoundBean();
	}

}
