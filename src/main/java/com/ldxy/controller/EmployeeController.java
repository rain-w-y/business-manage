package com.ldxy.controller;

import com.ldxy.common.Result;
import com.ldxy.domain.Employee;
import com.ldxy.service.impl.EmployeeServiceImpl;
import com.ldxy.vo.EmployeeVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("employee")

public class EmployeeController {
    @Autowired
    EmployeeServiceImpl employeeService;

    /**
     * 按员工属性条件查询员工信息及其所属部门
     *
     * @param employee 查询条件对象，支持按编号、姓名、性别、手机号等字段进行匹配
     * @return Result 包含员工列表（含部门名称）的成功响应
     */
    @PostMapping("/findEmployeesWithDepartment")
    public Result findEmployeesWithDepartmentByPro(@RequestBody Employee employee){

        return Result.success(employeeService.getEmployeesWithDepartment(employee));
    }
    //插入单个员工
    @PostMapping("/save")
    public Result saveEmployee(@RequestBody @Validated EmployeeVo employeeVo) throws Exception {
        employeeService.saveEmployee(employeeVo);
        return Result.success("保存成功");
    }
    //批量插入员工
    @PostMapping("/batch")
    public Result saveEmployees(@RequestBody List<EmployeeVo> employees) throws Exception {
        employeeService.saveEmployees(employees);
        return Result.success("保存成功");
    }
    //更新员工信息
    @PutMapping("/update")
    public Result updateEmployee(@RequestBody EmployeeVo employeeVo) throws Exception {
        employeeService.updateEmployee(employeeVo);
        return Result.success("更新成功");

    }
    //查询单个员工
    @GetMapping("/findEmployeeById/{eid}")
    public Result findEmployeeById(@PathVariable("eid") String eid){
        return Result.success(employeeService.getById(eid));
    }
    //查询员工
    @Cacheable("employees")
    @PostMapping("/findEmployees")
    public Result findEmployees(@RequestBody Employee employee) throws IOException {
        return Result.success(employeeService.findEmployees(employee));
    }
    //删除员工
    @DeleteMapping("/delete/{eid}")
    public Result removeEmployeeById(@PathVariable("eid") String eid){
        return employeeService.removeById(eid) ? Result.success("删除成功") : Result.fail("删除失败");

    }
    //批量删除员工
    @DeleteMapping("/batch")
    public Result batchDeleteEmployees(@RequestBody List<String> ids){
        return employeeService.removeBatchByIds(ids) ? Result.success("批量删除成功") : Result.fail("批量删除失败");
    }
    //按部门统计员工数量
    @GetMapping("/countByDepartment")
    public Result countEmployeesByDepartment(){
        return Result.success(employeeService.countEmployeesByDepartment());
    }

    /**
     * 分页查询员工信息（含部门名称）
     *
     * @param current  当前页码（默认1）
     * @param size     每页条数（默认10）
     * @param employee 查询条件对象
     * @return 分页结果，包含 records（数据列表）、total（总条数）、pages（总页数）等
     */
    @PostMapping("/page")
    public Result findEmployeesByPage(@RequestParam(defaultValue = "1") int current,
                                       @RequestParam(defaultValue = "10") int size,
                                       @RequestBody Employee employee) {
        return Result.success(employeeService.findEmployeesByPage(current, size, employee));
    }
}
