package model;

public class Gsc {

	private String name;
	private int qty;
	private int rate;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	public int getRate() {
		return rate;
	}
	public void setRate(int rate) {
		this.rate = rate;
	}
	public Gsc(String name, int qty, int rate) {
		super();
		this.name = name;
		this.qty = qty;
		this.rate = rate;
	}
	public Gsc(int qty, int rate) {
		super();
		this.qty = qty;
		this.rate = rate;
	}
	public Gsc() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "gsc [name=" + name + ", qty=" + qty + ", rate=" + rate + "]";
	}
	
}
