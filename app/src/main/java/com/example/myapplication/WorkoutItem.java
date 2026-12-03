package com.example.myapplication;

public class WorkoutItem {
    private String mWorkoutName;
    private int mWorkoutImage;


    public WorkoutItem(String workoutName, int workoutImage) {
        mWorkoutName = workoutName;
        mWorkoutImage = workoutImage;
    }

    public String getWorkoutName(){
        return mWorkoutName;
    }
    public int getmWorkoutImage(){
        return mWorkoutImage;
    }
}
