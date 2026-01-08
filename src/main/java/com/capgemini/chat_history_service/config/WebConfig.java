package com.capgemini.chat_history_service.config;

import com.capgemini.chat_history_service.filter.CorrelationFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WebConfig {

    @Bean
    public FilterRegistrationBean<CorrelationFilter> correlationIdFilter() {
        FilterRegistrationBean<CorrelationFilter> reg = new FilterRegistrationBean<>();
        reg.setFilter(new CorrelationFilter());
        reg.addUrlPatterns("/*");
        reg.setOrder(1);
        return reg;
    }

}
