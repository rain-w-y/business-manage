package com.ldxy.domain;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee implements Serializable {
    @NotNull(message = "职工编号不能为空")
    @Pattern(regexp = "^[a-z]{2}[0-9]{3}$",message = "职工编号由两位小写字母+3个数字构成")
    private String id;
    @NotEmpty(message = "职工姓名不能为空")
    @Pattern(regexp = "^[\\u4e00-\\u9fa5]+$",message = "职工姓名必须是中文")
    private String ename;
    @Max(value = 60,message = "职工年龄最大为60岁")
    @Min(value = 18,message = "职工年龄最小为18岁")
    private int age;
    private String sex;
    @Pattern(regexp = "^[1][0-9]{10}$",message = "手机号由11位数字构成")
    private String phone;
    @Email
    private String email;
    @Pattern(regexp = "^[0-9]{4}-[0-1][0-9]-[0-3][0-9]$",message = "生日格式为：1999-03-02")
    private String birthday;
    private String photo;
    private float salary;
    private int onduty;
    private Long pid;
}
