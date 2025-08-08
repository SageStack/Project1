/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package course.selection.system;

/**
 *
 * @author shalukahewapatha
 */
import java.util.*;

public class Course {
    private final String code;
    private final String name;
    private final int credits;
    private final List<String> prerequisites; // store codes

    public Course(String code, String name, int credits, List<String> prerequisites) {
        if (code == null || code.isBlank()) throw new IllegalArgumentException("Course code required");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Course name required");
        if (credits <= 0) throw new IllegalArgumentException("Credits must be positive");
        this.code = code.trim().toUpperCase();
        this.name = name.trim();
        this.credits = credits;
        this.prerequisites = new ArrayList<>();
        if (prerequisites != null) {
            for (String p : prerequisites) {
                if (p != null && !p.equalsIgnoreCase("None") && !p.isBlank())
                    this.prerequisites.add(p.trim().toUpperCase());
            }
        }
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public int getCredits() { return credits; }
    public List<String> getPrerequisites() { return Collections.unmodifiableList(prerequisites); }

    @Override public String toString() {
        String prereq = prerequisites.isEmpty() ? "None" : String.join(",", prerequisites);
        return "%s | %s | %d credits | prereq: %s".formatted(code, name, credits, prereq);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return code.equalsIgnoreCase(course.code);
    }

    @Override public int hashCode() {
        return code.toUpperCase().hashCode();
    }
}