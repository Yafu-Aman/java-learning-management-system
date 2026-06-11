
package yaf.lms.university.assignment;

import java.io.FileWriter;
import java.io.IOException;

public class AssignmentManager {
     public static void submitAssignment(String studentName, String content) {
        try (FileWriter writer = new FileWriter(studentName + "_assignment.txt")) {
            writer.write(content);
            System.out.println("Assignment submitted successfully.");
        } catch (IOException e) {
            System.out.println("Error writing assignment: " + e.getMessage());
        }
    }
    
}
