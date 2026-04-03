import java.util.ArrayList;
import java.util.Scanner;

class Jerson {
    private int Roomnumber;
    private boolean booked;
    private double price;
    private Guest guest;   

    Jerson(int Roomnumber, double price) {
        this.Roomnumber = Roomnumber;
        this.booked = false;
        this.price = price;
        this.guest = null;
    }

    int getRoomnumber() {
        return Roomnumber;
    }

    boolean isBooked() {
        return booked;
    }

    double getprice() {
        return price;
    }

    Guest getGuest() {
        return guest;
    }

    void Bookroom(Guest guest) {
        booked = true;
        this.guest = guest;
    }

    void Freeroom() {
        booked = false;
        guest = null;
    }
}

class Guest {
    private String name;

    public Guest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Hotel {
    private String Hotelname;
    private ArrayList<Jerson> rooms;

    Hotel(String hotelname, int totalRooms) {
        this.Hotelname = hotelname;
        rooms = new ArrayList<>();

        for (int i = 1; i <= totalRooms; i++) {
            double price = 999;
            rooms.add(new Jerson(i, price));
        }
    }

    void Showrooms() {
        System.out.println("\nAvailable Rooms: ");
        for (Jerson room : rooms) {
            if (!room.isBooked()) {
                System.out.println("Room " + room.getRoomnumber() + " - Price: ₱" + room.getprice());
            }
        }
    }

    void Bookroom(int Roomnumber, Guest guest, int days) {
        for (Jerson room : rooms) {
            if (room.getRoomnumber() == Roomnumber && !room.isBooked()) {

                room.Bookroom(guest);

                double total = room.getprice() * days;

                System.out.println("\n===== BOOKING RECEIPT =====");
                System.out.println("Guest: " + guest.getName());
                System.out.println("Room: " + Roomnumber);
                System.out.println("Price per night: ₱" + room.getprice());
                System.out.println("Days stayed: " + days);
                System.out.println("Total Payment: ₱" + total);
                System.out.println("===========================");

                return;
            }
        }
        System.out.println("Room not available.");
    }

    void Checkout(int Roomnumber) {
        for (Jerson room : rooms) {
            if (room.getRoomnumber() == Roomnumber && room.isBooked()) {

                System.out.println("\nGuest " + room.getGuest().getName() + " has checked out.");
                room.Freeroom();
                return;
            }
        }

        System.out.println("Room is already free or does not exist.");
    }

    void Displayrooms() {
        System.out.println("\nAll Room Status: ");
        for (Jerson room : rooms) {
            String status = room.isBooked() ? "Occupied" : "Available";

            System.out.println("Room " + room.getRoomnumber() +
                    " | " + status +
                    " | Price: ₱" + room.getprice());
        }
    }
}

public class Main {

    static boolean login(Scanner a) {

        String username = "admin";
        String password = "1234";

        System.out.println("===== HOTEL LOGIN =====");

        System.out.print("Username: ");
        String user = a.nextLine();

        System.out.print("Password: ");
        String pass = a.nextLine();

        if (user.equals(username) && pass.equals(password)) {
            System.out.println("Login Successful!\n");
            return true;
        } else {
            System.out.println("Wrong username or password.");
            return false;
        }
    }

    public static void main(String[] args) {

        Scanner a = new Scanner(System.in);
        Hotel b = new Hotel("Dmorvie Hotel", 100);

        if (!login(a)) {
            return;
        }

        int choice;

        do {

            System.out.println("\n=== Dmorvie ===");
            System.out.println("\n=== Room Menu ===");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View All Rooms");
            System.out.println("4. Check Out");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");

            choice = a.nextInt();
            a.nextLine();

            switch (choice) {

                case 1:
                    b.Showrooms();
                    break;

                case 2:

                    System.out.print("Enter your name: ");
                    String name = a.nextLine();

                    Guest guest = new Guest(name);

                    System.out.print("Enter room number to book: ");
                    int Roomnum = a.nextInt();

                    System.out.print("Enter number of days: ");
                    int days = a.nextInt();

                    b.Bookroom(Roomnum, guest, days);
                    break;

                case 3:
                    b.Displayrooms();
                    break;

                case 4:

                    System.out.print("Enter room number to check out: ");
                    int checkoutRoom = a.nextInt();

                    b.Checkout(checkoutRoom);
                    break;

                case 5:
                    System.out.println("Logged out successfully.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        System.out.println("Thank you!");
        System.out.println("Come Again <3");
    }
}