package com.ldxy.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ldxy.dao.DepartmentDao;
import com.ldxy.dao.EmployeeDao;
import com.ldxy.domain.Employee;
import com.ldxy.service.EmployeeService;
import com.ldxy.vo.EmployeeVo;
import org.apache.commons.beanutils.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.*;

@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeDao, Employee> implements EmployeeService {

    @Autowired
    private DepartmentDao departmentDao;

    @Override
    public List<EmployeeVo> findEmployees(Employee employee) throws IOException {
        return baseMapper.selectEmployeesByProperties(employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveEmployee(EmployeeVo employeeVo) throws Exception {
        Long pid = departmentDao.selectDepartmentIdByName(employeeVo.getDepartmentName());
        Employee employee = new Employee();
        BeanUtils.copyProperties(employee, employeeVo);
        employee.setPid(pid);
        baseMapper.insertEmployee(employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveEmployees(List<EmployeeVo> employees) throws Exception {
        List<Employee> employeeList = new ArrayList<>();
        for (EmployeeVo ev : employees) {
            Employee employee = new Employee();
            BeanUtils.copyProperties(employee, ev);
            Long pid = departmentDao.selectDepartmentIdByName(ev.getDepartmentName());
            employee.setPid(pid);
            employeeList.add(employee);
        }
        baseMapper.insertEmployees(employeeList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateEmployee(EmployeeVo employeeVo) throws Exception {
        Long pid = departmentDao.selectDepartmentIdByName(employeeVo.getDepartmentName());
        Employee employee = new Employee();
        BeanUtils.copyProperties(employee, employeeVo);
        employee.setPid(pid);
        baseMapper.updateEmployee(employee);
    }

    @Override
    public List<EmployeeVo> getEmployeesWithDepartment(Employee employee) {
        return baseMapper.selectEmployeesByProperties(employee);
    }

    @Override
    public void deleteEmployee(String id) {
        baseMapper.deleteById(id);
    }

    @Override
    public List<Map<String, Object>> countEmployeesByDepartment() {
        return baseMapper.countEmployeesByDepartment();
    }

    @Override
    public IPage<EmployeeVo> findEmployeesByPage(int current, int size, Employee employee) {
        Page<EmployeeVo> page = new Page<>(current, size);
        return baseMapper.selectEmployeesByPage(page, employee);
    }
}
