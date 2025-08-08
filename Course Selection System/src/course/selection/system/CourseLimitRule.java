/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package course.selection.system;

/**
 *
 * @author shalukahewapatha
 */
public class CourseLimitRule implements EligibilityRule {
    private final int maxCourses;
    public CourseLimitRule(int maxCourses) { this.maxCourses = maxCourses; }

    @Override
    public EligibilityResult validate(Student student, Course course, EnrollmentManager ctx) {
        if (student.getEnrolledCount() >= maxCourses) {
            return EligibilityResult.failure("Enrollment denied: max of " + maxCourses + " courses reached.");
        }
        return EligibilityResult.success();
    }
}