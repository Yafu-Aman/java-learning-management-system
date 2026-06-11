
package yaf.lms.university.user;


public class Student extends User {
    public Student(String username, String password) {
        super(username, password);
    }

    @Override
    public void showMenu() {
        System.out.println("Student Dashboard");
        System.out.println("View materials, submit assignments, etc.");
    }
    
}
