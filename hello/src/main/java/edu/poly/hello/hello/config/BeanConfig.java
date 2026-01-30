package edu.poly.hello.hello.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import edu.poly.hello.hello.service.CompanyService;

@Configuration
public class BeanConfig {

    @Bean
    public CompanyService companyService() {
        return new CompanyService();
    }
}
