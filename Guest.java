import java.util.ArrayList;

public class Guest {
    private int guestId;
    private String name;
    private String email;
    private ArrayList<Room> bookedRooms;
    private double totalBill;

    public Guest(int guestId, String name, String email) {
        this.guestId = guestId;
        this.name = name;
        this.email = email;
        this.bookedRooms = new ArrayList<>();
        this.totalBill = 0;
    }

    public void addRoom(Room room, int nights) {
        bookedRooms.add(room);
        totalBill += room.getPricePerNight() * nights;
    }

    public void removeRoom(Room room) {
        bookedRooms.remove(room);
    }

    public double getTotalBill() {
        return totalBill;
    }

    public int getGuestId() {
        return guestId;
    }

    public String getName() {
        return name;
    }
}