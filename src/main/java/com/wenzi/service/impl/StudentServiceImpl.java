package com.wenzi.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.wenzi.mapper.StudentMapper;
import com.wenzi.pojo.*;
import com.wenzi.pojo.StudentQueryParam;
import com.wenzi.service.StudentService;
import com.wenzi.mapper.StudentMapper;
import com.wenzi.pojo.PageResult;
import com.wenzi.pojo.Student;
import com.wenzi.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public PageResult<Student> pageQuery(StudentQueryParam studentQueryParam) {
        PageHelper.startPage(studentQueryParam.getPage(),studentQueryParam.getPageSize());
        List<Student> list = studentMapper.pageQuery(studentQueryParam);
        Page<Student> page =  (Page<Student>) list;
        return new PageResult<>(page.getTotal(),page.getResult());
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        studentMapper.deleteByIds(ids);
    }

    @Override
    public void addStudent(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        if (student.getViolationCount() == null) {
            student.setViolationCount(0);
        }
        if (student.getViolationScore() == null) {
            student.setViolationScore(0);
        }
        studentMapper.addStudent(student);
    }

    @Override
    public Student getInfo(Integer id) {
        return studentMapper.getInfo(id);
    }

    @Override
    public void updateStudent(Student student) {
        studentMapper.deleteByIds(Arrays.asList(student.getId()));
        studentMapper.addStudent(student);
    }

    @Override
    public void updateViolation(Integer id, Integer score) {
        Student info = studentMapper.getInfo(id);
        Integer violationCount = info.getViolationCount();
        Integer violationScore = info.getViolationScore();
        studentMapper.updateViolation(id,violationCount+1,violationScore+score);
    }
}

