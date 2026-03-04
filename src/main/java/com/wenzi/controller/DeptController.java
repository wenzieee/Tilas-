package com.wenzi.controller;

import com.wenzi.anno.LogOperation;
import com.wenzi.pojo.Dept;
import com.wenzi.pojo.Result;
import com.wenzi.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    //部门查询功能
    //@RequestMapping(value = "/depts",method = RequestMethod.GET)
    @GetMapping("/depts")
    public Result list(){
        //System.out.println("查询全部部门数据");
        log.info("查询全部部门数据");
        List<Dept> Deptlist = deptService.findAll();
        return Result.success(Deptlist);
    }

    @LogOperation
    @DeleteMapping("/depts")
//    public Result delete(@RequestParam(value = "id",required = false) Integer id){
//        System.out.println("根据ID删除部门数据"+ id);
//        return Result.success();
//    }
    //部门删除功能
    //省略掉@RequestParam，前端传参时，参数名必须和形参名一致
    public Result delete(Integer id){
        //System.out.println("根据ID删除部门数据"+ id);
        //log.info("根据ID删除部门数据"+ id);
        log.info("根据ID删除部门数据:{}",id);
        deptService.deleteById(id);
        return Result.success();
    }

    @LogOperation
    //部门添加功能
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept){
        //System.out.println("添加部门数据"+ dept);
        log.info("添加部门数据:{}",dept);
        deptService.add(dept);
        return Result.success();
    }

    //根据id查询部门功能
    @GetMapping("/depts/{id}")
    public Result findById(@PathVariable Integer id){
        //System.out.println("根据ID查询部门数据"+ id);
        log.info("根据ID查询部门数据:{}",id);
        Dept dept = deptService.findById(id);
        return Result.success(dept);
    }

    @LogOperation
    //修改部门功能
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept){
        //System.out.println("修改部门数据"+ dept);
        log.info("修改部门数据:{}",dept);
        deptService.update(dept);
        return Result.success();
    }


}
