import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;
public class Hotel {

    Scanner sc = new Scanner(System.in);

    private ArrayList<Room> rooms = new ArrayList<>();

    // Staff Details
    private ArrayList<String> staffNames = new ArrayList<>();
    private ArrayList<String> staffDepartments = new ArrayList<>();

    // Constructor
    public Hotel() {

        createRooms();

        // Default Staff
        staffNames.add("Raj");
        staffDepartments.add("Manager");

        staffNames.add("Priya");
        staffDepartments.add("Receptionist");

        staffNames.add("Arun");
        staffDepartments.add("Chef");

        staffNames.add("Kumar");
        staffDepartments.add("House Keeping");
    }

    //===================================================
    // CREATE ALL ROOMS
    //===================================================

    private void createRooms() {

        // Deluxe Rooms
        for (int i = 1; i <= 45; i++) {

            boolean ac = i <= 35;

            rooms.add(new Room(
                    i,
                    "Deluxe",
                    5000,
                    ac
            ));
        }

        // Single Rooms
        for (int i = 46; i <= 100; i++) {

            boolean ac = i <= 90;

            rooms.add(new Room(
                    i,
                    "Single Bed",
                    2500,
                    ac
            ));
        }

        // Double Rooms
        for (int i = 101; i <= 170; i++) {

            boolean ac = i <= 160;

            rooms.add(new Room(
                    i,
                    "Double Bed",
                    3500,
                    ac
            ));
        }

    }

    //===================================================
    // DISPLAY ROOM SUMMARY
    //===================================================

    public void displayAvailableRooms() {

        int deluxe = 0;
        int single = 0;
        int dbl = 0;

        int deluxeAC = 0;
        int singleAC = 0;
        int doubleAC = 0;

        int deluxeNon = 0;
        int singleNon = 0;
        int doubleNon = 0;

        for (Room room : rooms) {

            if (!room.isBooked()) {

                switch (room.getRoomType()) {

                    case "Deluxe":

                        deluxe++;

                        if (room.isAc())
                            deluxeAC++;
                        else
                            deluxeNon++;

                        break;

                    case "Single Bed":

                        single++;

                        if (room.isAc())
                            singleAC++;
                        else
                            singleNon++;

                        break;

                    case "Double Bed":

                        dbl++;

                        if (room.isAc())
                            doubleAC++;
                        else
                            doubleNon++;

                        break;

                }

            }

        }

        System.out.println("\n==============================================================");
        System.out.println("                 AVAILABLE ROOMS");
        System.out.println("==============================================================");

        System.out.printf("%-15s %-12s %-12s %-15s %-12s%n",
                "Room Type",
                "Available",
                "AC",
                "Non-AC",
                "Price/Day");

        System.out.println("--------------------------------------------------------------");

        System.out.printf("%-15s %-12d %-12d %-15d Rs.5000%n",
                "Deluxe",
                deluxe,
                deluxeAC,
                deluxeNon);

        System.out.printf("%-15s %-12d %-12d %-15d Rs.2500%n",
                "Single Bed",
                single,
                singleAC,
                singleNon);

        System.out.printf("%-15s %-12d %-12d %-15d Rs.3500%n",
                "Double Bed",
                dbl,
                doubleAC,
                doubleNon);

        System.out.println("==============================================================");

    }

    //===================================================
    // VIEW ALL ROOMS
    //===================================================

    public void viewAllRooms() {

        System.out.println("\n=========================================================================================");

        System.out.printf("%-10s %-18s %-12s %-10s %-15s%n",
                "Room No",
                "Room Type",
                "Price",
                "AC",
                "Status");

        System.out.println("=========================================================================================");

        for (Room room : rooms) {

            String status;

            if (room.isBooked())
                status = "Booked";
            else
                status = "Available";

            System.out.printf("%-10d %-18s Rs.%-10.0f %-10s %-15s%n",

                    room.getRoomNo(),

                    room.getRoomType(),

                    room.getPricePerDay(),

                    room.isAc() ? "YES" : "NO",

                    status);

        }

        System.out.println("=========================================================================================");

    }

//===================================================
// SEARCH ROOM
// (Part 1B)
//===================================================
    //===================================================
    // SEARCH ROOM AND BOOK ROOM
    //===================================================

