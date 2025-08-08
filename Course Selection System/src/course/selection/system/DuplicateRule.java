/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package course.selection.system;

/**
 *
 * @author shalukahewapatha
 */
public class DuplicateRule implements EligibilityRule {
    @Override
    public EligibilityResult validate(Student student, Course course, EnrollmentManager ctx) {
        if (student.isEnrolled(course.getCode())) {
            return EligibilityResult.failure("You are already enrolled in " + course.getCode() + ".");
        }
        return EligibilityResult.success();
    }
}