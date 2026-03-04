package com.wenzi.service;

import com.wenzi.pojo.ClazzSizeOption;
import com.wenzi.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    JobOption getEmpJobData();

    List<Map> getEmpGenderData();

    List<Map<String, Object>> getStudentDegreeData();

    ClazzSizeOption getClazzData();
}
