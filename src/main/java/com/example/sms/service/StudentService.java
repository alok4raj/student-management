package com.example.sms.service;

import com.example.sms.dto.StudentDto;
import com.example.sms.entity.ERole;
import com.example.sms.entity.Role;
import com.example.sms.entity.Student;
import com.example.sms.entity.User;
import com.example.sms.repository.RoleRepository;
import com.example.sms.repository.StudentRepository;
import com.example.sms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder encoder;

    public Student createStudent(StudentDto studentDto) {
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setPhoneNumber(studentDto.getPhoneNumber());
        student.setCourse(studentDto.getCourse());
        student.setYear(studentDto.getYear());
        student = studentRepository.save(student);

        if (studentDto.getUsername() != null && !studentDto.getUsername().isEmpty() &&
                studentDto.getPassword() != null && !studentDto.getPassword().isEmpty()) {

            if (userRepository.existsByUsername(studentDto.getUsername())) {
                throw new RuntimeException("Error: Username is already taken!");
            }

            User user = new User();
            user.setUsername(studentDto.getUsername());
            user.setPassword(encoder.encode(studentDto.getPassword()));

            Role userRole = roleRepository.findByName(ERole.ROLE_USER)
                    .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
            Set<Role> roles = new HashSet<>();
            roles.add(userRole);
            user.setRoles(roles);

            userRepository.save(user);
        }

        return student;
    }

    public Page<Student> getAllStudents(String search, Pageable pageable) {
        if (search != null && !search.isEmpty()) {
            return studentRepository.findByNameContainingIgnoreCaseOrCourseContainingIgnoreCase(search, search,
                    pageable);
        }
        return studentRepository.findAll(pageable);
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Student updateStudent(Long id, StudentDto studentDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setPhoneNumber(studentDto.getPhoneNumber());
        student.setCourse(studentDto.getCourse());
        student.setYear(studentDto.getYear());

        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }
}
