package com.SpringCore.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Robot {

    @Autowired
    private  Chip chip;

    // This is Robot Constructor
    public  Robot(){
        System.out.println("Robot Constructor");
    }

    // This is Robot Method
    public void dowork(){
        String type = chip.chipType();

        if (type.equals("32-bit")){
            System.out.println("Performance is slow...");
        }
    }
}
