public interface Bookable {
    void bookRoom(Guest guest, int roomNumber, int nights);
    void checkOut(Guest guest, int roomNumber);
}