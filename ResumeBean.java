/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.csc584.model;

/**
 *
 * @author user
 */
public class ResumeBean {
    
    private String stdName;
    private String stdID;
    private String stdEmail;
    private String stdProgramCode;
    private String stdCareerObjective;
    private double stdCGPA;
    private double stdYearOfExperience;
    private String []stdSkills;
    private boolean stdInternship;

    public ResumeBean(String stdName, String stdID, String stdEmail, String stdProgramCode, String stdCareerObjective, double stdCGPA, double stdYearOfExperience, String []stdSkills,  boolean stdInternship) {
        this.stdName = stdName;
        this.stdID = stdID;
        this.stdEmail = stdEmail;
        this.stdProgramCode = stdProgramCode;
        this.stdCareerObjective = stdCareerObjective;
        this.stdCGPA = stdCGPA;
        this.stdYearOfExperience = stdYearOfExperience;
        this.stdSkills = stdSkills;
        this.stdInternship = stdInternship;
    }
    
    public ResumeBean(){
        
    }

    public String getStdName() {
        return stdName;
    }

    public void setStdName(String stdName) {
        this.stdName = stdName;
    }

    public String getStdID() {
        return stdID;
    }

    public void setStdID(String stdID) {
        this.stdID = stdID;
    }

    public String getStdEmail() {
        return stdEmail;
    }

    public void setStdEmail(String stdEmail) {
        this.stdEmail = stdEmail;
    }

    public String getStdProgramCode() {
        return stdProgramCode;
    }

    public void setStdProgramCode(String stdProgramCode) {
        this.stdProgramCode = stdProgramCode;
    }

    public String getStdCareerObjective() {
        return stdCareerObjective;
    }

    public void setStdCareerObjective(String stdCareerObjective) {
        this.stdCareerObjective = stdCareerObjective;
    }

    public double getStdCGPA() {
        return stdCGPA;
    }

    public void setStdCGPA(double stdCGPA) {
        this.stdCGPA = stdCGPA;
    }

    public double getStdYearOfExperience() {
        return stdYearOfExperience;
    }

    public void setStdYearOfExperience(double stdYearOfExperience) {
        this.stdYearOfExperience = stdYearOfExperience;
    }

    public String []getStdSkills() {
        return stdSkills;
    }

    public void setStdSkills(String stdSkills[]) {
        this.stdSkills = stdSkills;
    }

    

    public boolean isStdInternship() {
        return stdInternship;
    }

    public void setStdInternship(boolean stdInternship) {
        this.stdInternship = stdInternship;
    }

    
    
    public double calculateStrength_7539(){
        
        int L1 = 9;
        int L2 = 3;
        
        int numSkills=0;
        if(stdSkills!=null){
            numSkills = stdSkills.length;
        }
        
        double base = 50 +(L1*5);
        double experience = getStdYearOfExperience()*5;
        double skill = numSkills*(L2+2);
        double total = base+experience+skill;
        
        if(total>100){
            total = 100.0;
        }
        else if(total<0){
            total = 0.0;
        }
        
        return total;
        
    }
    
    
    
}
