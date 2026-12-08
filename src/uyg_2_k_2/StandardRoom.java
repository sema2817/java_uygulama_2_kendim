package uyg_2_k_2;

public class StandardRoom extends Room{
	private int bedCount;
	public StandardRoom(int floor, double nightlyPrice, int bedCount, int serial) {
		super(floor, nightlyPrice);
		this.bedCount=bedCount;
		this.uniqueId= generateUniqueIdBody(serial);
		this.occupied=false;
	}
	@Override
	protected String generateUniqueIdBody(int serial) {
		return "SR-0" + this.floor + String.format("%03d", serial);
	}
	@Override
	public String getTypeName() {
		return "Standard Room";
	}
	public int getBedCount() {
		return bedCount;
	}
	public void setBedCount(int bedCount) {
		this.bedCount = bedCount;
	}
}
