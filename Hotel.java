import java.time.LocalDate;
import java.util.*;

public class Hotel {
    private final int TOTAL_ROOMS = 10;
    private boolean[] rooms = new boolean[TOTAL_ROOMS];
    private LinkedList<Customer> customers = new LinkedList<>();
    private Queue<Customer> bookingQueue = new LinkedList<>();
    private Stack<Customer> deletedBookings = new Stack<>();

    public boolean checkAvailability() {
        for (boolean room : rooms) {
            if (!room) return true;
        }
        return false;
    }

    public void displayRoomCategories() {
        System.out.println("\n Room Categories and Pricing:");
        System.out.println("1. Regular Room (1000 - 2000 per night)");
        System.out.println("2. Premium Room (3000 - 4000 per night)");
        System.out.println("3. Deluxe Room (6000 - 7000 per night)");
        System.out.println("4. Suite Room (10000 - 15000 per night)");
    }

    public void bookRoom(int id, String name, LocalDate checkIn, LocalDate checkOut) {
        Scanner sc = new Scanner(System.in);

        if (!checkAvailability()) {
            System.out.println(" No rooms available. Adding booking request to waiting list.");
            bookingQueue.add(new Customer(id, name, -1, checkIn, checkOut));
            return;
        }

        System.out.println("To provide you a smooth staying experience, please check room preferences available to you.");
        System.out.print("\nDo you want to see the types of available rooms? (Y/N): ");
        String seeTypes = sc.nextLine();

        if (seeTypes.equalsIgnoreCase("Y")) {
            displayRoomCategories();
            System.out.print("\nDid you like any room category? (Y/N): ");
            String likedRoom = sc.nextLine();

            if (likedRoom.equalsIgnoreCase("Y")) {
                System.out.print("Which room category would you like to book? (Enter category name): ");
                String chosenRoom = sc.nextLine();

                System.out.print("Do you want to continue with booking a " + chosenRoom + " category room? (Y/N): ");
                String confirmBooking = sc.nextLine();
System.out.println();
                if (confirmBooking.equalsIgnoreCase("Y")) {
                    for (int i = 0; i < rooms.length; i++) {
                        if (!rooms[i]) {
                            rooms[i] = true;
                            customers.add(new Customer(id, name, i + 1, checkIn, checkOut));
                            System.out.println(" Room booked successfully under " + chosenRoom + " category.");
                            return;
                        }
                    }
                } else {
                    System.out.println(" Returning to main menu...");
                    return;
                }
            } else {
                System.out.print("Do you want to continue with Regular Room booking? (Y/N): ");
                String confirmRegular = sc.nextLine();

                if (confirmRegular.equalsIgnoreCase("Y")) {
                    for (int i = 0; i < rooms.length; i++) {
                        if (!rooms[i]) {
                            rooms[i] = true;
                            customers.add(new Customer(id, name, i + 1, checkIn, checkOut));
                            System.out.println(" Regular Room booked successfully.");
                            return;
                        }
                    }
                } else {
                    System.out.println(" Returning to main menu...");
                    return;
                }
            }
        } else {
            System.out.print("Do you want to continue with Regular Room booking? (Y/N): ");
            String confirmRegular = sc.nextLine();

            if (confirmRegular.equalsIgnoreCase("Y")) {
                for (int i = 0; i < rooms.length; i++) {
                    if (!rooms[i]) {
                        rooms[i] = true;
                        customers.add(new Customer(id, name, i + 1, checkIn, checkOut));
                        System.out.println(" Regular Room booked successfully.");
                        return;
                    }
                }
            } else {
                System.out.println(" Returning to main menu...");
                return;
            }
        }
    }

    public void viewBookings() {
        if (customers.isEmpty()) {
            System.out.println(" No active bookings yet.");
            return;
        }
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    public void deleteBooking(int id, char confirm) {
        if (confirm != 'Y' && confirm != 'y') {
            System.out.println(" Deletion cancelled.");
            return;
        }

        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).id == id) {
                int room = customers.get(i).roomNumber - 1;
                rooms[room] = false;
                deletedBookings.push(customers.get(i));
                customers.remove(i);
                System.out.println(" Booking deleted for customer ID: " + id);

                if (!bookingQueue.isEmpty()) {
                    Customer queuedCustomer = bookingQueue.poll();
                    bookRoom(queuedCustomer.id, queuedCustomer.name, queuedCustomer.checkInDate, queuedCustomer.checkOutDate);
                }
                return;
            }
        }
        System.out.println(" Customer not found.");
    }

    public void undoDelete() {
        if (deletedBookings.isEmpty()) {
            System.out.println(" No deleted bookings to undo.");
            return;
        }
        Customer customer = deletedBookings.pop();
        if (!rooms[customer.roomNumber - 1]) {
            rooms[customer.roomNumber - 1] = true;
            customers.add(customer);
            System.out.println(" Undo successful! Booking restored for ID: " + customer.id);
        } else {
            System.out.println(" Room already occupied, cannot undo.");
        }
    }

    // Sorting (Bubble Sort)
    public void sortBookingsByName() {
        if (customers.isEmpty()) {
            System.out.println(" No bookings to sort.");
            return;
        }

        for (int i = 0; i < customers.size() - 1; i++) {
            for (int j = 0; j < customers.size() - i - 1; j++) {
                if (customers.get(j).name.compareToIgnoreCase(customers.get(j + 1).name) > 0) {
                    Customer temp = customers.get(j);
                    customers.set(j, customers.get(j + 1));
                    customers.set(j + 1, temp);
                }
            }
        }
        System.out.println(" Bookings sorted by customer name:");
        viewBookings();
    }

    public void sortBookingsByRoomNumber() {
        if (customers.isEmpty()) {
            System.out.println(" No bookings to sort.");
            return;
        }

        for (int i = 0; i < customers.size() - 1; i++) {
            for (int j = 0; j < customers.size() - i - 1; j++) {
                if (customers.get(j).roomNumber > customers.get(j + 1).roomNumber) {
                    Customer temp = customers.get(j);
                    customers.set(j, customers.get(j + 1));
                    customers.set(j + 1, temp);
                }
            }
        }
        System.out.println("Bookings sorted by room number:");
        viewBookings();
    }

    // Searching
    public void searchByName(String name) {
        boolean found = false;
        for (Customer c : customers) {
            if (c.name.equalsIgnoreCase(name)) {
                System.out.println(" Found: " + c);
                found = true;
            }
        }
        if (!found) {
            System.out.println(" No booking found for customer name: " + name);
        }
    }

    public void searchByRoomNumber(int roomNumber) {
        boolean found = false;
        for (Customer c : customers) {
            if (c.roomNumber == roomNumber) {
                System.out.println("Found: " + c);
                found = true;
            }
        }
        if (!found) {
            System.out.println(" No booking found for room number: " + roomNumber);
        }
    }
}
