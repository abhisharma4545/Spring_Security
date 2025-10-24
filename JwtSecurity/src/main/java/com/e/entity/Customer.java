package com.e.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
//import lombok.Data;

@Entity
//@Data
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer cid;
	private String name;
	private String uname;
	private String pwd;
	
	private Long phno;

	public Integer getCid() {
		return cid;
	}

	public void setCid(Integer cid) {
		this.cid = cid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUname() {
		return uname;
	}

	public void setEmail(String uname) {
		this.uname = uname;
	}

	public String getPwd() {
		return pwd;
	}

	public void setPwd(String pwd) {
		this.pwd = pwd;
	}

	public Long getPhno() {
		return phno;
	}

	public void setPhno(Long phno) {
		this.phno = phno;
	}

	
	public Customer() {
		// TODO Auto-generated constructor stub
	}
	
	public Customer(int cid, String name, String uname, String pwd, Long phno) {
		super();
		this.cid = cid;
		this.name = name;
		this.uname = uname;
		this.pwd = pwd;
		this.phno = phno;
	}

	@Override
	public String toString() {
		return "Customer [cid=" + cid + ", name=" + name + ", email=" + uname + ", pwd=" + pwd + ", phno=" + phno + "]";
	}
	
	
	
	

}
