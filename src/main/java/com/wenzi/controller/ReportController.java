package com.wenzi.controller;

import com.wenzi.pojo.ClazzSizeOption;
import com.wenzi.pojo.JobOption;
import com.wenzi.pojo.Result;
import com.wenzi.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {

    @Autowired
    private ReportService reportService;


    @GetMapping("/empJobData")
    public Result getEmpJobData(){
        log.info("统计员工职位人数");
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
        log.info("统计员工性别人数");
        List<Map> genderList = reportService.getEmpGenderData();
        return Result.success(genderList);
    }

    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData(){
        log.info("获取学生学历数据");
        List<Map<String,Object>> list= reportService.getStudentDegreeData();
        return Result.success(list);
    }
    @GetMapping("studentCountData")
    public Result getClazzData(){
        log.info("获取学生班级数据");
        ClazzSizeOption clazzSizeOption= reportService.getClazzData();
        return Result.success(clazzSizeOption);
    }

}
