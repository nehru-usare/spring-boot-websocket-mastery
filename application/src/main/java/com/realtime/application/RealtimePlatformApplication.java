package com.realtime.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration; // Import added
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration; // Optional, often good to exclude both if no DB

@SpringBootApplication(scanBasePackages = "com.realtime", exclude = {DataSourceAutoConfiguration.class, HibernateJpaAutoConfiguration.class})
public class RealtimePlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(RealtimePlatformApplication.class, args);
    }

}
