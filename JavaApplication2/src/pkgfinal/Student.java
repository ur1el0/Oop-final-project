/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkgfinal;

/**
 *
 * @author zanor
 */
public class Student 
{
    protected String studentID;
    protected String name;
    protected int age;
    
    public Student(String studentID, String name, int age) 
    {
        this.studentID = studentID;
        this.name = name;
        this.age = age;
    }
    
    public String calculateGrade() 
    {
        return "No grading system defined.";
    }
    
    public String displayInfo() 
    {
        return "Student ID: " + studentID + "\nName: " + name + "\nAge: " + age;
    }
    
    public String displayInfo(boolean includeAge) 
    {
        if (includeAge)
        {
            return displayInfo();
        }
        else 
        {
            return "Student ID: " + studentID + "\nName: " + name;
        }
    }
    
    public String displayInfo(String prefix)
    {
        return prefix + "\n" + displayInfo();
    }
}