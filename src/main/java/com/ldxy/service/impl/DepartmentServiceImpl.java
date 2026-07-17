package com.ldxy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ldxy.dao.DepartmentDao;
import com.ldxy.domain.Department;
import com.ldxy.service.DepartmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class DepartmentServiceImpl extends ServiceImpl<DepartmentDao, Department>
        implements DepartmentService {

    @Override
    public List<Department> findDepartments(String name, String descri) {
        return baseMapper.selectDepartmentsByCondition(name, descri);
    }

    @Override
    public IPage<Department> findDepartmentsByPage(int current, int size, String name, String descri) {
        Page<Department> page = new Page<>(current, size);
        LambdaQueryWrapper<Department> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(name)) {
            wrapper.like(Department::getName, name);
        }
        if (StringUtils.hasText(descri)) {
            wrapper.like(Department::getDescri, descri);
        }
        wrapper.orderByDesc(Department::getUpdateTime);
        
        return this.page(page, wrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveDepartment(Department department) {
        Department exist = baseMapper.selectDepartmentIdByName(department.getName()) != null
                ? baseMapper.selectById(baseMapper.selectDepartmentIdByName(department.getName()))
                : null;
        if (exist != null) {
            throw new RuntimeException("部门名称 " + department.getName() + " 已存在");
        }
        baseMapper.insert(department);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveDepartments(List<Department> departments) {
        if (departments == null || departments.isEmpty()) {
            throw new RuntimeException("部门列表不能为空");
        }
        
        for (Department dept : departments) {
            Long exist = baseMapper.selectDepartmentIdByName(dept.getName());
            if (exist != null) {
                throw new RuntimeException("部门名称 " + dept.getName() + " 已存在，无法批量插入");
            }
        }
        
        baseMapper.insertDepartments(departments);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDepartment(Department department) {
        Department exist = baseMapper.selectById(department.getPid());
        if (exist == null) {
            throw new RuntimeException("部门ID " + department.getPid() + " 不存在");
        }
        
        if (!exist.getName().equals(department.getName())) {
            Long nameExist = baseMapper.selectDepartmentIdByName(department.getName());
            if (nameExist != null && !nameExist.equals(department.getPid())) {
                throw new RuntimeException("部门名称 " + department.getName() + " 已被其他部门使用");
            }
        }
        
        baseMapper.updateById(department);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDepartment(Long pid) {
        Department exist = baseMapper.selectById(pid);
        if (exist == null) {
            throw new RuntimeException("部门ID " + pid + " 不存在");
        }
        baseMapper.deleteById(pid);
    }

    @Override
    public List<Department> findDepartmentsByPids(List<Long> pids) {
        if (pids == null || pids.isEmpty()) {
            throw new RuntimeException("部门ID列表不能为空");
        }
        return baseMapper.selectDepartmentsByPids(pids);
    }
}
