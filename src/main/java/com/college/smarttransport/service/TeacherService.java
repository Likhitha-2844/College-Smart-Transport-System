
package com.college.smarttransport.service;

import com.college.smarttransport.entity.Teacher;
import com.college.smarttransport.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    public Teacher addTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    // Update Teacher / Staff
    public Teacher updateTeacher(Long id, Teacher updatedTeacher) {

        Teacher existingTeacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        existingTeacher.setTeacherId(updatedTeacher.getTeacherId());
        existingTeacher.setName(updatedTeacher.getName());
        existingTeacher.setEmail(updatedTeacher.getEmail());
        existingTeacher.setPhone(updatedTeacher.getPhone());
        existingTeacher.setDepartment(updatedTeacher.getDepartment());
        existingTeacher.setDesignation(updatedTeacher.getDesignation());
        existingTeacher.setBusRoute(updatedTeacher.getBusRoute());

        return teacherRepository.save(existingTeacher);
    }

    // Delete Teacher / Staff
    public void deleteTeacher(Long id) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        teacherRepository.delete(teacher);
    }
}
