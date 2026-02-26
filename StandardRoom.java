public class StandardRoom extends Room {
    private String bedType;

    public StandardRoom(int roomNumber, int floorLevel, double pricePerNight, String bedType) {
        super(roomNumber, floorLevel, pricePerNight);
        this.bedType = bedType;
    }

    @Override
    public void getRoomDetails() {
        System.out.println("Standard Room - Room No: " + roomNumber +
                ", Bed Type: " + bedType +
                ", Price: $" + pricePerNight +
                ", Booked: " + isBooked);
    }
}