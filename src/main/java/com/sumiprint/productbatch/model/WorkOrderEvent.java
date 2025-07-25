package com.sumiprint.productbatch.model;

import jakarta.persistence.Column;

import java.sql.Timestamp;

public class WorkOrderEvent {

	Long id;
	String subscriberId;
	@Column(name = "insert_date")
	Timestamp registerDate;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getSubscriberId() {
		return subscriberId;
	}
	public void setSubscriberId(String subscriberId) {
		this.subscriberId = subscriberId;
	}
	public Timestamp getRegisterDate() {
		return registerDate;
	}
	public void setRegisterDate(Timestamp registerDate) {
		this.registerDate = registerDate;
	}
	
	@Override
	public String toString() {
		return "WorkOrderEvent [id=" + id + ", subscriberId=" + subscriberId + ", insertDate=" + registerDate + "]";
	}
	
	
}
