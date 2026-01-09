package com.project1.Hibernate1;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "user_table")
public class User {
	@Id
	@Column(name ="user_id")
	private Integer uId;
	@Column(name ="use_name")
	private String uName;
	@Column(name ="user_dept")
	private String uDept;
	@Column(name ="user_salary")
	private Double usalary;
	@Column(name ="user_phoneNo")
	private Long uphNo;
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	public User(Integer uId, String uName, String uDept, Double usalary, Long uphNo) {
		super();
		this.uId = uId;
		this.uName = uName;
		this.uDept = uDept;
		this.usalary = usalary;
		this.uphNo = uphNo;
	}
	public Integer getuId() {
		return uId;
	}
	public void setuId(Integer uId) {
		this.uId = uId;
	}
	public String getuName() {
		return uName;
	}
	public void setuName(String uName) {
		this.uName = uName;
	}
	public String getuDept() {
		return uDept;
	}
	public void setuDept(String uDept) {
		this.uDept = uDept;
	}
	public Double getUsalary() {
		return usalary;
	}
	public void setUsalary(Double usalary) {
		this.usalary = usalary;
	}
	public Long getUphNo() {
		return uphNo;
	}
	public void setUphNo(Long uphNo) {
		this.uphNo = uphNo;
	}
	@Override
	public String toString() {
		return "User [uId=" + uId + ", uName=" + uName + ", uDept=" + uDept + ", usalary=" + usalary + ", uphNo="
				+ uphNo + "]";
	}
	
	
	

}
