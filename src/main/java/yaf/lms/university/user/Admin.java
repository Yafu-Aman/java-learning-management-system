
package yaf.lms.university.user;


public class Admin extends User {
     public Admin(String username, String password) {
        super(username, password);
    }

    @Override
    public void showMenu() {
        System.out.println("Admin Dashboard");
        System.out.println("Manage users, courses, reports, etc.");
    }
    
}
