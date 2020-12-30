package com.luv2code.springdemo;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class RandomFortuneService implements FortuneService{

    private String[] data = {
            "first",
            "second",
            "three"
    };

    //random number generator
    private Random myRandom = new Random();

    @Override
    public String getFortune() {

        //pick a random string from array
        int index = myRandom.nextInt(data.length);
        return data[index];
    }
}
