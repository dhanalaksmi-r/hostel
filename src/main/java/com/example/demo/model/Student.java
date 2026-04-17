package com.example.demo.model;

import jakarta.persistence.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;


@Entity
@Table(name = "STUDENT")
public class Student {

    @Id
    @Column(name = "STUDENT_ID")
    private String studentId;

    @Column(name = "STUDENT_NAME")
    private String studentName;

    @Column(name = "STUDENT_GENDER")
    private String studentGender;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "STUDENT_DOB")
    private Date studentDob;


    @Column(name = "STUDENT_PH")
    private String studentPh;

    @Column(name = "STUDENT_MAIL")
    private String studentMail;

    @Column(name = "ADM_YEAR")
    private int admYear;

    @Column(name = "STUDENT_DEPT")
    private String studentDept;

    @Column(name = "ROOM_NO")
    private int roomNo;

    // GETTERS
    public String getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getStudentGender() { return studentGender; }
    public Date getStudentDob() { return studentDob; }
    public String getStudentPh() { return studentPh; }
    public String getStudentMail() { return studentMail; }
    public int getAdmYear() { return admYear; }
    public String getStudentDept() { return studentDept; }
    public int getRoomNo() { return roomNo; }

    // SETTERS
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public void setStudentGender(String studentGender) { this.studentGender = studentGender; }
    public void setStudentDob(Date studentDob) { this.studentDob = studentDob; }
    public void setStudentPh(String studentPh) { this.studentPh = studentPh; }
    public void setStudentMail(String studentMail) { this.studentMail = studentMail; }
    public void setAdmYear(int admYear) { this.admYear = admYear; }
    public void setStudentDept(String studentDept) { this.studentDept = studentDept; }
    public void setRoomNo(int roomNo) { this.roomNo = roomNo; }
}

