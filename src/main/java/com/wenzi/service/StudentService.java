package com.wenzi.service;

import com.wenzi.pojo.PageResult;
import com.wenzi.pojo.Student;
import com.wenzi.pojo.StudentQueryParam;
import com.wenzi.pojo.Student;
import com.wenzi.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    PageResult<Student> pageQuery(StudentQueryParam studentQueryParam);

    void deleteByIds(List<Integer> ids);

    void addStudent(Student student);

    Student getInfo(Integer id);

    void updateStudent(Student student);

    void updateViolation(Integer id, Integer score);
}
