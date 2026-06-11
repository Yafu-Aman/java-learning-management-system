
package yaf.lms.university.auth;

import javax.swing.JOptionPane;
public class AuthManager {
    public static String[] login() {
        String username = JOptionPane.showInputDialog("Enter username:");
        String password = JOptionPane.showInputDialog("Enter password:");
        return new String[]{username, password};
    
}
}
