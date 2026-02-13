package com.learning.demo.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ElementCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Entity
public class Student {

    @Id
    private Integer rollNo;

    private String name;
    private String std;
    private String div;

    @ElementCollection
    private List<String> subjectNames = new ArrayList<>();

    @ElementCollection
    private List<Integer> sem1Marks = new ArrayList<>();

    @ElementCollection
    private List<Integer> sem2Marks = new ArrayList<>();

    private int sem1Total;
    private double sem1Percentage;
    private String sem1Result;

    private int sem2Total;
    private double sem2Percentage;
    private String sem2Result;

    public Integer getRollNo() { return rollNo; }
    public void setRollNo(Integer rollNo) { this.rollNo = rollNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStd() { return std; }
    public void setStd(String std) { this.std = std; }

    public String getDiv() { return div; }
    public void setDiv(String div) { this.div = div; }

    public List<Integer> getSem1Marks() { return sem1Marks; }
    public void setSem1Marks(List<Integer> sem1Marks) { this.sem1Marks = sem1Marks; }

    public List<Integer> getSem2Marks() { return sem2Marks; }
    public void setSem2Marks(List<Integer> sem2Marks) { this.sem2Marks = sem2Marks; }

    public int getSem1Total() { return sem1Total; }
    public void setSem1Total(int sem1Total) { this.sem1Total = sem1Total; }

    public double getSem1Percentage() { return sem1Percentage; }
    public void setSem1Percentage(double sem1Percentage) { this.sem1Percentage = sem1Percentage; }

    public String getSem1Result() { return sem1Result; }
    public void setSem1Result(String sem1Result) { this.sem1Result = sem1Result; }

    public int getSem2Total() { return sem2Total; }
    public void setSem2Total(int sem2Total) { this.sem2Total = sem2Total; }

    public double getSem2Percentage() { return sem2Percentage; }
    public void setSem2Percentage(double sem2Percentage) { this.sem2Percentage = sem2Percentage; }

    public String getSem2Result() { return sem2Result; }
    public void setSem2Result(String sem2Result) { this.sem2Result = sem2Result; }

    public List<String> getSubjectNames(){ return subjectNames;}
    public void setSubjectNames(List<String> subjectNames){this.subjectNames=subjectNames;}
}
