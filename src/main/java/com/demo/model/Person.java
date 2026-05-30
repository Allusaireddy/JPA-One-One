package com.demo.model;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class Person {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int pid;
	private String pname;
	private int page;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="pan_id") // person pancard
	private Pancard pancard; //has a relation

	
	public Person() {
		// TODO Auto-generated constructor stub
	}


	public int getPid() {
		return pid;
	}


	public void setPid(int pid) {
		this.pid = pid;
	}


	public String getPname() {
		return pname;
	}


	public void setPname(String pname) {
		this.pname = pname;
	}


	public int getPage() {
		return page;
	}


	public void setPage(int page) {
		this.page = page;
	}


	public Pancard getPancard() {
		return pancard;
	}


	public void setPancard(Pancard pancard) {
		this.pancard = pancard;
	}


	@Override
	public String toString() {
		return "Person [pid=" + pid + ", pname=" + pname + ", page=" + page + ", pancard=" + pancard + "]";
	}


	public Person(String pname, int page, Pancard pancard) {
		super();
		this.pname = pname;
		this.page = page;
		this.pancard = pancard;
	}
	
	
	
	
	
	
	
	
}
