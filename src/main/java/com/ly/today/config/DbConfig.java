package com.ly.today.config;

import org.camunda.bpm.engine.spring.SpringProcessEngineConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.JpaTransactionManager;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
public class DbConfig {
//    @Bean
//    public PlatformTransactionManager transactionManager(EntityManagerFactory emf) {
//        return new JpaTransactionManager(emf);
//    }

//    @Bean
//    public SpringProcessEngineConfiguration processEngineConfiguration(DataSource dataSource, PlatformTransactionManager transactionManager) {
//        SpringProcessEngineConfiguration config = new SpringProcessEngineConfiguration();
//        config.setDataSource(dataSource);
//        config.setTransactionManager(transactionManager);
//        config.setEnforceHistoryTimeToLive(false);
//        return config;
//    }


//    @Bean
//    public SpringProcessEngineConfiguration processEngineConfiguration(DataSource dataSource, PlatformTransactionManager transactionManager) {
//        SpringProcessEngineConfiguration config = new SpringProcessEngineConfiguration();
//        config.setDataSource(dataSource);
//        config.setTransactionManager(transactionManager);
//        config.setEnforceHistoryTimeToLive(false);
//        return config;
//    }


}
