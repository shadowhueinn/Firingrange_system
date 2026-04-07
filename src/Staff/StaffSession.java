package Staff;

public class StaffSession {
    // This holds the unique ID for the logged-in Staff member
    // We use 'static' so the ID stays the same across all windows
    public static int staffId; 

    // Helper method to get the ID as a String for your SQL queries
    public static String getStaffId() {
        return String.valueOf(staffId);
    }
}