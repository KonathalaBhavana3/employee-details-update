package com.emp.model;

public class EmpModel {

	private int empno;
	private String name;
	private String gmail;
	private String companymail;
	private long mobilenumber;
	private String gender;
	private String address;
public EmpModel( int empno,  String name,String gmail,String companymail,long mobilenumber,String gender,String address) {
		
		this.empno = empno;
		this.name = name;
		this.gmail=gmail;
		this.companymail=companymail;
		this.mobilenumber=mobilenumber;
		this.gender=gender;
		this.address=address;
		
	}
	public int getEmpno() {
		return empno;
	}
	public void setEmpno(int empno) {
		this.empno = empno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGmail() {
		return gmail;
	}
	public void setGmail(String gmail) {
		this.gmail = gmail;
	}
	public String getCompanymail() {
		return companymail;
	}
	public void setCompanymail(String companymail) {
		this.companymail = companymail;
	}
	
	public Long getMobilenumber() {
		return mobilenumber;
	}
	public void setMobilenumber(long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		address = address;
	}


}


