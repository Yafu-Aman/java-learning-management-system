
package yaf.lms.university.course;

import java.io.*;

public class FileManager {
    public static void saveCourse(Course course, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(course);
        } catch (IOException e) {
            System.out.println("Error saving course: " + e.getMessage());
        }
    }

    public static Course loadCourse(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (Course) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading course: " + e.getMessage());
            return null;
        }
    }
    
    
}
