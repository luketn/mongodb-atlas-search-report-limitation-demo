package com.luketn.reportlimitationdemo;

import org.springframework.boot.SpringApplication;

public class TestMongodbAtlasSearchReportLimitationDemoApplication {

    public static void main(String[] args) {
        SpringApplication.from(MongodbAtlasSearchReportLimitationDemoApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
