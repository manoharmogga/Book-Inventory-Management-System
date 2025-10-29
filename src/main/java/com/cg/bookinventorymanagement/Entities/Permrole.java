package com.cg.bookinventorymanagement.Entities;

import jakarta.persistence.*;

@Entity
public class Permrole {
    @Id
    private int roleNumber;
    private String permRole;
    
	public Permrole() {
		super();
	}
	public Permrole(int roleNumber, String permRole) {
		super();
		this.roleNumber = roleNumber;
		this.permRole = permRole;
	}
	public int getRoleNumber() {
		return roleNumber;
	}
	public void setRoleNumber(int roleNumber) {
		this.roleNumber = roleNumber;
	}
	public String getPermRole() {
		return permRole;
	}
	public void setPermRole(String permRole) {
		this.permRole = permRole;
	}

    // Getters and Setters
}