    public void searchRoom() {

        displayAvailableRooms();

        System.out.print("\nEnter the Room Number you preferred : ");

        int roomNo = sc.nextInt();

        Room selectedRoom = null;

        for (Room room : rooms) {

            if (room.getRoomNo() == roomNo) {
                selectedRoom = room;
                break;
            }

        }

        if (selectedRoom == null) {

            System.out.println("\nRoom not found.");
            return;

        }

        if (selectedRoom.isBooked()) {

            System.out.println("\nSorry!!");
            System.out.println("This room is already booked.");
            return;

        }

        selectedRoom.displayRoomDetails();

        System.out.println("\nReserve this room?");
        System.out.println("1. Yes(Enter 1)");
        System.out.println("2. No(Enter 2)");

        System.out.print("Choice : ");

        int reserve = sc.nextInt();

        if (reserve != 1) {

            System.out.println("\nBooking Cancelled.");
            return;

        }

        bookRoom(selectedRoom);

    }

    //===================================================
    // BOOK ROOM
    //===================================================

    private void bookRoom(Room room) {

        sc.nextLine();

        System.out.println("\n============== CUSTOMER DETAILS ==============");

        System.out.print("Customer Name : ");
        String name = sc.nextLine();

        System.out.print("Phone Number : ");
        String phone = sc.nextLine();

        System.out.print("Aadhar Number : ");
        String aadhar = sc.nextLine();

        System.out.print("Number of Days : ");
        int days = sc.nextInt();

        room.setCustomerName(name);
        room.setPhone(phone);
        room.setAadhar(aadhar);
        room.setDays(days);

        double price = room.getPricePerDay();

        //==========================================
        // FOOD PACKAGE
        //==========================================

        System.out.println();

        System.out.println("Food Package");
        System.out.println("----------------------------------");
        System.out.println("Breakfast");
        System.out.println("Lunch");
        System.out.println("Dinner");
        System.out.println("Extra Snacks");
        System.out.println();
        System.out.println("Rs.700 Per Day");

        System.out.println();

        System.out.println("Add Food Package?");
        System.out.println("1.Yes");
        System.out.println("2.No");

        System.out.print("Choice : ");

        int foodChoice = sc.nextInt();

        if (foodChoice == 1) {

            room.setFoodPackage(true);

            price += 700;

            System.out.println("\nFood Package Added.");

        }

        else {

            room.setFoodPackage(false);

        }

        //==========================================
        // REFUND OPTION
        //==========================================

        System.out.println();

        System.out.println("Refund Options");

        System.out.println("------------------------------");

        System.out.println("1. Non Refundable");
        System.out.println("   Rs.0");

        System.out.println();

        System.out.println("2. Fully Refundable Before 9 July");
        System.out.println("   +Rs.1000");

        System.out.println();

        System.out.print("Choose Option : ");

        int refund = sc.nextInt();

        if (refund == 2) {

            room.setRefundable(true);

            price += 1000;

        }

        else {

            room.setRefundable(false);

        }

        //==========================================
        // BILL
        //==========================================

        double total = price * days;

        room.setTotalBill(total);

        room.setBooked(true);

        room.setCheckInDate(java.time.LocalDate.now());

        room.setCheckInTime(java.time.LocalTime.now());

        System.out.println();

        System.out.println("========================================");

        System.out.println("Room Booked Successfully");

        System.out.println("========================================");

        room.displayBill();

        System.out.println();

        System.out.println("Thank You " + room.getCustomerName());

        System.out.println("We wish you a pleasant stay.");

        System.out.println("Enjoy your vacation!");

    }
    //===================================================
    // MANAGE ROOMS
    //===================================================
    private final String MANAGER_PASSWORD = "admin123";
    public void manageRooms() {
        sc.nextLine();

        System.out.print("Enter Manager Password : ");

        String pass = sc.nextLine();

        if(!pass.equals(MANAGER_PASSWORD)){

            System.out.println("Wrong Password!");

            return;

        }
        while (true) {

            System.out.println("\n========================================");
            System.out.println("          MANAGE ROOMS");
            System.out.println("========================================");
            System.out.println("1. Add New Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. View Booked Rooms");
            System.out.println("4. View Available Rooms");
            System.out.println("5. Update Room Price");
            System.out.println("6. Delete Room");
            System.out.println("7. Check-In Details");
            System.out.println("8. Back");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addRoom();
                    break;

                case 2:
                    viewAllRooms();
                    break;

                case 3:
                    viewBookedRooms();
                    break;

                case 4:
                    displayAvailableRooms();
                    break;

                case 5:
                    updateRoom();
                    break;

                case 6:
                    deleteRoom();
                    break;

                case 7:
                    checkInDetails();
                    break;

                case 8:
                    return;

                default:
                    System.out.println("Invalid Choice.");

            }

        }

    }

    //===================================================
    // ADD ROOM
    //===================================================

    private void addRoom() {

        System.out.print("Room Number : ");
        int roomNo = sc.nextInt();

        sc.nextLine();

        System.out.print("Room Type (Deluxe/Single Bed/Double Bed): ");
        String type = sc.nextLine();

        System.out.print("Price Per Day : ");
        double price = sc.nextDouble();

        System.out.print("AC Room? (true/false) : ");
        boolean ac = sc.nextBoolean();

        rooms.add(new Room(roomNo, type, price, ac));

        System.out.println("\nRoom Added Successfully.");

    }

    //===================================================
    // BOOKED ROOMS
    //===================================================

    private void viewBookedRooms() {

        System.out.println("\n============== BOOKED ROOMS ==============");

        boolean found = false;

        for (Room room : rooms) {

            if (room.isBooked()) {

                found = true;

                System.out.println("--------------------------------");

                System.out.println("Room No : " + room.getRoomNo());
                System.out.println("Customer : " + room.getCustomerName());
                System.out.println("Room Type : " + room.getRoomType());
                System.out.println("Check-In : " + room.getCheckInDate());
                System.out.println("Time : " + room.getCheckInTime());
                System.out.println("Bill : Rs." + room.getTotalBill());

            }

        }

        if (!found) {

            System.out.println("No Rooms Booked.");

        }

    }

    //===================================================
    // UPDATE ROOM PRICE
    //===================================================

    private void updateRoom() {

        System.out.print("\nEnter Room Number : ");

        int roomNo = sc.nextInt();

        for (Room room : rooms) {

            if (room.getRoomNo() == roomNo) {

                System.out.println("Current Price : Rs." + room.getPricePerDay());

                System.out.print("New Price : ");

                double newPrice = sc.nextDouble();

                /*
                   NOTE:

                   In Room.java add this setter

                   public void setPricePerDay(double price){
                       this.pricePerDay = price;
                   }

                */

                room.setPricePerDay(newPrice);

                System.out.println("Room Updated Successfully.");

                return;

            }

        }

        System.out.println("Room Not Found.");

    }

    //===================================================
    // DELETE ROOM
    //===================================================
    public void displayMenu() {

        String[] days = {
                "Monday",
                "Tuesday",
                "Wednesday",
                "Thursday",
                "Friday",
                "Saturday",
                "Sunday"
        };

        String[] roomTypes = {
                "DELUXE ROOM",
                "DOUBLE BED ROOM",
                "SINGLE BED ROOM"
        };

        for (String room : roomTypes) {

            System.out.println("\n========================================================");
            System.out.println("              " + room + " MENU");
            System.out.println("========================================================");

            for (String day : days) {

                System.out.println("\n" + day);

                System.out.println("--------------------------------------");

                System.out.println("Breakfast");
                System.out.println("• Idli");
                System.out.println("• Dosa");
                System.out.println("• Pongal");
                System.out.println("• Bread Toast");
                System.out.println("• Coffee / Tea");

                System.out.println();

                System.out.println("Lunch");
                System.out.println("• Meals");
                System.out.println("• Chicken Biryani");
                System.out.println("• Paneer Butter Masala");
                System.out.println("• Fried Rice");
                System.out.println("• Curd Rice");

                System.out.println();

                System.out.println("Dinner");
                System.out.println("• Chapathi");
                System.out.println("• Noodles");
                System.out.println("• Veg Fried Rice");
                System.out.println("• Pizza");

                System.out.println();

                System.out.println("Extra Snacks");
                System.out.println("• French Fries");
                System.out.println("• Sandwich");
                System.out.println("• Burger");
                System.out.println("• Ice Cream");
                System.out.println("• Fresh Juice");

                System.out.println();
            }
        }

    }


    private void deleteRoom() {

        System.out.print("\nEnter Room Number : ");
        int roomNo = sc.nextInt();

        Iterator<Room> iterator = rooms.iterator();

        while (iterator.hasNext()) {

            Room room = iterator.next();

            if (room.getRoomNo() == roomNo) {

                iterator.remove();

                System.out.println("Room Deleted Successfully.");

                return;
            }
        }

        System.out.println("Room Not Found.");
    }

    //===================================================
    // CHECK-IN DETAILS
    //===================================================

    //===================================================
