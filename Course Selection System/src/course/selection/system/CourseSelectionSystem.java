/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package course.selection.system;

/**
 *
 * @author shalukahewapatha
 */
import java.util.*;

public class CourseSelectionSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EnrollmentManager manager = new EnrollmentManager();

        // Load or initialize files
        try {
            manager.init();
        } catch (Exception e) {
            System.out.println("Failed to initialize data: " + e.getMessage());
            return;
        }

        // Simple login (creates student if not exists)
        System.out.println("=== AUT Course Selection System ===");
        System.out.print("Enter your Student ID (e.g., S001): ");
        String sid = sc.nextLine().trim();
        System.out.print("Enter your full name: ");
        String name = sc.nextLine().trim();
        Student current = manager.getOrCreateStudent(sid, name);

        // Main loop
        while (true) {
            printMenu();
            int choice = readInt(sc, "Choose an option: ");
            switch (choice) {
                case 1 -> manager.printAllCourses();
                case 2 -> {
                    System.out.print("Search keyword (code/name/level): ");
                    String kw = sc.nextLine().trim();
                    manager.searchCourses(kw).forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("Enter course code to ENROLL: ");
                    String code = sc.nextLine().trim().toUpperCase();
                    var result = manager.enrollStudentInCourse(current.getId(), code);
                    System.out.println(result.message());
                }
                case 4 -> {
                    System.out.print("Enter course code to DROP: ");
                    String code = sc.nextLine().trim().toUpperCase();
                    boolean ok = manager.dropStudentCourse(current.getId(), code);
                    System.out.println(ok ? "Dropped successfully." : "You were not enrolled in that course.");
                }
                case 5 -> manager.printStudentEnrollments(current.getId());
                case 6 -> {
                    try {
                        manager.saveEnrollments();
                        System.out.println("Saved. Bye!");
                    } catch (Exception e) {
                        System.out.println("Save failed: " + e.getMessage());
                    }
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. View all courses");
        System.out.println("2. Search courses");
        System.out.println("3. Enroll in a course");
        System.out.println("4. Drop a course");
        System.out.println("5. View my enrolled courses");
        System.out.println("6. Save & Exit");
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}