package org.example.springhomework;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Coffee {
    private int id;
    private String code;
    private String name;
    private double price;
    private boolean isActive;
}
