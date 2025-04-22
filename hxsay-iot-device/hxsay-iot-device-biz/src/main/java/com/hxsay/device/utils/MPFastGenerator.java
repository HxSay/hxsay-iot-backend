package com.hxsay.device.utils;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

public class MPFastGenerator {
    private static final String url ="jdbc:mysql://127.0.0.1:3306/hxsay-iot-device?serverTimezone=GMT%2B8";
    private static final String username = "root";
    private static final String password = "root";
    private static final String AuthorName = "hxsay";
    private static final String output = "D:\\src\\my\\hxsay-iot-backend\\hxsay-iot-device\\hxsay-iot-device-biz\\src\\main\\java\\com\\hxsay\\device\\inspection";
    private static final String packageName = "";
    private static final String entityPackageName = "dao";
    private static final String mapperPackageName = "mapper";
    private static final String servicePackageName = "service";
    private static final String serviceImplPackageName = "service";
    private static final String mapperXMLPackageName = "xml";
    private static final String tableName = "inspection_record_details";

    public static void main(String[] args) {
        // 使用 FastAutoGenerator 快速配置代码生成器
        FastAutoGenerator.create(url, username, password)
                .globalConfig(builder -> {
                    builder.author(AuthorName) // 设置作者
                            .outputDir(output); // 输出目录
                })
                .packageConfig(builder -> {
                    builder.parent(packageName) // 设置父包名
                            .entity(entityPackageName) // 设置实体类包名
                            .mapper(mapperPackageName) // 设置 Mapper 接口包名
                            .service(servicePackageName) // 设置 Service 接口包名
                            .serviceImpl(serviceImplPackageName) // 设置 Service 实现类包名
                            .xml(mapperXMLPackageName); // 设置 Mapper XML 文件包名
                })
                .strategyConfig(builder -> {
                    builder.addInclude(tableName) // 设置需要生成的表名
                            .entityBuilder()
                            .enableLombok() // 启用 Lombok
                            .enableTableFieldAnnotation() // 启用字段注解
                            .controllerBuilder()
                            .enableRestStyle(); // 启用 REST 风格
                })
                .templateEngine(new FreemarkerTemplateEngine()) // 使用 Freemarker 模板引擎
                .execute(); // 执行生成
    }
}
