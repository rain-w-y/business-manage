package com.ldxy.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ldxy.common.Result;
import com.ldxy.domain.Department;
import com.ldxy.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    /**
     * 条件查询部门（按名称/描述模糊匹配）- 不分页
     */
    @GetMapping("/list")
    public Result findDepartments(@RequestParam(required = false) String name,
                                   @RequestParam(required = false) String descri) {
        return Result.success(departmentService.findDepartments(name, descri));
    }

    /**
     * 条件查询部门（带分页）
     */
    @GetMapping("/page")
    public Result findDepartmentsByPage(@RequestParam(defaultValue = "1") int current,
                                         @RequestParam(defaultValue = "10") int size,
                                         @RequestParam(required = false) String name,
                                         @RequestParam(required = false) String descri) {
        IPage<Department> page = departmentService.findDepartmentsByPage(current, size, name, descri);
        return Result.success(page);
    }

    /**
     * 查询单个部门
     */
    @GetMapping("/findById/{pid}")
    public Result findDepartmentById(@PathVariable("pid") Long pid) {
        Department department = departmentService.getById(pid);
        return department != null ? Result.success(department) : Result.fail("部门不存在");
    }

    /**
     * 新增部门
     */
    @PostMapping("/save")
    public Result saveDepartment(@Valid @RequestBody Department department, BindingResult result) {
        if (result.hasErrors()) {
            StringBuilder errorMsg = new StringBuilder();
            result.getFieldErrors().forEach(error -> 
                errorMsg.append(error.getField()).append(": ").append(error.getDefaultMessage()).append("; ")
            );
            return Result.fail(errorMsg.toString());
        }
        try {
            departmentService.saveDepartment(department);
            return Result.success("新增成功");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 批量新增部门
     */
    @PostMapping("/saves")
    public Result saveDepartments(@Valid @RequestBody List<Department> departments, BindingResult result) {
        if (result.hasErrors()) {
            StringBuilder errorMsg = new StringBuilder();
            result.getFieldErrors().forEach(error -> 
                errorMsg.append(error.getField()).append(": ").append(error.getDefaultMessage()).append("; ")
            );
            return Result.fail(errorMsg.toString());
        }
        try {
            departmentService.saveDepartments(departments);
            return Result.success("批量新增成功，共插入 " + departments.size() + " 条记录");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 更新部门
     */
    @PutMapping("/update")
    public Result updateDepartment(@Valid @RequestBody Department department, BindingResult result) {
        if (result.hasErrors()) {
            StringBuilder errorMsg = new StringBuilder();
            result.getFieldErrors().forEach(error -> 
                errorMsg.append(error.getField()).append(": ").append(error.getDefaultMessage()).append("; ")
            );
            return Result.fail(errorMsg.toString());
        }
        try {
            departmentService.updateDepartment(department);
            return Result.success("更新成功");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 删除部门
     */
    @DeleteMapping("/delete/{pid}")
    public Result removeDepartmentById(@PathVariable("pid") Long pid) {
        try {
            departmentService.deleteDepartment(pid);
            return Result.success("删除成功");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 批量删除部门
     */
    @DeleteMapping("/deletes")
    public Result batchDeleteDepartments(@RequestBody List<Long> ids) {
        try {
            if (ids == null || ids.isEmpty()) {
                return Result.fail("请选择要删除的部门");
            }
            departmentService.removeBatchByIds(ids);
            return Result.success("批量删除成功");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 查询部门总数
     */
    @GetMapping("/count")
    public Result countDepartments() {
        return Result.success("查询成功", departmentService.count());
    }

    /**
     * 按pid批量查询部门
     */
    @PostMapping("/finds")
    public Result findDepartmentsByPids(@RequestBody List<Long> pids) {
        try {
            return Result.success(departmentService.findDepartmentsByPids(pids));
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }
}
