package hotel;

import java.util.Scanner;

class Display {

    Display() {
        System.out.println("Welcome to DD Hotel");

        try {
            Thread.sleep(1500);
        } catch (Exception e) {
        }

        System.out.println("Hotel Opened Successfully");
        System.out.println();
    }
}

class Menu {

    void show() {
        System.out.println("1. View Rooms");
        System.out.println("2. Book Room");
        System.out.println("3. Customer Details");
        System.out.println("4. Generate Bill");
        System.out.println("5. Checkout");
        System.out.println("6. Exit");
    }
}

class Room {

    private int single = 5;
    private int deluxe = 3;
    private int suite = 2;

    boolean bookRoom(int choice) {

        switch (choice) {

            case 1:
                if (single > 0) {
                    single--;
                    return true;
                }
                break;

            case 2:
                if (deluxe > 0) {
                    deluxe--;
                    return true;
                }
                break;

            case 3:
                if (suite > 0) {
                    suite--;
                    return true;
                }
                break;
        }

        return false;
    }

    void checkout(int choice) {

        switch (choice) {

            case 1:
                single++;
                break;

            case 2:
                deluxe++;
                break;

            case 3:
                suite++;
                break;
        }
    }

    void viewRooms() {

        System.out.println("Available Rooms");
        System.out.println("Single : " + single);
        System.out.println("Deluxe : " + deluxe);
        System.out.println("Suite  : " + suite);
    }
}

class Booking {

    String name;
    int age;
    String phone;
    int room;
    int days;

    void book(Scanner scan) {

        scan.nextLine();

        System.out.print("Enter Customer Name : ");
        name = scan.nextLine();

        System.out.print("Enter Age : ");
        age = scan.nextInt();

        System.out.print("Enter Phone Number : ");
        phone = scan.next();

        System.out.print("Enter Number Of Days : ");
        days = scan.nextInt();
    }

    void customerDetails() {

        if (name == null) {
            System.out.println("No Customer Details Found");
            return;
        }

        System.out.println("Customer Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Phone : " + phone);

        if (room == 1)
            System.out.println("Room : Single");
        else if (room == 2)
            System.out.println("Room : Deluxe");
        else
            System.out.println("Room : Suite");

        System.out.println("Days : " + days);
    }
}
class Bill {

    void generate(Booking b) {

        if (b.name == null) {
            System.out.println("No Booking Found");
            return;
        }

        int price = 0;

        if (b.room == 1)
            price = 1000;
        else if (b.room == 2)
            price = 2000;
        else
            price = 3000;

        int total = price * b.days;

        System.out.println("Customer Name : " + b.name);

        if (b.room == 1)
            System.out.println("Room Type : Single");
        else if (b.room == 2)
            System.out.println("Room Type : Deluxe");
        else
            System.out.println("Room Type : Suite");

        System.out.println("Days : " + b.days);
        System.out.println("Room Charge Per Day : " + price);
        System.out.println("Total Bill : " + total);
    }
}

class Checkout {

    void checkout(Room r, Booking b) {

        if (b.name == null) {
            System.out.println("No Customer Available");
            return;
        }

        r.checkout(b.room);

        System.out.println("Checkout Successful");
        System.out.println("Thank You " + b.name + " Visit Again");

        b.name = null;
        b.age = 0;
        b.phone = null;
        b.room = 0;
        b.days = 0;
    }
}

public class HotelManagement {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        new Display();

        Menu menu = new Menu();
        Room room = new Room();
        Booking booking = new Booking();
        Bill bill = new Bill();
        Checkout checkout = new Checkout();

        char ch = 'Y';

        while (ch == 'Y' || ch == 'y') {

            menu.show();

            System.out.print("Enter Choice : ");
            int choice = scan.nextInt();

            switch (choice) {

                case 1:

                    room.viewRooms();
                    break;

                case 2:

                    if (booking.name != null) {
                        System.out.println("A Room Is Already Booked");
                        break;
                    }

                    room.viewRooms();

                    System.out.println("Select Room");
                    System.out.println("1. Single");
                    System.out.println("2. Deluxe");
                    System.out.println("3. Suite");

                    System.out.print("Enter Choice : ");
                    int r = scan.nextInt();

                    if (room.bookRoom(r)) {

                        booking.room = r;
                        booking.book(scan);

                        System.out.println("Room Booked Successfully");

                    } else {

                        System.out.println("Selected Room Not Available");
                    }

                    break;

                case 3:

                    booking.customerDetails();
                    break;

                case 4:

                    bill.generate(booking);
                    break;

                case 5:

                    checkout.checkout(room, booking);
                    break;

                case 6:

                    System.out.println("Thank You For Visiting DD Hotel");
                    scan.close();
                    return;

                default:

                    System.out.println("Invalid Choice");
            }

            System.out.print("Do You Want To Continue (Y/N) : ");
            ch = scan.next().charAt(0);
            System.out.println();
        }

        System.out.println("Thank You For Visiting DD Hotel");
        scan.close();
    }
}