// CHECK-IN DETAILS
//===================================================

    private void checkInDetails() {

        System.out.println("\n============= CHECK-IN DETAILS =============");

        boolean found = false;

        for (Room room : rooms) {

            if (room.isBooked()) {

                found = true;

                System.out.println("--------------------------------------");

                System.out.println("Room No : " + room.getRoomNo());
                System.out.println("Customer : " + room.getCustomerName());
                System.out.println("Phone : " + room.getPhone());
                System.out.println("Aadhar : " + room.getAadhar());
                System.out.println("Date : " + room.getCheckInDate());
                System.out.println("Time : " + room.getCheckInTime());
            }
        }

        if (!found) {
            System.out.println("No Check-Ins Available.");
        }

    }   // Method ends here

//===================================================
// CHECKOUT ROOM
//===================================================


        public void checkoutRoom() {

            System.out.println("\n======================================");
            System.out.println("          ROOM CHECKOUT");
            System.out.println("======================================");

            System.out.print("Enter Room Number : ");

            int roomNo = sc.nextInt();

            Room room = null;

            for (Room r : rooms) {

                if (r.getRoomNo() == roomNo) {

                    room = r;
                    break;

                }

            }

            if (room == null) {

                System.out.println("Room Not Found.");
                return;

            }

            if (!room.isBooked()) {

                System.out.println("This Room is not Booked.");
                return;

            }

            System.out.println("\nCustomer Name : " + room.getCustomerName());
            System.out.println("Room Type     : " + room.getRoomType());
            System.out.println("Total Bill    : Rs." + room.getTotalBill());

            System.out.println();

            System.out.println("Checkout this Room?");
            System.out.println("1. Yes");
            System.out.println("2. No");

            System.out.print("Choice : ");

            int choice = sc.nextInt();

            if (choice != 1) {

                System.out.println("Checkout Cancelled.");
                return;

            }

            room.setCheckOutDate(java.time.LocalDate.now());

            room.setCheckOutTime(java.time.LocalTime.now());

            System.out.println();

            System.out.println("===========================================");
            System.out.println("             FINAL HOTEL BILL");
            System.out.println("===========================================");

            room.displayBill();

            System.out.println();

            System.out.println("Checkout Date : " + room.getCheckOutDate());
            System.out.println("Checkout Time : " + room.getCheckOutTime());

            System.out.println();

            System.out.println("Payment Received Successfully.");

            room.setBooked(false);

            room.setCustomerName("");
            room.setPhone("");
            room.setAadhar("");

            room.setDays(0);

            room.setFoodPackage(false);

            room.setRefundable(false);

            room.setTotalBill(0);

            room.setCheckInDate(null);

            room.setCheckInTime(null);

            System.out.println();

            System.out.println("Room " + room.getRoomNo() + " is now Available.");

            customerFeedback();

        }

        //===================================================
        // CUSTOMER FEEDBACK
        // (Implemented in Part 2B-2)
        //===================================================
        //===================================================
        // CUSTOMER FEEDBACK
        //===================================================

        private void customerFeedback() {

            sc.nextLine();

            System.out.println("\n========================================");
            System.out.println("         CUSTOMER FEEDBACK");
            System.out.println("========================================");

            int rating;

            while (true) {

                System.out.print("Rate our Hotel (1-5) : ");

                rating = sc.nextInt();

                if (rating >= 1 && rating <= 5)
                    break;

                System.out.println("Please enter a rating between 1 and 5.");

            }

            sc.nextLine();

            System.out.print("Write your Feedback : ");

            String feedback = sc.nextLine();

            System.out.println();

            System.out.println("========================================");

            System.out.print("Your Rating : ");

            for (int i = 0; i < rating; i++) {
                System.out.print("⭐");
            }

            System.out.println();

            System.out.println("----------------------------------------");
            System.out.println("Your Feedback");
            System.out.println("----------------------------------------");
            System.out.println(feedback);

            System.out.println();

            System.out.println("Thank You for staying with us.");

            System.out.println("We truly appreciate your valuable feedback.");

            System.out.println("Your feedback helps us improve our services.");

            System.out.println("We hope your stay was comfortable and memorable.");

            System.out.println("Have a wonderful day!");

            System.out.println("Please visit us again.");

            System.out.println("Safe Journey!");

            System.out.println("========================================");

        }

        //===================================================
        // HOTEL STATISTICS
        //===================================================

        public void hotelStatistics() {

            int booked = 0;
            int available = 0;

            double income = 0;

            for (Room room : rooms) {

                if (room.isBooked()) {

                    booked++;
                    income += room.getTotalBill();

                } else {

                    available++;

                }

            }

            System.out.println("\n========================================");
            System.out.println("          HOTEL STATISTICS");
            System.out.println("========================================");

            System.out.println("Total Rooms        : " + rooms.size());

            System.out.println("Booked Rooms       : " + booked);

            System.out.println("Available Rooms    : " + available);

            System.out.println("Current Revenue    : Rs." + income);

            double occupancy = ((double) booked / rooms.size()) * 100;

            System.out.printf("Occupancy          : %.2f %%\n", occupancy);

            System.out.println("========================================");

        }

        //===================================================
        // SEARCH ROOM OBJECT
        //===================================================

        private Room getRoom(int roomNo) {

            for (Room room : rooms) {

                if (room.getRoomNo() == roomNo) {

                    return room;

                }

            }

            return null;

        }

        //===================================================
        // WELCOME SCREEN
        //===================================================

        public void welcomeScreen() {

            System.out.println();
            System.out.println("****************************************************");
            System.out.println("*                                                  *");
            System.out.println("*        WELCOME TO GRAND PALACE HOTEL             *");
            System.out.println("*                                                  *");
            System.out.println("*      Luxury | Comfort | Hospitality              *");
            System.out.println("*                                                  *");
            System.out.println("****************************************************");

        }

        //===================================================
        // EXIT MESSAGE
        //===================================================

        public void exitMessage() {

            System.out.println();

            System.out.println("==============================================");

            System.out.println("Thank you for using");

            System.out.println("GRAND PALACE HOTEL MANAGEMENT SYSTEM");

            System.out.println();

            System.out.println("Have a Nice Day!");

            System.out.println("Visit Again.");

            System.out.println("==============================================");

        }
    public void manageStaff() {

        while (true) {

            System.out.println("\n========================================");
            System.out.println("          MANAGE STAFF");
            System.out.println("========================================");
            System.out.println("1. Add Staff");
            System.out.println("2. View Staff");
            System.out.println("3. Search Staff");
            System.out.println("4. Update Staff");
            System.out.println("5. Remove Staff");
            System.out.println("6. Back");

            System.out.print("Enter Choice : ");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStaff();
                    break;

                case 2:
                    viewStaff();
                    break;

                case 3:
                    searchStaff();
                    break;

                case 4:
                    updateStaff();
                    break;

                case 5:
                    removeStaff();
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid Choice.");

            }

        }

    }

    //===================================================
    // ADD STAFF
    //===================================================

    //===================================================
