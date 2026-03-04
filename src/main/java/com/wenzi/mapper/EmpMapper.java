package com.wenzi.mapper;


import com.wenzi.pojo.Emp;
import com.wenzi.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {

   /* //查询总记录数
    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
    public Long count();

    //分页查询
    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time desc limit #{start},#{pageSize}")
    public List<Emp> list(Integer start, Integer pageSize);*/

    //基于PageHelper分页查询
    //@Select("select * from emp e left join dept d on e.dept_id = d.id order by e.update_time desc")
    public List<Emp> list(EmpQueryParam empQueryParam);


    //获取到生成的主键
    @Options(useGeneratedKeys = true,keyProperty = "id")
    void insert (Emp emp);


    void deleteByIds(List<Integer> ids);




    Emp getById(Integer id);

    void updateById(Emp emp);

    @MapKey("pos")
    List<Map<String,Object>> countEmpJobData();

    List<Map> countEmpGenderData();

    Emp getByUsernameAndPassword(Emp emp);
}
