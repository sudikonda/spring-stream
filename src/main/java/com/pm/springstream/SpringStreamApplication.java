package com.pm.springstream;

import com.pm.springstream.loader.RetailDataLoader;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.sql.DataSource;

@Slf4j
@SpringBootApplication
public class SpringStreamApplication implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    public static void main(String[] args) {
        SpringApplication.run(SpringStreamApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        RetailDataLoader loader = new RetailDataLoader();
        String csvPath = "src/main/resources/OnlineRetail.csv";

        try {
            loader.loadCSVIntoDatabase(csvPath, dataSource);
            log.info("Data loading completed successfully!");
        } catch (Exception e) {
            log.error("Error loading data: " + e.getMessage());
            throw e;
        }
    }
}
