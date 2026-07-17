package com.ldxy.domain;

import com.baomidou.mybatisplus.annotation.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("tb_department")
public class Department implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long pid;

    @NotEmpty(message = "部门名称不能为空")
    @Pattern(regexp = "^[\\u4e00-\\u9fa5]+$", message = "部门名称必须为中文")
    private String name;

    private String descri;

    @Pattern(regexp = "^[0-9]{4}-[0-1][0-9]-[0-3][0-9]$", message = "创建时间格式不正确，应为：yyyy-MM-dd")
    @TableField(fill = FieldFill.INSERT)
    private String createTime;

    private String createBy;

    @Pattern(regexp = "^[0-9]{4}-[0-1][0-9]-[0-3][0-9]$", message = "更新时间格式不正确，应为：yyyy-MM-dd")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;

    private String updateBy;
}