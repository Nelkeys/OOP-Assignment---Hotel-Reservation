import java.util.ArrayList;

public class Hotel implements Bookable {
    private ArrayList<Room> rooms;
    private ArrayList<Guest> guests;

    public Hotel() {
        rooms = new ArrayList<>();
        guests = new ArrayList<>();
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public void registerGuest(Guest guest) {
        guests.add(guest);
    }

    public ArrayList<Guest> getGuests() {
        return guests;
    }

    public ArrayList<Room> getRooms() {
        return rooms;
    }

    @Override
    public void bookRoom(Guest guest, int roomNumber, int nights) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber && !room.isBooked()) {
                room.setBooked(true);
                guest.addRoom(room, nights);
                System.out.println("Room booked successfully!");
                return;
            }
        }
        System.out.println("Room not available.");
    }

    @Override
    public void checkOut(Guest guest, int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber && room.isBooked()) {
                room.setBooked(false);
                guest.removeRoom(room);
                System.out.println("Checked out successfully.");
                return;
            }
        }
    }
}