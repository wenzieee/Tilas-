package com.wenzi.controller;

import com.wenzi.pojo.*;
import com.wenzi.pojo.Result;
import com.wenzi.service.LogService;
import com.wenzi.pojo.OperateLog;
import com.wenzi.pojo.PageResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/log")
public class LogController {
    @Autowired
    private LogService  logService;
    @GetMapping("/page")
    public Result getLogs(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer pageSize) {
        log.info("获取日志信息");
        PageResult<OperateLog> operateLog = logService.page(page, pageSize);
        return Result.success(operateLog);
    }
}
