package com.cg.bookinventorymanagement.Entities;

import java.io.Serializable;
import java.util.Objects;


import jakarta.persistence.*;

@Entity
@Table(name = "purchaselog")
public class Purchaselog {
 
	@EmbeddedId
    private PurchaselogId id;

	@ManyToOne
	@JoinColumn(name = "UserID", nullable = false, insertable = false, updatable = false)
	private User user;
    

    public Purchaselog() {

    }

    public Purchaselog(User user) {
        this.user = user;
        this.id = new PurchaselogId(user.getUserID(), 0); // assuming inventoryId is 0 initially
    }

    public PurchaselogId getId() {
        return id;
    }

    public void setId(PurchaselogId id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}

@Embeddable
class PurchaselogId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "InventoryID")
    private int inventoryId;

    @Column(name = "UserID")
    private int userId;

    public PurchaselogId() {

    }

    public PurchaselogId(int userId, int inventoryId) {
        this.userId = userId;
        this.inventoryId = inventoryId;
    }

    // equals and hashCode methods
    @Override
	public int hashCode() {
		return Objects.hash(inventoryId, userId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PurchaselogId other = (PurchaselogId) obj;
		return inventoryId == other.inventoryId && Objects.equals(userId, other.userId);
	}
    public int getInventoryId() {
        return inventoryId;
    }
    public void setInventoryId(int inventoryId) {
        this.inventoryId = inventoryId;
    }
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
}