public abstract class Room {
    protected int roomNumber;
    protected int floorLevel;
    protected double pricePerNight;
    protected boolean isBooked;

    public Room(int roomNumber, int floorLevel, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.floorLevel = floorLevel;
        this.pricePerNight = pricePerNight;
        this.isBooked = false;
    }

    public abstract void getRoomDetails();

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public int getRoomNumber() {
        return roomNumber;
    }
}