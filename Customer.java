import java.time.LocalDate;

public class Customer {
    int id;
    String name;
    int roomNumber;
    LocalDate checkInDate;
    LocalDate checkOutDate;

    public Customer(int id, String name, int roomNumber, LocalDate checkInDate, LocalDate checkOutDate) {
        this.id = id;
        this.name = name;
        this.roomNumber = roomNumber;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Room: " + roomNumber +
               ", Check-in: " + checkInDate + ", Check-out: " + checkOutDate;
    }
}
