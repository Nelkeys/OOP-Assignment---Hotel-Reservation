import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Hotel hotel = new Hotel();

        boolean running = true;

        while (running) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Add Room");
            System.out.println("2. Register Guest");
            System.out.println("3. Book Room");
            System.out.println("4. Check Out");
            System.out.println("5. View Guest Bill");
            System.out.println("6. View Available Rooms");
            System.out.println("7. Search Room by Type");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                // ================= ADD ROOM =================
                case 1:
                    System.out.print("Room Type (1-Standard, 2-Suite): ");
                    int type = input.nextInt();

                    System.out.print("Room Number: ");
                    int roomNumber = input.nextInt();

                    System.out.print("Floor Level: ");
                    int floor = input.nextInt();

                    System.out.print("Price Per Night: ");
                    double price = input.nextDouble();
                    input.nextLine();

                    if (type == 1) {
                        System.out.print("Bed Type: ");
                        String bed = input.nextLine();
                        hotel.addRoom(new StandardRoom(roomNumber, floor, price, bed));
                    } else {
                        System.out.print("Has Jacuzzi (true/false): ");
                        boolean jacuzzi = input.nextBoolean();

                        System.out.print("Has Lounge Area (true/false): ");
                        boolean lounge = input.nextBoolean();

                        hotel.addRoom(new Suite(roomNumber, floor, price, jacuzzi, lounge));
                    }

                    System.out.println("Room added successfully.");
                    break;

                // ================= REGISTER GUEST =================
                case 2:
                    System.out.print("Guest ID: ");
                    int guestId = input.nextInt();
                    input.nextLine();

                    System.out.print("Name: ");
                    String name = input.nextLine();

                    System.out.print("Email: ");
                    String email = input.nextLine();

                    hotel.registerGuest(new Guest(guestId, name, email));
                    System.out.println("Guest registered successfully.");
                    break;

                // ================= BOOK ROOM =================
                case 3:
                    System.out.print("Guest ID: ");
                    int gId = input.nextInt();

                    System.out.print("Room Number: ");
                    int rNo = input.nextInt();

                    System.out.print("Number of Nights: ");
                    int nights = input.nextInt();

                    Guest bookingGuest = null;
                    for (Guest g : hotel.getGuests()) {
                        if (g.getGuestId() == gId) {
                            bookingGuest = g;
                            break;
                        }
                    }

                    if (bookingGuest != null) {
                        hotel.bookRoom(bookingGuest, rNo, nights);
                    } else {
                        System.out.println("Guest not found.");
                    }
                    break;

                // ================= CHECK OUT =================
                case 4:
                    System.out.print("Guest ID: ");
                    int checkId = input.nextInt();

                    System.out.print("Room Number: ");
                    int checkRoom = input.nextInt();

                    Guest checkoutGuest = null;
                    for (Guest g : hotel.getGuests()) {
                        if (g.getGuestId() == checkId) {
                            checkoutGuest = g;
                            break;
                        }
                    }

                    if (checkoutGuest != null) {
                        hotel.checkOut(checkoutGuest, checkRoom);
                    } else {
                        System.out.println("Guest not found.");
                    }
                    break;

                // ================= VIEW GUEST BILL =================
                case 5:
                    System.out.print("Guest ID: ");
                    int billId = input.nextInt();

                    Guest billGuest = null;
                    for (Guest g : hotel.getGuests()) {
                        if (g.getGuestId() == billId) {
                            billGuest = g;
                            break;
                        }
                    }

                    if (billGuest != null) {
                        System.out.println("Total Bill for " + billGuest.getName() +
                                ": $" + billGuest.getTotalBill());
                    } else {
                        System.out.println("Guest not found.");
                    }
                    break;

                // ================= VIEW AVAILABLE ROOMS =================
                case 6:
                    System.out.println("\nAvailable Rooms:");
                    for (Room room : hotel.getRooms()) {
                        if (!room.isBooked()) {
                            room.getRoomDetails();
                        }
                    }
                    break;

                // ================= SEARCH ROOM BY TYPE =================
                case 7:
                    System.out.print("Search Type (1-Standard, 2-Suite): ");
                    int searchType = input.nextInt();

                    for (Room room : hotel.getRooms()) {
                        if (searchType == 1 && room instanceof StandardRoom) {
                            room.getRoomDetails();
                        }
                        if (searchType == 2 && room instanceof Suite) {
                            room.getRoomDetails();
                        }
                    }
                    break;

                // ================= EXIT =================
                case 8:
                    running = false;
                    System.out.println("System closed. Goodbye.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        input.close();
    }
}