package com.fanji.generator;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.engine.VelocityTemplateEngine;

import java.util.Collections;

public class CodeGenerator {
    public static void main(String[] args) {
        // 1. 配置数据库连接
        FastAutoGenerator.create(
                        "jdbc:mysql://localhost:3306/note_system?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai",
                        "root",
                        "123456"
                )
                // 2. 全局配置
                .globalConfig(builder -> {
                    builder.author("zjf") // 生成类的作者
                            //.enableSwagger() // 开启Swagger注解（可选）
                            .enableSpringdoc()
                            .fileOverride() // 覆盖已有文件
                            .outputDir("D:\\develop\\project\\myProject\\fanji\\src\\main\\java"); // 代码输出目录
                })
                // 3. 包配置
                .packageConfig(builder -> {
                    builder.parent("com.fanji") // 父包名
                            .entity("entity")    // 实体类包名
                            .mapper("mapper")   // Mapper接口包名
                            .service("service") // Service接口包名
                            .serviceImpl("service.impl") // Service实现类包名
                            .controller("controller"); // Controller包名
                })
                // 4. 策略配置
                .strategyConfig(builder -> {
                    builder.addInclude("note") // 需要生成的数据库表名（多个表用逗号分隔）
                            .entityBuilder()
                            .enableLombok() // 开启Lombok简化实体类
                            .controllerBuilder()
                            .enableRestStyle() // 生成@RestController风格的控制器
                            .serviceBuilder()
                            .formatServiceFileName("%sService") // Service接口命名格式
                            .mapperBuilder()
                            .formatMapperFileName("%sMapper"); // Mapper接口命名格式
                })
                // 5. 模板引擎（使用Velocity）
                .templateEngine(new VelocityTemplateEngine())
                // 6. 执行生成
                .execute();
    }
}
