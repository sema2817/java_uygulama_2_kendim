package uyg_2_k_2;

import java.util.ArrayList;
import java.util.LinkedList;

public class Hotel {
	private ArrayList<Room> rooms;
	private LinkedList<String> history;
	private int capacity;
	private int serialCounter;
	public Hotel(int capacity) {
		this.rooms = new ArrayList<>();
		this.history = new LinkedList<>();
		this.capacity = Math.max(capacity, rooms.size());
		this.serialCounter = 0;
	}
	public int getCapacity() {
		return capacity;
	}
	public void setCapacity(int capacity) {
		this.capacity = Math.max(capacity, rooms.size());
	}
	public void addRoom(Room r) {
		if(r == null) {
			return;
		}
		if(rooms.size() >= this.capacity) {
			return;
		}
		rooms.add(r);
		// serialCounter++; createlarde oldugu icin su an gerek yokmus 
		history.add(serialCounter + ".) " + r.uniqueId + " nolu oda eklendi");
	}
	public StandardRoom createStandardRoom(int floor, double nightlyPrice, int bedCount) {
		serialCounter++;
		StandardRoom sr = new StandardRoom(floor, nightlyPrice, bedCount, serialCounter);
		return sr;
	}
	public Suite createSuite(int floor, double nightlyPrice, String viewType) {
		serialCounter++;
		Suite su = new Suite(floor, nightlyPrice, viewType, serialCounter);
		return su;
	}
	public void printAllRooms() {
		for(Room r:rooms) {
			if(r != null) {
				System.out.println(r.toString());
			}
		}
		return;
	}
	public Room findById(String id) {
		if(id == null) {
			return null;
		}
		for(Room r:rooms) {
			if(r != null && r.uniqueId != null && id.equals(r.uniqueId)) {
				return r;
			}
		}
		return null;
	}
	public void checkIn (String id) {
		if (id == null) {
			return;
		}
		for(Room r: rooms) {
			if(r != null && r.uniqueId != null && id.equals(r.uniqueId) && !r.isOccupied()) {
				r.setOccupied(true);
				history.add(r.uniqueId + " nolu oda icin giris yapilmistir");
			}
		}
	}
	public void checkOut(String id, int nights) {
		if (id == null || nights<= 0) {
			return;
		}
		for(Room r: rooms) {
			if(r != null && r.uniqueId != null && id.equals(r.uniqueId) && r.isOccupied()) {
				r.setOccupied(false);
				history.add(r.uniqueId + " nolu oda icin cikis yapilmistir. Ucreti: " + r.calculateCost(nights));
			}
		}
	}
	public void printHistory() {
		for(String h: history) {
			if(h != null) {
				System.out.println(h);
			}
		}
	}
	
}
