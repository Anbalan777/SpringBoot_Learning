
        package com.Project_for_learning.Book_Management.Config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

@Configuration
public class appconfig {

    // 1. DataSource Bean
    @Bean
    public DataSource dataSource() {

        DriverManagerDataSource ds =
                new DriverManagerDataSource();

        ds.setDriverClassName("org.h2.Driver");
        ds.setUrl("jdbc:h2:mem:bookdb;DB_CLOSE_DELAY=-1");
        ds.setUsername("admin");
        ds.setPassword("2123");

        return ds;
    }

    // 2. Transaction Manager Bean
    @Bean
    public PlatformTransactionManager transactionManager(
            DataSource dataSource) {

        return new DataSourceTransactionManager(dataSource);
    }

    // 3. Transaction Template Bean
    @Bean
    public TransactionTemplate transactionTemplate(
            PlatformTransactionManager transactionManager) {

        return new TransactionTemplate(transactionManager);
    }
}
