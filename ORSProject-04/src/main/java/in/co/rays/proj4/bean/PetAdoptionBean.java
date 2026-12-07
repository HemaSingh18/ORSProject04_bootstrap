package in.co.rays.proj4.bean;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PetAdoptionBean extends BaseBean {

	private String petName;
	private String petType;
	private String breed;
	private int age;
	private String adoptionStatus;

	public String getPetName() {
		return petName;
	}

	public void setPetName(String petName) {
		this.petName = petName;
	}

	public String getPetType() {
		return petType;
	}

	public void setPetType(String petType) {
		this.petType = petType;
	}

	public String getBreed() {
		return breed;
	}

	public void setBreed(String breed) {
		this.breed = breed;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getAdoptionStatus() {
		return adoptionStatus;
	}

	public void setAdoptionStatus(String adoptionStatus) {
		this.adoptionStatus = adoptionStatus;
	}

	@Override
	public String getValue() {

		return null;
	}

	public void setResultSet(ResultSet rs) {

		try {
			setPetName(rs.getString("pet_name"));
			setPetType(rs.getString("pet_type"));
			setBreed(rs.getString("breed"));
			setAge(rs.getInt("age"));
			setAdoptionStatus(rs.getString("adoption_status"));

		} catch (Exception e) {

			e.printStackTrace();

		}
		super.setResultSet(rs);

	}

}
