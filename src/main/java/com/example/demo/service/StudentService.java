package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.model.Room;
import com.example.demo.repository.StudentRepository;
import com.example.demo.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepo;
    private final RoomRepository roomRepo;

    public StudentService(StudentRepository studentRepo, RoomRepository roomRepo) {
        this.studentRepo = studentRepo;
        this.roomRepo = roomRepo;
    }

    // GET ALL
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    // ADD WITH VALIDATION
    public String addStudent(Student s) {

        Room room = roomRepo.findById(s.getRoomNo()).orElse(null);

        if (room == null) {
            return "Room does not exist";
        }

        int count = studentRepo.countByRoomNo(s.getRoomNo());

        if (count >= room.getBedCount()) {
            return "Room is full";
        }

        studentRepo.save(s);
        return "Student added successfully";
    }

    // UPDATE
    public Student updateStudent(String id, Student updated) {
        Student existing = studentRepo.findById(id).orElse(null);

        if (existing != null) {
            existing.setStudentName(updated.getStudentName());
            existing.setStudentGender(updated.getStudentGender());
            existing.setStudentDob(updated.getStudentDob());
            existing.setStudentPh(updated.getStudentPh());
            existing.setStudentMail(updated.getStudentMail());
            existing.setAdmYear(updated.getAdmYear());
            existing.setStudentDept(updated.getStudentDept());
            existing.setRoomNo(updated.getRoomNo());

            return studentRepo.save(existing);
        }
        return null;
    }

    // DELETE
    public void deleteStudent(String id) {
        studentRepo.deleteById(id);
    }

    // SEARCH
    public List<Student> searchByName(String name) {
        return studentRepo.findByStudentNameContaining(name);
    }
}
