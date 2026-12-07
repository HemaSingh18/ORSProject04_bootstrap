package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj4.bean.PetAdoptionBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class PetAdoptionModel extends BaseModel<PetAdoptionBean> {

	@Override
	public long add(PetAdoptionBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		long Pk = 0;

		try {
			Pk = nextPk();
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement ps = conn.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");
			ps.setLong(1, Pk);
			ps.setString(2, bean.getPetName());
			ps.setString(3, bean.getPetType());
			ps.setString(4, bean.getBreed());
			ps.setInt(5, bean.getAge());
			ps.setString(6, bean.getAdoptionStatus());
			ps.setString(7, bean.getCreatedBy());
			ps.setString(8, bean.getModifiedBy());
			ps.setTimestamp(9, bean.getCreatedDatetime());
			ps.setTimestamp(10, bean.getModifiedDatetime());

			int i = ps.executeUpdate();
			conn.commit();
			System.out.println("Add Data " + i);

		} catch (Exception e) {

			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return Pk;
	}

	@Override
	public void update(PetAdoptionBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement ps = conn.prepareStatement("update " + getTable()
					+ " SET pet_name = ?, pet_type = ?, breed = ?, age = ?, adoption_status = ? where id = ?");

			ps.setString(1, bean.getPetName());
			ps.setString(2, bean.getPetType());
			ps.setString(3, bean.getBreed());
			ps.setInt(4, bean.getAge());
			ps.setString(5, bean.getAdoptionStatus());
			/*
			 * ps.setString(6, bean.getCreatedBy()); ps.setString(7, bean.getModifiedBy());
			 * ps.setTimestamp(8, bean.getCreatedDatetime()); ps.setTimestamp(9,
			 * bean.getModifiedDatetime());
			 */ ps.setLong(6, bean.getId());

			int i = ps.executeUpdate();
			conn.commit();
			System.out.println("Update data " + i);
		} catch (Exception e) {

			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);

		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public String getWhereClause(PetAdoptionBean bean) {

		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getPetName() != null && bean.getPetName().length() > 0) {

				sql.append(" and pet_name like '" + bean.getPetName() + "%'");
			}
			if (bean.getPetType() != null && bean.getPetType().length() > 0) {

				sql.append(" and pet_type like '" + bean.getPetType() + "%'");

			}
			if (bean.getBreed() != null && bean.getBreed().length() > 0) {

				sql.append(" and breed like '" + bean.getBreed() + "%'");
			}
			if (bean.getAge() > 0) {

				sql.append(" and age =" + bean.getAge());
			}
			if (bean.getAdoptionStatus() != null && bean.getAdoptionStatus().length() > 0) {

				sql.append(" and adoption_status like'" + bean.getAdoptionStatus() + "%'");
			}
		}

		return sql.toString();
	}

	@Override
	public String getTable() {

		return "pet_adoption";
	}

	@Override
	public PetAdoptionBean getBean() {

		return new PetAdoptionBean();
	}

}
