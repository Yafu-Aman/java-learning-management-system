
package yaf.lms.university.grade;


public class Gradebook {
     private double[] grades;

    public Gradebook(int numStudents) {
        grades = new double[numStudents];
    }

    public void setGrade(int index, double grade) {
        if (index >= 0 && index < grades.length) {
            grades[index] = grade;
        }
    }

    public void showGrades() {
        System.out.println("Gradebook:");
        for (int i = 0; i < grades.length; i++) {
            System.out.println("Student " + (i+1) + ": " + grades[i]);
        }
    }
    
}
