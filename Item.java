package model;

public abstract class Item {
	    private String productName;
	    private String category;

	    public Item(String productName, String category) {
	        this.productName = productName;
	        this.category = category;
	    }

	    public String getProductName() {
	        return productName;
	    }

	    public String getCategory() {
	        return category;
	    }

	    public void setProductName(String productName) {
	        this.productName = productName;
	    }

	    public void setCategory(String category) {
	        this.category = category;
	    }

	    public abstract void displayDetails();
	


}
