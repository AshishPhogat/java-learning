package com.ashish.lld.observer;

public class FitnessDataLogger implements Observer {

    @Override 
    public void update(FitnessData data){
        System.out.println("Logging Fitness Data: Steps: " + data.getSteps() + ", Heart Rate: " + data.getHeartRate() + ", Calories Burnt: " + data.getCaloriesBurnt());
    }
    
}
