package org.example.springhomework;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class CoffeeService {
    private final Coffee  coffee;
    private final CoffeeRepository coffeeRepository;

    // Spring will automatically inject the beans here
    @Autowired
    public CoffeeService(@Qualifier("cofffe1") Coffee coffee1, CoffeeRepository repository) {
        this.coffee = coffee1;
        this.coffeeRepository = repository;
    }
}
