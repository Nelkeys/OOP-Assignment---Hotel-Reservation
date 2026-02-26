public class Suite extends Room {
    private boolean hasJacuzzi;
    private boolean loungeArea;

    public Suite(int roomNumber, int floorLevel, double pricePerNight,
                 boolean hasJacuzzi, boolean loungeArea) {
        super(roomNumber, floorLevel, pricePerNight);
        this.hasJacuzzi = hasJacuzzi;
        this.loungeArea = loungeArea;
    }

    @Override
    public void getRoomDetails() {
        System.out.println("Suite - Room No: " + roomNumber +
                ", Jacuzzi: " + hasJacuzzi +
                ", Lounge Area: " + loungeArea +
                ", Price: $" + pricePerNight +
                ", Booked: " + isBooked);
    }
}