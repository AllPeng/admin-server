package org.example.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.admin.dto.StudentDTO;
import org.example.admin.entity.Student;

import java.util.List;

public interface StudentService extends IService<Student> {

    List<Student> list(String search);

    Student create(StudentDTO dto);

    Student update(Long id, StudentDTO dto);

    void delete(Long id);
}
