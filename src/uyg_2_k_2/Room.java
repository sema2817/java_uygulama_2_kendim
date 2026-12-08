package uyg_2_k_2;

public abstract class Room {
	protected int floor;
	protected double nightlyPrice;
	protected String uniqueId;
	protected boolean occupied;
	public Room(int floor, double nightlyPrice) {
		this.floor = floor;
		this.nightlyPrice = nightlyPrice;
		// this.uniqueId=generateUniqueIdBody(); bunun varligindan emin degilim
		this.occupied=false;
	}
	protected abstract String generateUniqueIdBody(int serial);
	public abstract String getTypeName();
	public int getFloor() {
		return floor;
	}
	public void setFloor(int floor) {
		this.floor = floor;
	}
	public double getNightlyPrice() {
		return nightlyPrice;
	}
	public void setNightlyPrice(double nightlyprice) {
		this.nightlyPrice = nightlyprice;
	}
	public boolean isOccupied() {
		return occupied;
	}
	public void setOccupied(boolean occupied) {
		this.occupied = occupied;
	}
	public String getUniqueId() {
		return uniqueId;
	}
	public double calculateCost(int nights) {
		return this.nightlyPrice*nights;
	}
	@Override
	public String toString() {
		return "Floor: " + this.floor + " nightly price: " + this.nightlyPrice + " unique id: " + this.uniqueId + " occupied: " + this.occupied;
	}
	
}
