package com.cg.bookinventorymanagement.Entities;

import jakarta.persistence.*;

@Entity
public class State {
    @Id
    private String stateCode;
    private String stateName;
	public State() {
		super();
	}
	public State(String stateCode, String stateName) {
		super();
		this.stateCode = stateCode;
		this.stateName = stateName;
	}
	public String getStateCode() {
		return stateCode;
	}
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}
	public String getStateName() {
		return stateName;
	}
	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

    // Getters and Setters
}