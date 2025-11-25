/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkgfinal;

/**
 *
 * @author zanor
 */

public class GraduateStudent extends Student
{
    private final String thesisTitle;
    private final double researchScore;
    
    public GraduateStudent(String studentID, String name, int age,
                           String thesisTitle, double researchScore) 
    {
        super(studentID, name, age);
        this.thesisTitle = thesisTitle;
        this.researchScore = researchScore;
    }
    
    @Override
    public String calculateGrade() 
    {
        if (researchScore >= 90) return "Distinction";
        else if (researchScore >= 80) return "Pass with Merit";
        else if (researchScore >= 70) return "Pass";
        else return "Fail";
    }
    
    public String getThesisTitle() { return thesisTitle; }
    public double getResearchScore() { return researchScore; }
}
