package org.example.springhomework;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Repository
public class CoffeeRepository {
//    private final List<Coffee> coffees;

//    public CoffeeRepository(
//            @Qualifier("cofffe1") Coffee c1,
//            @Qualifier("coffee2") Coffee c2,
//            @Qualifier("coffee3") Coffee c3
//    ){
//        this.coffees = new ArrayList<>(List.of(c1,c2,c3));
//    }
private final ArrayList<Coffee> coffees =  new ArrayList<>(){{
    add(new Coffee(1001, "ESP-01", "Espresso", 3.50, true));
    add(new Coffee(1002, "ESP-02", "Espresso", 3.50, true));
    add(new Coffee(1003, "ESP-03", "Espresso", 3.50, true));
}};
    public List<Coffee> getAllCoffees() {
        return coffees;
    }
}
