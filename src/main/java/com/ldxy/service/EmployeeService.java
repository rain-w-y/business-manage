package com.ldxy.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ldxy.domain.Employee;
import com.ldxy.vo.EmployeeVo;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface EmployeeService extends IService<Employee> {

    public List<EmployeeVo> findEmployees(Employee employee) throws IOException;

    public void saveEmployees(List<EmployeeVo> employees) throws Exception;

    public void updateEmployee(EmployeeVo employeeVo) throws Exception;

    public List<EmployeeVo> getEmployeesWithDepartment(Employee employee);

    public void saveEmployee(EmployeeVo employee) throws Exception;

    public void deleteEmployee(String id);

    public List<Map<String, Object>> countEmployeesByDepartment();

    /**
     * 分页查询员工信息（含部门名称）
     *
     * @param current  当前页码
     * @param size     每页条数
     * @param employee 查询条件
     * @return 分页结果
     */
    IPage<EmployeeVo> findEmployeesByPage(int current, int size, Employee employee);
}