// ADD STAFF
//===================================================

    private void addStaff() {

        sc.nextLine();   // Clear the input buffer

        System.out.println("\n========================================");
        System.out.println("            ADD NEW STAFF");
        System.out.println("========================================");

        System.out.print("Enter Staff Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Department : ");
        String department = sc.nextLine();

        // Check for duplicate staff name
        for (String staff : staffNames) {
            if (staff.equalsIgnoreCase(name)) {
                System.out.println("\nStaff already exists.");
                return;
            }
        }

        staffNames.add(name);
        staffDepartments.add(department);

        System.out.println("\n========================================");
        System.out.println("Staff Added Successfully.");
        System.out.println("Name       : " + name);
        System.out.println("Department : " + department);
        System.out.println("========================================");
    }

    //===================================================
    // VIEW STAFF
    //===================================================

    private void viewStaff() {

        System.out.println("\n========================================");

        System.out.printf("%-5s %-20s %-20s%n",
                "ID",
                "NAME",
                "DEPARTMENT");

        System.out.println("========================================");

        for (int i = 0; i < staffNames.size(); i++) {

            System.out.printf("%-5d %-20s %-20s%n",

                    i + 1,

                    staffNames.get(i),

                    staffDepartments.get(i));

        }

    }

    //===================================================
    // SEARCH STAFF
    //===================================================

    private void searchStaff() {

        sc.nextLine();

        System.out.print("Enter Staff Name : ");

        String search = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < staffNames.size(); i++) {

            if (staffNames.get(i).equalsIgnoreCase(search)) {

                found = true;

                System.out.println();

                System.out.println("Staff Found");

                System.out.println("----------------------");

                System.out.println("Name : " + staffNames.get(i));

                System.out.println("Department : " + staffDepartments.get(i));

            }

        }

        if (!found) {

            System.out.println("Staff Not Found.");

        }

    }

    //===================================================
    // UPDATE STAFF
    //===================================================

    private void updateStaff() {

        sc.nextLine();

        System.out.print("Enter Staff Name : ");

        String search = sc.nextLine();

        for (int i = 0; i < staffNames.size(); i++) {

            if (staffNames.get(i).equalsIgnoreCase(search)) {

                System.out.print("Enter New Department : ");

                String dep = sc.nextLine();

                staffDepartments.set(i, dep);

                System.out.println("Updated Successfully.");

                return;

            }

        }

        System.out.println("Staff Not Found.");

    }

    //===================================================
    // REMOVE STAFF
    //===================================================

    private void removeStaff() {

        sc.nextLine();

        System.out.print("Enter Staff Name : ");

        String search = sc.nextLine();

        for (int i = 0; i < staffNames.size(); i++) {

            if (staffNames.get(i).equalsIgnoreCase(search)) {

                staffNames.remove(i);

                staffDepartments.remove(i);

                System.out.println("Staff Removed Successfully.");

                return;

            }

        }
        System.out.println("Staff Not Found.");

    }


}

