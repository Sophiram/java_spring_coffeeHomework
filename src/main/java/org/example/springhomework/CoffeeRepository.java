package org.example.springhomework;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Repository
public class CoffeeRepository {
    private final ArrayList<Coffee> coffees =  new ArrayList<>(){{
        add( new Coffee(1001, "ESP-01", "Espresso", 3.50, true));
        add( new Coffee(1002, "LAT-02", "Latte", 4.50, true));
        add( new Coffee(1003, "CAP-03", "Cappuccino", 4.75, true));
        add( new Coffee(1004, "AME-04", "Americano", 3.00, true));
        add( new Coffee(1005, "MOC-05", "Mocha", 5.00, false));
    }};

    public List<Coffee> getAllCoffees() {
        return coffees;
    }
}
