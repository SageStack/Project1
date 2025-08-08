/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package course.selection.system;

/**
 *
 * @author shalukahewapatha
 */
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Student extends Person {
    // Store Course objects to demonstrate OOP relations
    private final Set<Course> enrolled = new LinkedHashSet<>();

    public Student(String id, String name) { super(id, name); }

    public Set<Course> getEnrolled() { return enrolled; }

    public boolean enroll(Course c) {
        return enrolled.add(Objects.requireNonNull(c));
    }

    public boolean drop(String courseCode) {
        return enrolled.removeIf(c -> c.getCode().equalsIgnoreCase(courseCode));
    }

    public int getEnrolledCount() { return enrolled.size(); }

    public boolean isEnrolled(String code) {
        return enrolled.stream().anyMatch(c -> c.getCode().equalsIgnoreCase(code));
    }
}