import java.util.Scanner;
public class HotelReservationSystem {

    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        boolean roomBooked = false;

        while (true) {

            System.out.println("\n1. Book Room");
            System.out.println("2. Cancel Booking");
            System.out.println("3. View Status");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    if (!roomBooked) {
                        roomBooked = true;
                        System.out.println("Room booked successfully.");
                    } else {
                        System.out.println("Room already booked.");
                    }
                    break;

                case 2:
                    if (roomBooked) {
                        roomBooked = false;
                        System.out.println("Booking cancelled.");
                    } else {
                        System.out.println("No booking found.");
                    }
                    break;

                case 3:
                    if (roomBooked)
                        System.out.println("Room Status: Booked");
                    else
                        System.out.println("Room Status: Available");
                    break;

                case 4:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

        
        
}
