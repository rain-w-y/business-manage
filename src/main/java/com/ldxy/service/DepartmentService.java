package com.ldxy.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ldxy.domain.Department;

import java.util.List;

public interface DepartmentService extends IService<Department> {

    List<Department> findDepartments(String name, String descri);

    IPage<Department> findDepartmentsByPage(int current, int size, String name, String descri);

    void saveDepartment(Department department);

    void saveDepartments(List<Department> departments);

    void updateDepartment(Department department);

    void deleteDepartment(Long pid);

    List<Department> findDepartmentsByPids(List<Long> pids);
}
