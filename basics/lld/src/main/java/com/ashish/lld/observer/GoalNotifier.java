package com.ashish.lld.observer;

public class GoalNotifier implements Observer {
    private int stepGoal;
    private int calorieGoal;

    public GoalNotifier(){
        this.stepGoal = 10000;
        this.calorieGoal = 310;
    }

    public GoalNotifier(){}


    @Override
    public void update(FitnessData data){
        if(data.getSteps() >= stepGoal){
            System.out.println("Congratulations! You've reached your step goal of "+ stepGoal +" steps!" );
            stepGoal += 5000; // Increase the step goal for next time
        }
        if(data.getCaloriesBurnt() >= calorieGoal){
            System.out.println("Great job! You've burned "+ calorieGoal +" calories today!");
            calorieGoal += 50; // Increase the calorie goal for next time
        }
    }
    
    public void reset(){
        this.stepGoal = 10000;
        this.calorieGoal = 310;
    }
}
