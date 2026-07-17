package com.ldxy.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ldxy.domain.Employee;
import com.ldxy.vo.EmployeeVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmployeeDao extends BaseMapper<Employee> {

    List<EmployeeVo> selectEmployeesByProperties(Employee employee);

    int insertEmployees(List<Employee> employees);

    List<EmployeeVo> selectEmployeesByProperties(LambdaQueryWrapper<Employee> queryWrapper);

    void insertEmployee(Employee employee);

    void updateEmployee(Employee employee);

    List<Map<String, Object>> countEmployeesByDepartment();

    IPage<EmployeeVo> selectEmployeesByPage(Page<EmployeeVo> page, @Param("employee") Employee employee);

}
