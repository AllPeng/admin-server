package org.example.admin.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class StudentDTO {

    @NotBlank(message = "学号不能为空")
    private String studentNo;

    @NotBlank(message = "姓名不能为空")
    private String name;

    private String gender;

    private Integer age;

    private String className;

    private String phone;
}
