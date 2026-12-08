package uyg_2_k_2;

public class Main {
	 public static void main(String[] args) {
		 Hotel hotel = new Hotel(4);
		 Suite s1 = hotel.createSuite(5, 4000.0, "sea");
		 StandardRoom r1 = hotel.createStandardRoom(1, 1200.0, 2);
		 StandardRoom r2 = hotel.createStandardRoom(2, 1500.0, 3);
		 Suite s2 = hotel.createSuite(6, 5200.0, "garden");
		 StandardRoom r3 = hotel.createStandardRoom(3, 1300.0, 1);

		 hotel.addRoom(s1);
		 hotel.addRoom(r1);
		 hotel.addRoom(r2);
		 hotel.addRoom(s2);

		 System.out.println("=== HOTEL ===");
		 hotel.printAllRooms();
		 System.out.println("\n--- Getters / Setters ---");
		 System.out.println("Floor of " + r2.getUniqueId() + ": " + r2.getFloor());
		 System.out.println("View of " + s1.getUniqueId() + ": " + s1.getViewType());

		 r1.setNightlyPrice(1400.0);
		 System.out.println("New price of " + r1.getUniqueId() + ": " + r1.getNightlyPrice());
		 System.out.println("\n--- Check-in ---");
		 hotel.checkIn(s1.getUniqueId());
		 hotel.checkIn(r1.getUniqueId());
		 hotel.checkIn(s1.getUniqueId());
		 hotel.checkIn(s2.getUniqueId());
		 hotel.checkIn("X-000");

		 System.out.println("\n--- Check-out ---");
		 hotel.checkOut(s1.getUniqueId(), 3);
		 hotel.checkOut(r1.getUniqueId(), 2);
		 hotel.checkOut(r2.getUniqueId(), 1);

		 System.out.println();
		 hotel.printHistory();

		 System.out.println("\n=== HOTEL ===");
		 hotel.printAllRooms();
		 hotel.addRoom(r3);
	 }
	        
}
