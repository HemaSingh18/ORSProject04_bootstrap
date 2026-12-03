package in.co.rays.proj4.bean;

import java.sql.ResultSet;
import java.util.Date;

import org.apache.log4j.Logger;

public class LostAndFoundBean extends BaseBean {

	private static Logger log = Logger.getLogger(LibraryBean.class);

	private String itmeName;
	private String itemColor;
	private String lostLocation;
	private Date lostDate;
	private String contactNo;

	public String getItmeName() {
		return itmeName;
	}

	public void setItmeName(String itmeName) {
		this.itmeName = itmeName;
	}

	public String getItemColor() {
		return itemColor;
	}

	public void setItemColor(String itemColor) {
		this.itemColor = itemColor;
	}

	public String getLostLocation() {
		return lostLocation;
	}

	public void setLostLocation(String lostLocation) {
		this.lostLocation = lostLocation;
	}

	public Date getLostDate() {
		return lostDate;
	}

	public void setLostDate(Date lostDate) {
		this.lostDate = lostDate;
	}

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	public void setResultSet(ResultSet rs) {

		if (rs == null) {
			log.warn("ResultSet is null in LostAndFoundBean");
		}
		try {

			setItmeName(rs.getString("itme_name"));
			setItemColor(rs.getString("item_color"));
			setLostLocation(rs.getString("lost_location"));
			setLostDate(rs.getDate("lost_date"));
			setContactNo(rs.getString("contact_number"));
           
		} catch (Exception e) {
			e.printStackTrace();
		}
		super.setResultSet(rs);
	}

	@Override
	public String getValue() {
		// TODO Auto-generated method stub
		return null;
	}

}
