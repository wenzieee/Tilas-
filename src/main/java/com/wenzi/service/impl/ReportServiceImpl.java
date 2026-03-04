package com.wenzi.service.impl;

import com.wenzi.mapper.EmpMapper;
import com.wenzi.mapper.StudentMapper;
import com.wenzi.pojo.ClazzSizeOption;
import com.wenzi.pojo.JobOption;
import com.wenzi.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public JobOption getEmpJobData() {
        List<Map<String,Object>> list = empMapper.countEmpJobData();

        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();
        return new JobOption(jobList,dataList);
    }

    @Override
    public List<Map> getEmpGenderData() {
        List<Map> genderList = empMapper.countEmpGenderData();
        return genderList;
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        return studentMapper.getStudentDegreeData();
    }

    @Override
    public ClazzSizeOption getClazzData() {
        List<Map<String, Object>> clazzList = studentMapper.getClazzData();
        List<Object> clazz = clazzList.stream().map(dateMap -> dateMap.get("clazz")).toList();
        List<Object> numList = clazzList.stream().map(dateMap -> dateMap.get("num")).toList();
        return new ClazzSizeOption(clazz,numList);
    }

}
