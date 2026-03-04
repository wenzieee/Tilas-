package com.wenzi.service;

import com.wenzi.pojo.Emp;
import com.wenzi.pojo.EmpQueryParam;
import com.wenzi.pojo.LoginInfo;
import com.wenzi.pojo.PageResult;

import java.util.List;

public interface EmpService {
    //分页查询
    PageResult<Emp> page(EmpQueryParam empQueryParamp);


    void save(Emp emp);

    void delete(List<Integer> ids);

    Emp getInfo(Integer id);

    void update(Emp emp);

    LoginInfo login(Emp emp);
}
