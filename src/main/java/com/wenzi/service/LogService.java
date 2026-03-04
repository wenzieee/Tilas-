package com.wenzi.service;

import com.wenzi.pojo.OperateLog;
import com.wenzi.pojo.PageResult;
import com.wenzi.pojo.OperateLog;
import com.wenzi.pojo.PageResult;

public interface LogService {
    PageResult<OperateLog> page(Integer page, Integer pageSize);
}
