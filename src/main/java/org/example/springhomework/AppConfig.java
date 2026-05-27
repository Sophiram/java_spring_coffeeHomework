package org.example.springhomework;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AppConfig {
    @Bean("cofffe1")
    public Coffee coffee1() {
        return new Coffee(1001, "ESP-01", "Espresso", 3.50, true);
    }

    @Bean("coffee2")
    public Coffee coffee2() {
        return new Coffee(1002, "LAT-02", "Latte", 4.50, true);
    }

    @Bean("coffee3")
    public Coffee coffee3() {
        return new Coffee(1003, "CAP-03", "Cappuccino", 4.75, true);
    }


}
