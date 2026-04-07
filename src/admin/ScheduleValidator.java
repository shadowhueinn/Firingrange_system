
package admin;

import javax.swing.JOptionPane;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ScheduleValidator {

    /**
     * Strictly validates the inputs for a new shooting range slot.
     * Rules: Lane A-D, Capacity 1-8, Time 9:30 AM to 9:00 PM.
     */
    public static boolean isValid(String lane, String capacityStr, String timeStr) {
        
        // 1. Lane Validation (Must contain Lane A, B, C, or D)
        if (lane == null || !lane.matches(".*[A-D].*")) {
            JOptionPane.showMessageDialog(null, "Error: Please select a valid Lane (A-D).");
            return false;
        }

        // 2. Capacity Validation (Strict 1 to 8)
        try {
            int capacity = Integer.parseInt(capacityStr);
            if (capacity < 1 || capacity > 8) {
                JOptionPane.showMessageDialog(null, "Error: Capacity must be between 1 and 8.");
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Please enter a valid number for Capacity.");
            return false;
        }

        // 3. Philippines Time Validation (9:30 AM to 9:00 PM)
        try {
            // Converts "09:30 AM" into a time object
            DateTimeFormatter df = DateTimeFormatter.ofPattern("hh:mm a");
            LocalTime time = LocalTime.parse(timeStr.toUpperCase(), df);
            
            LocalTime opening = LocalTime.of(9, 30); // 9:30 AM
            LocalTime closing = LocalTime.of(21, 0); // 9:00 PM

            if (time.isBefore(opening) || time.isAfter(closing)) {
                JOptionPane.showMessageDialog(null, "Strict Rule: Range is only open 9:30 AM to 9:00 PM!");
                return false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: Invalid Time Format! Use the picker button.");
            return false;
        }

        return true; // All checks passed
    }
}



