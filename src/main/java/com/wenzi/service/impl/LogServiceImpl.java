package com.wenzi.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.wenzi.mapper.OperateLogMapper;
import com.wenzi.pojo.OperateLog;
import com.wenzi.pojo.PageResult;
import com.wenzi.service.LogService;
import com.wenzi.mapper.OperateLogMapper;
import com.wenzi.pojo.OperateLog;
import com.wenzi.pojo.PageResult;
import com.wenzi.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogServiceImpl implements LogService {
    @Autowired
    private OperateLogMapper operateLogMapper;
    @Override
    public PageResult<OperateLog> page(Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        List<OperateLog> list = operateLogMapper.pageSelect();
        Page<OperateLog> result=  (Page<OperateLog>) list;
        return new PageResult<>(result.getTotal(),result.getResult());
    }
}
