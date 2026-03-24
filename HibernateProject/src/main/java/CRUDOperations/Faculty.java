package CRUDOperations;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="faculty_details")
public class Faculty {
	@Id
	@Column(name="faculty_id",length=10)
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="faculty_name",nullable=false,length=25)
	private String name;
	@Column(name="faculty_department",nullable=false,length=25)
	private String department;
	@Column(name="faculty_gender",nullable=false,length=10)
	private String gender;
	@Column(name="faculty_salary",nullable=false,length=25)
	private double salary;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public void setSalary(double salary) {
		this.salary=salary;
	}
	@Override
	public String toString() {
		return "Faculty [id=" + id + ", name=" + name + ", department=" + department + ", gender=" + gender + "]";
	}
}
