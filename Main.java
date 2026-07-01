import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hotel hotel = new Hotel();

        int choice;

        hotel.welcomeScreen();

        while (true) {

            System.out.println();
            System.out.println("==================================================");
            System.out.println("           HOTEL MANAGEMENT SYSTEM");
            System.out.println("==================================================");
            System.out.println("1. Room Booking");
            System.out.println("2. Manage Rooms");
            System.out.println("3. Display Menu");
            System.out.println("4. Manage Staff");
            System.out.println("5. Checkout Room");
            System.out.println("6. Hotel Statistics");
            System.out.println("0. Exit");
            System.out.println("==================================================");

            System.out.print("Enter Your Choice : ");

            while (!sc.hasNextInt()) {

                System.out.println("Invalid Input!");

                System.out.print("Enter Again : ");

                sc.next();

            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    hotel.searchRoom();

                    break;

                case 2:

                    hotel.manageRooms();

                    break;

                case 3:

                    hotel.displayMenu();

                    break;

                case 4:

                    hotel.manageStaff();

                    break;

                case 5:

                    hotel.checkoutRoom();

                    break;

                case 6:

                    hotel.hotelStatistics();

                    break;

                case 0:

                    hotel.exitMessage();

                    System.out.println();

                    System.out.println("Application Closed Successfully.");

                    sc.close();

                    System.exit(0);

                    break;

                default:

                    System.out.println();

                    System.out.println("Invalid Choice.");

                    System.out.println("Please Select Between 0 - 6.");

            }

        }

    }

}