package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.se.omapi.Session;
import android.view.View;
import android.widget.Button;

import com.example.myapplication.Databases.SessionManager;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;

import java.util.HashMap;

public class SplashPageActivity extends AppCompatActivity {

    Button btnSO;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_page);


        SessionManager sessionManager = new SessionManager(this, SessionManager.SESSION_USERSESSION );
        HashMap<String, String> userDetails = sessionManager.getUserDetailFromSession();


        String phoneNumber = userDetails.get(SessionManager.KEY_PHONENUMBER);
        String email = userDetails.get(SessionManager.KEY_EMAIl);
        String password = userDetails.get(SessionManager.KEY_PASSWORD);





    }

    private void signOutUser() {
        Intent mainActivity = new Intent(this, MainActivity.class);
        mainActivity.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(mainActivity);
        finish();
    }

    public void launchWorkouts(View v) {
        Intent i = new Intent(this, WorkoutActivity.class);
        startActivity(i);
    }
    public void launchGoals(View v) {
        Intent i = new Intent(this, GoalsActivity.class);
        startActivity(i);
    }
    public void launchSC(View v) {
        Intent i = new Intent(this, StepsCountedActivity.class);
        startActivity(i);
    }
    public void launchCC(View v) {
        Intent i = new Intent(this, CaloriesConsumedActivity.class);
        startActivity(i);
    }
    public void launchSettings(View v) {
        Intent i = new Intent(this, SettingsActivity.class);
        startActivity(i);
    }
    public void launchLO(View v) {
        mAuth.signOut();
        signOutUser();
    }
}