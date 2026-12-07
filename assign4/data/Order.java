package data;

public class Order {
	int id;
	String item;
	double cost;
	public Order(int id, String item, double cost) {
		this.id = id;
		this.item = item;
		this.cost = cost;
	}
	
	public void setID(int id) {
		this.id = id;
	}
	
	public int getID() {
		return id;
	}
	
	public void setItem(String item) {
		this.item = item;
	}
	
	public String getItem() {
		return item;
	}
	
	public void setCost(double cost) {
		this.cost = cost;
	}
	
	public double getCost() {
		return cost;
	}
	
	
	

	
}



