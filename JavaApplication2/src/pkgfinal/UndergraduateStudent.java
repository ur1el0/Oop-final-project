/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkgfinal;

/**
 *
 * @author zanor
 */

public class UndergraduateStudent extends Student 
{
    private final double gpa;
    private final String major;
    
    public UndergraduateStudent(String studentID, String name, int age,
                                double gpa, String major) {
        super(studentID, name, age);
        this.gpa = gpa;
        this.major = major;
    }
    
    @Override
    public String calculateGrade() 
    {
        if (gpa >= 3.7) return "Honors";
        else if (gpa >= 3.0) return "Good Standing";
        else if (gpa >= 2.0) return "Probation";
        else return "Failing";
    }
    
    public String getMajor() { return major; }
    public double getGpa() { return gpa; }
}