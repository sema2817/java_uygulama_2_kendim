package uyg_2_k_2;

public final class Suite extends Room{
	private String viewType;
	public Suite(int floor, double nightlyPrice, String viewType, int serial) {
		super(floor, nightlyPrice);
		this.viewType=viewType;
		this.uniqueId = generateUniqueIdBody(serial);
		this.occupied=false;
	}
	@Override
	protected String generateUniqueIdBody(int serial) {
		return "SU-0" + this.floor + String.format("%03d", serial);
	}
	@Override
	public String getTypeName() {
		return "Suite";
	}
	public String getViewType() {
		return viewType;
	}
	public void setViewType(String viewType) {
		this.viewType = viewType;
	}
	
}