/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package course.selection.system;

/**
 *
 * @author shalukahewapatha
 */
public record EligibilityResult(boolean ok, String message) {
    public static EligibilityResult success() { 
        return new EligibilityResult(true, "Eligible."); 
    }
    public static EligibilityResult failure(String msg) { 
        return new EligibilityResult(false, msg); 
    }
}
