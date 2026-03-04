package com.wenzi.controller;

import com.wenzi.anno.LogOperation;
import com.wenzi.pojo.Emp;
import com.wenzi.pojo.EmpQueryParam;
import com.wenzi.pojo.PageResult;
import com.wenzi.pojo.Result;
import com.wenzi.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RequestMapping("/emps")
@Slf4j
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

    @GetMapping
    public Result page(EmpQueryParam empQueryParam){
        log.info("分页查询：{}",empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    @LogOperation
    //新增员工功能
    @PostMapping
    public Result save (@RequestBody Emp emp){
        log.info("新增员工：{}",emp);
        empService.save(emp);
        return Result.success();
    }

/*    //删除员工功能
    @DeleteMapping
    public Result delete(@RequestBody Integer[] ids){
        log.info("删除员工：{}", Arrays.toString(ids));
        //empService.delete(ids);
        return Result.success();
    }*/

    @LogOperation
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("删除员工：{}", ids);
        empService.delete(ids);
        return Result.success();
    }


    //根据id查询员工信息功能
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据id查询员工信息：{}",id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    @LogOperation
    //修改员工信息功能
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工信息：{}",emp);
        empService.update(emp);
        return Result.success();
    }

}
