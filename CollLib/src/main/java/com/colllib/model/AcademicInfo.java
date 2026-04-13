package com.colllib.model;

import java.io.Serializable;

/**
 * AcademicInfo entity storing student academic details.
 * Maps to the 'academic_info' table. Linked to User via user_id.
 */
public class AcademicInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    private int academicId;
    private int userId;
    private String studentId;
    private String courseEnrolled;
    private String level;
    private int year;

    // ─── Constructors ────────────────────────────────────────

    public AcademicInfo() {}

    public AcademicInfo(int userId, String studentId, String courseEnrolled, String level, int year) {
        this.userId = userId;
        this.studentId = studentId;
        this.courseEnrolled = courseEnrolled;
        this.level = level;
        this.year = year;
    }

    // ─── Getters & Setters ───────────────────────────────────

    public int getAcademicId() { return academicId; }
    public void setAcademicId(int academicId) { this.academicId = academicId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getCourseEnrolled() { return courseEnrolled; }
    public void setCourseEnrolled(String courseEnrolled) { this.courseEnrolled = courseEnrolled; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    @Override
    public String toString() {
        return "AcademicInfo{" +
                "studentId='" + studentId + '\'' +
                ", course='" + courseEnrolled + '\'' +
                ", level='" + level + '\'' +
                ", year=" + year +
                '}';
    }
}
