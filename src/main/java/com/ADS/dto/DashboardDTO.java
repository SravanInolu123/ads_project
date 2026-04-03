package com.ADS.dto;

public class DashboardDTO {
	  private long totalProducts;
	    private long assigned;
	    private long available;
	    private long damaged;
	    // Getters and Setters
	    public long getTotalProducts() {
	        return totalProducts;
	    }
	    //Setter for totalProducts
	    public void setTotalProducts(long totalProducts) {
	        this.totalProducts = totalProducts;
	    }
	    // Getter for assigned
	    public long getAssigned() {
	   	 return assigned;
	    }
	    // Setter for assigned
	    public void setAssigned(long assigned) {
	        this.assigned = assigned;
	    }
	    // Getter for available
	    public long getAvailable() {
	        return available;
	    }
	    // Setter for available
	    public void setAvailable(long available) {
	        this.available = available;
	    }
	    // Getter for damaged
	    public long getDamaged() {
	        return damaged;
	    }
	    // Setter for damaged
	    public void setDamaged(long damaged) {
	        this.damaged = damaged;
	    }

}
