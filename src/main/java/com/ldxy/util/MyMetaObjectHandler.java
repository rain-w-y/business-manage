package com.ldxy.util;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;
@Slf4j
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {
    @Override
    /**
     * 插入数据时自动填充字段
     * <p>在执⾏插入操作前，为实体对象的 createTime 字段自动设置当前日期</p>
     *
     * @param metaObject MyBatis 元对象，用于获取和设置实体属性值
     */
    public void insertFill(MetaObject metaObject) {
        // 使用日期格式化器将当前时间格式化为 yyyy-MM-dd 字符串并填充到 createTime 字段
        log.info("开始插入填充...");
        SimpleDateFormat dateFormat=new SimpleDateFormat("yyyy-MM-dd");
        metaObject.setValue("createTime",dateFormat.format(new Date()));
    }
    @Override
    /**
     * 更新数据时自动填充字段
     * <p>在执行更新操作前，为实体对象的 updateTime 字段自动设置当前日期</p>
     *
     * @param metaObject MyBatis 元对象，用于获取和设置实体属性值
     */
    public void updateFill(MetaObject metaObject) {
        // 使用日期格式化器将当前时间格式化为 yyyy-MM-dd 字符串并填充到 updateTime 字段
        log.info("开始更新填充...");
        SimpleDateFormat dateFormat=new SimpleDateFormat("yyyy-MM-dd");
        metaObject.setValue("updateTime",dateFormat.format(new Date()));
    }
}
