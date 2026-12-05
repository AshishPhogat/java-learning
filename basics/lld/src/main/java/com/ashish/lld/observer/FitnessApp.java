package com.ashish.lld.observer;

public class FitnessApp {
    
    public static void main(String[] args) {
        FitnessData fitnessDataSubject = new FitnessData();
        
        Observer liveDisplay = new LiveDisplay();
        Observer fitnessDataLogger = new FitnessDataLogger();
        Observer goalNotifier = new GoalNotifier();
        
        fitnessDataSubject.registerObserver(liveDisplay);
        fitnessDataSubject.registerObserver(fitnessDataLogger);
        fitnessDataSubject.registerObserver(goalNotifier);
        
        // Simulate fitness data updates
        FitnessData data1 = new FitnessData(1000, 80, 50);
        fitnessDataSubject.newFitnessData(data1);
        
        FitnessData data2 = new FitnessData(2000, 85, 100);
        fitnessDataSubject.newFitnessData(data2);

        for(int i=0;i<10;i++){
            data2.newFitnessData(new FitnessData(data2.getSteps() + 1000, data2.getHeartRate() + 1, data2.getCaloriesBurnt() + 25));
            fitnessDataSubject.newFitnessData(data2);
        }
    }
}
