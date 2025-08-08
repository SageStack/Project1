/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package course.selection.system;

/**
 *
 * @author shalukahewapatha
 */
public class PrerequisiteRule implements EligibilityRule {
    @Override
    public EligibilityResult validate(Student student, Course course, EnrollmentManager ctx) {
        if (course.getPrerequisites().isEmpty()) return EligibilityResult.success();
        for (String pre : course.getPrerequisites()) {
            if (!student.isEnrolled(pre)) {
                return EligibilityResult.failure("Missing prerequisite: " + pre + ".");
            }
        }
        return EligibilityResult.success();
    }
}