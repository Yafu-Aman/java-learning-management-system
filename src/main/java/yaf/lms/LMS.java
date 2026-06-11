package yaf.lms;

import yaf.lms.university.auth.AuthManager;
import yaf.lms.university.user.*;
import yaf.lms.university.course.*;
import yaf.lms.university.assignment.*;
import yaf.lms.university.grade.*;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class LMS {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String[] loginInfo = AuthManager.login();
            String username = loginInfo[0];
            String password = loginInfo[1];
            
            User user = null;
            if ("admin".equals(username) && "admin123".equals(password)) {
                user = new Admin(username, password);
            } else if ("teach".equals(username) && "teach123".equals(password)) {
                user = new Instructor(username, password);
            } else if ("stud".equals(username) && "stud123".equals(password)) {
                user = new Student(username, password);
            } else {
                System.out.println("Invalid credentials.");
                return;
            }
            
            user.showMenu();
            
            if (user instanceof Admin) {
                System.out.println("Welcome Admin! Viewing student submissions and grades...");
                
                File folder = new File(".");
                File[] files = folder.listFiles((dir, name) -> name.endsWith("_assignment.txt"));
                
                if (files != null && files.length > 0) {
                    for (File file : files) {
                        System.out.println("\n--- Assignment File: " + file.getName() + " ---");
                        
                        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                            String line;
                            while ((line = reader.readLine()) != null) {
                                System.out.println(line);
                            }
                        } catch (IOException e) {
                            System.out.println("Error reading assignment file.");
                        }
                        
                        String gradeFile = file.getName().replace("_assignment.txt", "_grade.txt");
                        File gFile = new File(gradeFile);
                        if (gFile.exists()) {
                            try (BufferedReader gradeReader = new BufferedReader(new FileReader(gFile))) {
                                String grade = gradeReader.readLine();
                                System.out.println("Grade: " + grade);
                            } catch (IOException e) {
                                System.out.println("Error reading grade file.");
                            }
                        } else {
                            System.out.println("Grade: Not yet graded.");
                        }
                    }
                } else {
                    System.out.println("No student submissions found.");
                }
            }
            
            else if (user instanceof Instructor) {
                System.out.println("Welcome Instructor! Uploading course material...");
                
                Course course = new Course("Java Programming", "OOP, Exception Handling, File I/O");
                course.addMaterial("Week 1 - Introduction");
                course.addMaterial("Week 2 - Classes and Objects");
                FileManager.saveCourse(course, "course.ser");
                
                System.out.println("Course materials saved.");
                
                try {
                    System.out.print("Enter student username to grade: ");
                    String studentUser = scanner.nextLine();
                    
                    File file = new File(studentUser + "_assignment.txt");
                    if (file.exists()) {
                        System.out.println("Assignment content:");
                        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                            String line;
                            while ((line = reader.readLine()) != null) {
                                System.out.println(line);
                            }
                        }
                        
                        System.out.print("Enter grade to assign: ");
                        String grade = scanner.nextLine();
                        
                        try (FileWriter writer = new FileWriter(studentUser + "_grade.txt")) {
                            writer.write(grade);
                        }
                        System.out.println("Grade saved for " + studentUser);
                    } else {
                        System.out.println("No assignment found for " + studentUser);
                    }
                } catch (IOException e) {
                    System.out.println("Error processing grading.");
                }
            }
            
            else if (user instanceof Student) {
                System.out.println("Welcome Student! Please submit your assignment:");
                String content = scanner.nextLine();
                AssignmentManager.submitAssignment(username, content);
                
                System.out.println("Assignment submitted.");
                
                Course course = FileManager.loadCourse("course.ser");
                if (course != null) {
                    System.out.println("\nHere are your course materials:");
                    course.showCourse();
                } else {
                    System.out.println("Course material not found.");
                }
                
                try {
                    File gradeFile = new File(username + "_grade.txt");
                    if (gradeFile.exists()) {
                        try (BufferedReader reader = new BufferedReader(new FileReader(gradeFile))) {
                            String grade = reader.readLine();
                            System.out.println("\nYour Grade: " + grade);
                        }
                    } else {
                        System.out.println("\nYour grade has not been posted yet.");
                    }
                } catch (IOException e) {
                    System.out.println("Error reading grade file.");
                }
            }
        }
    }
}
