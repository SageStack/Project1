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
import java.util.stream.Collectors;

public class EnrollmentManager {
    private final Map<String, Course> coursesByCode = new TreeMap<>();
    private final Map<String, Student> studentsById = new TreeMap<>();
    private final List<EligibilityRule> rules = new ArrayList<>();

    public void init() throws Exception {
        FileManager.ensureDataFiles();
        coursesByCode.clear();
        studentsById.clear();
        coursesByCode.putAll(FileManager.readCourses());
        FileManager.readEnrollments(coursesByCode, studentsById);
        // Eligibility rules (order matters for messaging UX)
        rules.clear();
        rules.add(new DuplicateRule());
        rules.add(new CourseLimitRule(4)); // <-- hard limit as requested
        rules.add(new PrerequisiteRule());
    }

    public Student getOrCreateStudent(String id, String name) {
        return studentsById.computeIfAbsent(id.trim().toUpperCase(), k -> new Student(k, name));
    }

    public void printAllCourses() {
        if (coursesByCode.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        coursesByCode.values().forEach(System.out::println);
    }

    public List<Course> searchCourses(String keyword) {
        if (keyword == null || keyword.isBlank()) return new ArrayList<>(coursesByCode.values());
        String kw = keyword.toLowerCase();
        return coursesByCode.values().stream()
                .filter(c -> c.getCode().toLowerCase().contains(kw) || c.getName().toLowerCase().contains(kw))
                .collect(Collectors.toList());
    }

    public EligibilityResult enrollStudentInCourse(String studentId, String courseCode) {
        Student s = studentsById.get(normalizeId(studentId));
        if (s == null) return EligibilityResult.failure("Student not found.");
        Course c = coursesByCode.get(normalizeCode(courseCode));
        if (c == null) return EligibilityResult.failure("Course code not found.");

        // Validate with rules
        for (EligibilityRule r : rules) {
            EligibilityResult res = r.validate(s, c, this);
            if (!res.ok()) {
                return res;   // <-- this now compiles; ok() returns boolean
            }
        }
        boolean added = s.enroll(c);
        return added ? EligibilityResult.success() : EligibilityResult.failure("Unknown error enrolling.");
    }

    public boolean dropStudentCourse(String studentId, String courseCode) {
        Student s = studentsById.get(normalizeId(studentId));
        if (s == null) return false;
        return s.drop(courseCode);
    }

    public void printStudentEnrollments(String studentId) {
        Student s = studentsById.get(normalizeId(studentId));
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        if (s.getEnrolled().isEmpty()) {
            System.out.println("You are not enrolled in any courses.");
            return;
        }
        System.out.println("Your enrolled courses (" + s.getEnrolledCount() + "):");
        s.getEnrolled().forEach(System.out::println);
    }

    public void saveEnrollments() throws Exception {
        FileManager.writeEnrollments(studentsById.values());
    }

    private String normalizeCode(String c) { return c == null ? null : c.trim().toUpperCase(); }
    private String normalizeId(String i) { return i == null ? null : i.trim().toUpperCase(); }
}