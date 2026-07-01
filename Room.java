import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
public class Room {
    Scanner sc = new Scanner(System.in);

    private ArrayList<String> staffNames = new ArrayList<>();
    private ArrayList<String> staffDepartments = new ArrayList<>();
    private int roomNo;
    private String roomType;
    private double pricePerDay;
    private boolean booked;
    private boolean ac;

    private double rating;
    private int roomSize;

    private String customerName;
    private String phone;
    private String aadhar;

    private int days;
    private boolean foodPackage;
    private boolean refundable;

    private double totalBill;

    private LocalDate checkInDate;
    private LocalTime checkInTime;

    private LocalDate checkOutDate;
    private LocalTime checkOutTime;

    private String[] features;

    public Room(int roomNo, String roomType, double pricePerDay, boolean ac) {

        this.roomNo = roomNo;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.ac = ac;

        booked = false;

        rating = 8.4;

        roomSize = 151;

        features = new String[]{
                "Free WiFi",
                "Air Conditioned",
                "Sound Proof Room",
                "Premium Bedding",
                "Smart TV",
                "Mini Refrigerator",
                "Tea/Coffee Maker",
                "Complimentary Water",
                "Digital Door Lock",
                "Laundry Service",
                "Daily Housekeeping",
                "24x7 Room Service",
                "Welcome Drink"
        };
    }

    //--------------- Getters -----------------

    public int getRoomNo() {
        return roomNo;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public boolean isBooked() {
        return booked;
    }

    public boolean isAc() {
        return ac;
    }

    public double getRating() {
        return rating;
    }

    public int getRoomSize() {
        return roomSize;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAadhar() {
        return aadhar;
    }

    public int getDays() {
        return days;
    }

    public boolean isFoodPackage() {
        return foodPackage;
    }

    public boolean isRefundable() {
        return refundable;
    }

    public double getTotalBill() {
        return totalBill;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalTime getCheckInTime() {
        return checkInTime;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public LocalTime getCheckOutTime() {
        return checkOutTime;
    }

    public String[] getFeatures() {
        return features;
    }

    //--------------- Setters -----------------

    public void setBooked(boolean booked) {
        this.booked = booked;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAadhar(String aadhar) {
        this.aadhar = aadhar;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public void setFoodPackage(boolean foodPackage) {
        this.foodPackage = foodPackage;
    }

    public void setRefundable(boolean refundable) {
        this.refundable = refundable;
    }

    public void setTotalBill(double totalBill) {
        this.totalBill = totalBill;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public void setCheckInTime(LocalTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public void setCheckOutTime(LocalTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    //------------- Display Room -----------------

    public void displayRoomDetails() {

        System.out.println("\n========================================");
        System.out.println("ROOM DETAILS");
        System.out.println("========================================");

        System.out.println("Room Number      : " + roomNo);
        System.out.println("Room Type        : " + roomType);
        System.out.println("Price Per Day    : Rs." + pricePerDay);
        System.out.println("AC Room          : " + (ac ? "Yes" : "No"));
        System.out.println("Rating           : " + rating + "/10");
        System.out.println("Room Size        : " + roomSize + " sqft");
        System.out.println("Capacity         : Sleeps 2 Adults");

        System.out.println("\nAdvanced Features");

        for (String f : features) {
            System.out.println("✔ " + f);
        }

        System.out.println("========================================");
    }

    //------------- Bill -----------------
    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }


    public void displayBill() {

        System.out.println("\n====================================");
        System.out.println("          HOTEL BILL");
        System.out.println("====================================");

        System.out.println("Customer Name : " + customerName);
        System.out.println("Room Number   : " + roomNo);
        System.out.println("Room Type     : " + roomType);

        System.out.println("Price/Day     : Rs." + pricePerDay);

        if(foodPackage)
            System.out.println("Food Package  : Rs.700");

        if(refundable)
            System.out.println("Refund Option : Rs.1000");

        System.out.println("Days          : " + days);

        System.out.println("------------------------------");

        System.out.println("Total Amount  : Rs." + totalBill);

        System.out.println("------------------------------");

        System.out.println("Check-In Date : " + checkInDate);
        System.out.println("Check-In Time : " + checkInTime);

        System.out.println("====================================");
    }
    //===================================================
    // DISPLAY FOOD MENU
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

    //===================================================
    // MANAGE STAFF
    //===================================================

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
