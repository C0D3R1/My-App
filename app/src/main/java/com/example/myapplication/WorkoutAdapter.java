package com.example.myapplication;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class  WorkoutAdapter extends ArrayAdapter<WorkoutItem> {

    public WorkoutAdapter(Context context, ArrayList<WorkoutItem> workoutList){
        super(context,0, workoutList);

    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return initView(position, convertView, parent);
    }

    @Override
    public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return initView(position, convertView, parent);    }

    private View initView(int position, View convertView, ViewGroup parent){
        if(convertView == null){
            convertView = LayoutInflater.from(getContext()).inflate(
                R.layout.workout_spinner_row, parent, false
            );
        }
        ImageView imageViewWorkout = convertView.findViewById(R.id.image_view_c);
        TextView textViewName = convertView.findViewById(R.id.image_view_name);

        WorkoutItem currentItem = getItem(position);

        if (currentItem != null) {
            imageViewWorkout.setImageResource(currentItem.getmWorkoutImage());
            textViewName.setText(currentItem.getWorkoutName());
        }
        return convertView;
    }
}
