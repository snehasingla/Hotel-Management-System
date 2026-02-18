import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n Hotel Management System");
            System.out.println("1. Book a Room");
            System.out.println("2. View All Bookings");
            System.out.println("3. Delete Booking");
            System.out.println("4. View Room Categories");
            System.out.println("5. Undo Last Delete");
            System.out.println("6. Exit");
            System.out.println("7. Sort Bookings by Customer Name");
            System.out.println("8. Sort Bookings by Room Number");
            System.out.println("9. Search Booking by Customer Name");
            System.out.println("10. Search Booking by Room Number");
            System.out.print("Choose an option: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input. Please enter a number.");
                choice = -1;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Check-in Date (YYYY-MM-DD): ");
                    LocalDate checkIn = LocalDate.parse(sc.nextLine());
                    System.out.print("Enter Check-out Date (YYYY-MM-DD): ");
                    LocalDate checkOut = LocalDate.parse(sc.nextLine());
                    hotel.bookRoom(id, name, checkIn, checkOut);
                    break;
                case 2:
                    hotel.viewBookings();
                    break;
                case 3:
                    System.out.print("Enter Customer ID to delete: ");
                    int delId = Integer.parseInt(sc.nextLine());
                    System.out.print("Are you sure you want to delete this booking? (Y/N): ");
                    char confirm = sc.nextLine().charAt(0);
                    hotel.deleteBooking(delId, confirm);
                    break;
                case 4:
                    hotel.displayRoomCategories();
                    break;
                case 5:
                    hotel.undoDelete();
                    break;
                case 6:
                    System.out.println("\n THANKS FOR VISITING! HOPE YOU HAVE A LOVELY DAY !!");
                    break;
                case 7:
                    hotel.sortBookingsByName();
                    break;
                case 8:
                    hotel.sortBookingsByRoomNumber();
                    break;
                case 9:
                    System.out.print("Enter Customer Name to search: ");
                    String searchName = sc.nextLine();
                    hotel.searchByName(searchName);
                    break;
                case 10:
                    System.out.print("Enter Room Number to search: ");
                    int searchRoom = Integer.parseInt(sc.nextLine());
                    hotel.searchByRoomNumber(searchRoom);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
