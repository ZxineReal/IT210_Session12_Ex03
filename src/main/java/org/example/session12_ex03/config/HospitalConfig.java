package org.example.session12_ex03.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class HospitalConfig {

    @Value("${hospital.name}")
    private String name;

    @Value("${hospital.hotline}")
    private String hotline;

    @PostConstruct
    public void init() {
        System.out.println("Tên bệnh viện: " + name);
        System.out.println("Hotline: " + hotline);
    }
}
