package com.ldxy.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ldxy.domain.Department;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DepartmentDao extends BaseMapper<Department> {

    Long selectDepartmentIdByName(@Param("departmentName") String departmentName);

    List<Department> selectDepartmentsByCondition(@Param("name") String name,
                                                  @Param("descri") String descri);

    int insertDepartments(List<Department> departments);

    List<Department> selectDepartmentsByPids(@Param("pids") List<Long> pids);
}
