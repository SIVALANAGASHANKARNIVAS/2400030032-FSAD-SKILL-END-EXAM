package com.klef.fsad.exam.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="delivery_table")
public class Delivery {
	
	    @Id
	    private int deliveryId;
	    @Column(name = "name", nullable = false, length = 50)
	    private String name;
	    @Column(name = "date")
	    private String Date;
	    @Column(name = "status", length = 50)
	    private String status;
	    @Column(name = "cost")
	    private double cost;
		public int getDeliveryId() {
			return deliveryId;
		}
		public void setDeliveryId(int deliveryId) {
			this.deliveryId = deliveryId;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getDate() {
			return Date;
		}
		public void setDate(String date) {
			Date = date;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public double getCost() {
			return cost;
		}
		public void setCost(double cost) {
			this.cost = cost;
		}
		@Override
		public String toString() {
			return "Delivery [deliveryId=" + deliveryId + ", name=" + name + ", Date=" + Date + ", status=" + status
					+ ", cost=" + cost + "]";
		}
		
}
