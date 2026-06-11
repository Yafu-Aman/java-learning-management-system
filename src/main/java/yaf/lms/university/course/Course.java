
package yaf.lms.university.course;

import java.io.Serializable;
import java.util.ArrayList;

public class Course implements Serializable {
     private String title;
    private String syllabus;
    private ArrayList<String> materials;

    public Course(String title, String syllabus) {
        this.title = title;
        this.syllabus = syllabus;
        this.materials = new ArrayList<>();
    }

    public void addMaterial(String material) {
        materials.add(material);
    }

    public void showCourse() {
        System.out.println("Course: " + title);
        System.out.println("Syllabus: " + syllabus);
        System.out.println("Materials: ");
        for (String m : materials) {
            System.out.println("- " + m);
        }
    }
    
}
