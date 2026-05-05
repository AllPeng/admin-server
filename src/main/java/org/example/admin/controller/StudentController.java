package org.example.admin.controller;

import org.example.admin.common.Result;
import org.example.admin.dto.StudentDTO;
import org.example.admin.entity.Student;
import org.example.admin.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public Result<List<Student>> list(@RequestParam(required = false) String q) {
        return Result.ok(studentService.list(q));
    }

    @GetMapping("/{id}")
    public Result<Student> get(@PathVariable Long id) {
        Student student = studentService.getById(id);
        if (student == null) {
            return Result.fail(404, "学生不存在");
        }
        return Result.ok(student);
    }

    @PostMapping
    public Result<Student> create(@Valid @RequestBody StudentDTO dto) {
        return Result.ok(studentService.create(dto));
    }

    @PutMapping("/{id}")
    public Result<Student> update(@PathVariable Long id, @Valid @RequestBody StudentDTO dto) {
        return Result.ok(studentService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        studentService.delete(id);
        return Result.ok();
    }
}
