package com.example.Muic.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity 
public class MusicEntity{
    @Id 
    private long courseId;
    private String courseName;
    public long getCourseId() {
        return courseId;
    }
    public void setCourseId(long courseId) {
        this.courseId = courseId;
    }
    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public String getInstrumentName() {
        return instrumentName;
    }
    public void setInstrumentName(String instrumentName) {
        this.instrumentName = instrumentName;
    }
    public String getInstructorName() {
        return instructorName;
    }
    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }
    public String getSkillLevel() {
        return skillLevel;
    }
    public void setSkillLevel(String skillLevel) {
        this.skillLevel = skillLevel;
    }
    public int getDurationMonths() {
        return durationMonths;
    }
    public void setDurationMonths(int durationMonths) {
        this.durationMonths = durationMonths;
    }
    public double getCourseFee() {
        return courseFee;
    }
    public void setCourseFee(double courseFee) {
        this.courseFee = courseFee;
    }
    public String getCourseMode() {
        return courseMode;
    }
    public void setCourseMode(String courseMode) {
        this.courseMode = courseMode;
    }
    private String instrumentName;
    private String instructorName;
    private String skillLevel;
    private int durationMonths;
    private double courseFee;
      private String courseMode;
}