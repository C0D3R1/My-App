package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.ArrayList;

public class WorkoutActivity extends AppCompatActivity {
    private ArrayList<WorkoutItem> mWorkoutList;
    private WorkoutAdapter mAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout);
        
        initList();
        Spinner spinnerWorkout = findViewById(R.id.spinner);

        mAdapter = new WorkoutAdapter(this, mWorkoutList);
        spinnerWorkout.setAdapter(mAdapter);
        spinnerWorkout.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                WorkoutItem clickedItem = (WorkoutItem) parent.getItemAtPosition(position);
                String clickedWorkoutName = clickedItem.getWorkoutName();
                Toast.makeText(WorkoutActivity.this, clickedWorkoutName + " selected", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    private void initList() {
        mWorkoutList = new ArrayList<>();
        mWorkoutList.add(new WorkoutItem("Crunch", R.drawable.crunch));
        mWorkoutList.add(new WorkoutItem("Knee Twist", R.drawable.knee));
        mWorkoutList.add(new WorkoutItem("Knee Shoulder", R.drawable.kneetel));
        mWorkoutList.add(new WorkoutItem("Lunges", R.drawable.lunges));
        mWorkoutList.add(new WorkoutItem("Plank crunch", R.drawable.plcrunches));
        mWorkoutList.add(new WorkoutItem("Pushup", R.drawable.push));
        mWorkoutList.add(new WorkoutItem("Squat", R.drawable.squats));
        mWorkoutList.add(new WorkoutItem("Twists", R.drawable.twists));
    }
}