package com.wenzi.service;

import com.wenzi.pojo.*;
import com.wenzi.pojo.PageResult;
import com.wenzi.pojo.Clazz;
import com.wenzi.pojo.ClazzQueryParam;

import java.util.List;

public interface ClazzService {
    PageResult<Clazz> pqgeQuery(ClazzQueryParam clazzQueryParam);

    void deleteById(Integer id);

    void addClazz(Clazz clazz);

    Clazz searchById(Integer id);

    void updateClazz(Clazz clazz);

    List<Clazz> list();
}
