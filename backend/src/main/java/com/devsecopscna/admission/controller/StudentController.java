package com.devsecopscna.admission.controller;

import com.devsecopscna.admission.model.Student;
import com.devsecopscna.admission.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")          // allows the HTML frontend to call this API
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    // ── HEALTH CHECK ──────────────────────────────────────────────────
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> resp = new HashMap<>();
        resp.put("status", "UP");
        resp.put("service", "DevSecOps.CloudnAI Admission API");
        return ResponseEntity.ok(resp);
    }

    // ── GET ALL STUDENTS ──────────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = repo.findAll();
        return ResponseEntity.ok(students);
    }

    // ── GET STUDENT BY ID ─────────────────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        return repo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> {
                    Map<String, String> err = new HashMap<>();
                    err.put("message", "Student not found with id: " + id);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
                });
    }

    // ── REGISTER NEW STUDENT ──────────────────────────────────────────
    @PostMapping
    public ResponseEntity<?> registerStudent(@Valid @RequestBody Student student) {
        // Check for duplicate email
        if (repo.existsByEmail(student.getEmail())) {
            Map<String, String> err = new HashMap<>();
            err.put("message", "A student with email '" + student.getEmail() + "' is already registered.");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(err);
        }

        Student saved = repo.save(student);

        Map<String, Object> resp = new HashMap<>();
        resp.put("message", "Student registered successfully!");
        resp.put("student", saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    // ── DELETE STUDENT BY ID ──────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            Map<String, String> err = new HashMap<>();
            err.put("message", "Student not found with id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
        }
        repo.deleteById(id);
        Map<String, String> resp = new HashMap<>();
        resp.put("message", "Student with id " + id + " deleted successfully.");
        return ResponseEntity.ok(resp);
    }

    // ── TOTAL COUNT ───────────────────────────────────────────────────
    @GetMapping("/count")
    public ResponseEntity<Map<String, Long>> getCount() {
        Map<String, Long> resp = new HashMap<>();
        resp.put("total", repo.count());
        return ResponseEntity.ok(resp);
    }
}
