package admin;

import javax.swing.JOptionPane;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class TimeHelper {
    
    // This method checks the strict Philippine hours
    public static boolean isWithinOperatingHours(String timeStr) {
        try {
            // Converts "09:30 AM" into a time object the computer understands
            DateTimeFormatter df = DateTimeFormatter.ofPattern("hh:mm a");
            LocalTime time = LocalTime.parse(timeStr.toUpperCase(), df);
            
            LocalTime opening = LocalTime.of(9, 30); // 9:30 AM
            LocalTime closing = LocalTime.of(21, 0); // 9:00 PM
            
            if (time.isBefore(opening) || time.isAfter(closing)) {
                JOptionPane.showMessageDialog(null, "Strict Rule: Range is only open 9:30 AM to 9:00 PM!");
                return false;
            }
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid Time Format! Use HH:MM AM/PM (Example: 10:30 AM)");
            return false;
        }
    }
}