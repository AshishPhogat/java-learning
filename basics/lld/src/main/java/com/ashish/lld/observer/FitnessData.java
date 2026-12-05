package com.ashish.lld.observer;

import java.util.*;

public class FitnessData implements FitnessDataSubject{
    private int steps;
    private int heartRate;
    private int caloriesBurnt;
    ArrayList<Observer> observers = new ArrayList<>();

    public FitnessData(){}

    public FitnessData(int steps, int heartRate, int caloriesBurnt) {
        this.steps = steps;
        this.heartRate = heartRate;
        this.caloriesBurnt = caloriesBurnt;
    }

    @Override 
    public void registerObserver(Observer ob){
        observers.add(ob);
    }

    @Override 
    public void removeObserver(Observer ob){
        observers.remove(ob);
    }

    @Override 
    public void notifyObservers(){
        for(Observer ob: observers){
            ob.update(this);
        }
    }

    public void newFitnessData(FitnessData data){
        this.steps = data.steps;
        this.heartRate = data.heartRate;
        this.caloriesBurnt = data.caloriesBurnt;
        notifyObservers();
    }

    public void reset(){
        this.steps = 0;
        this.heartRate = 0;
        this.caloriesBurnt = 0;
        notifyObservers();
    }



    //getters
    public int getSteps(){return steps;}
    public int getHeartRate(){return heartRate;}
    public int getCaloriesBurnt(){return caloriesBurnt;}
}


