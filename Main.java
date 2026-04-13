import java.util.ArrayList;
import java.util.Scanner;
    public class Main {
    public static void main(String[] args) {
        ArrayList<Bus> buses = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        buses.add(new Bus(1, true, 40));
        buses.add(new Bus(2, false, 30));
        buses.add(new Bus(3, true, 50));

        int userOpt = 1;

        while (userOpt == 1) {
            System.out.println("\n--- Bus List ---");
            for (Bus b : buses) {
                b.displayInfo();
            }

            System.out.print("\nEnter 1 to Book Ticket, 2 to Exit: ");
            userOpt = sc.nextInt();

            if (userOpt == 1) {
                sc.nextLine(); // clear buffer

                System.out.print("Enter Passenger Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Bus No: ");
                int busNo = sc.nextInt();

                System.out.print("Enter No of Seats: ");
                int seats = sc.nextInt();

                boolean isBooked = false;

                for (Bus b : buses) {
                    if (b.getBusNo() == busNo) {
                        if (b.getCapacity() >= seats) {
                            b.setCapacity(b.getCapacity() - seats);
                            bookings.add(new Booking(name, busNo, seats));
                            System.out.println(" Booking Successful!");
                        } else {
                            System.out.println(" Seats not available");
                        }
                        isBooked = true;
                        break;
                    }
                }

                if (!isBooked) {
                    System.out.println("Bus not found");
                }
            }
        }

        System.out.println("\n--- Booking Details ---");
        for (Booking b : bookings) {
            System.out.println("Name: " + b.passengerName +
                               " | Bus No: " + b.busNo +
                               " | Seats: " + b.seats);
        }
    }
}
