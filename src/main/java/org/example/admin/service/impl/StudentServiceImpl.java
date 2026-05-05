package org.example.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.admin.common.BusinessException;
import org.example.admin.dto.StudentDTO;
import org.example.admin.entity.Student;
import org.example.admin.mapper.StudentMapper;
import org.example.admin.service.StudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {

    @Override
    public List<Student> list(String search) {
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(search)) {
            wrapper.and(w -> w
                    .like(Student::getStudentNo, search)
                    .or()
                    .like(Student::getName, search)
                    .or()
                    .like(Student::getClassName, search));
        }
        wrapper.orderByDesc(Student::getCreateTime);
        return list(wrapper);
    }

    @Override
    public Student create(StudentDTO dto) {
        Student exist = getOne(new LambdaQueryWrapper<Student>().eq(Student::getStudentNo, dto.getStudentNo()));
        if (exist != null) {
            throw new BusinessException("学号已存在");
        }
        Student student = new Student();
        BeanUtils.copyProperties(dto, student);
        save(student);
        return student;
    }

    @Override
    public Student update(Long id, StudentDTO dto) {
        Student student = getById(id);
        if (student == null) {
            throw new BusinessException("学生不存在");
        }
        Student exist = getOne(new LambdaQueryWrapper<Student>()
                .eq(Student::getStudentNo, dto.getStudentNo())
                .ne(Student::getId, id));
        if (exist != null) {
            throw new BusinessException("学号已存在");
        }
        BeanUtils.copyProperties(dto, student);
        student.setId(id);
        updateById(student);
        return student;
    }

    @Override
    public void delete(Long id) {
        Student student = getById(id);
        if (student == null) {
            throw new BusinessException("学生不存在");
        }
        removeById(id);
    }
}
