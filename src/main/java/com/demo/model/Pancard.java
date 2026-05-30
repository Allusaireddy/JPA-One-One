package com.demo.model;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Pancard {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int panid;
	private String panNum;
	private LocalDate issueDate;
	
	@OneToOne(mappedBy = "pancard")
	private Person person;
	
	
	public Pancard() {
		// TODO Auto-generated constructor stub
	}


	public int getPanid() {
		return panid;
	}


	public void setPanid(int panid) {
		this.panid = panid;
	}


	public String getPanNum() {
		return panNum;
	}


	public void setPanNum(String panNum) {
		this.panNum = panNum;
	}


	public LocalDate getIssueDate() {
		return issueDate;
	}


	public void setIssueDate(LocalDate issueDate) {
		this.issueDate = issueDate;
	}


	public Person getPerson() {
		return person;
	}


	public void setPerson(Person person) {
		this.person = person;
	}


	@Override
	public String toString() {
		return "Pancard [panid=" + panid + ", panNum=" + panNum + ", issueDate=" + issueDate + ", person=" + person
				+ "]";
	}


	public Pancard(String panNum, LocalDate issueDate) {
		super();
		this.panNum = panNum;
		this.issueDate = issueDate;
	}
	
	
	
	
	

}
