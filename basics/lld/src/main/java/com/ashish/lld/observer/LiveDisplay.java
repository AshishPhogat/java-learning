package com.ashish.lld.observer;

public class LiveDisplay implements Observer {

    @Override
    public void update(FitnessData data){
        System.out.println("Live Display: Steps: " + data.getSteps() + ", Heart Rate: " + data.getHeartRate() + ", Calories Burnt: " + data.getCaloriesBurnt());
    }
}
