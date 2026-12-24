package com.parkingmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ParkingRuleConfig {

    @Bean
    public String parkingRuleConfiguration() {
        return "Parking rule configuration loaded";
    }
}