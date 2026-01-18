import java.util.*;

public class AttendanceTracker {
    public static void main(String[] args) {
        Map<String, String> records = new HashMap<>();
        records.put("Student_1", "Present");
        records.put("Student_2", "Absent");
        records.put("Student_3", "Present");
        
        System.out.println("--- Attendance Records ---");
        records.forEach((name, status) -> System.out.println(name + ": " + status));
        System.out.println("--------------------------");
    }
}