
package yaf.lms.university.user;


public class Instructor extends User{
    public Instructor(String username, String password) {
        super(username, password);
    }

    @Override
    public void showMenu() {
        System.out.println("Instructor Dashboard");
        System.out.println("Upload materials, grade students, etc.");
    }
    
}
