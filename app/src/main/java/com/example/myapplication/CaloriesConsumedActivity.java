package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.myapplication.Databases.SessionManager;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class CaloriesConsumedActivity extends AppCompatActivity {

    FirebaseDatabase rootNode;
    DatabaseReference reference,reference1;
    String _hcc;
    TextInputLayout  Hm;
    Button b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calories_consumed);
        Hm = findViewById(R.id.edt_caloriess);
        b = findViewById(R.id.save);
        SessionManager sessionManager = new SessionManager(this, SessionManager.SESSION_USERSESSION );
        HashMap<String, String> userDetails = sessionManager.getUserDetailFromSession();

        String number = userDetails.get(SessionManager.KEY_PHONENUMBER);
        rootNode = FirebaseDatabase.getInstance();
        reference = rootNode.getReference("Users").child(number);
        reference1 = reference.child("number");
    }
    public void back1 (View backbutton){
        SessionManager sessionManager = new SessionManager(CaloriesConsumedActivity.this, SessionManager.SESSION_REMEMBERME2);
        String value = Hm.getEditText().getText().toString();
        DatabaseReference child = reference.child("How many?");

        child.setValue(value);
        if(sessionManager.checkRememberMe()) {
            HashMap<String, String> rememberMeDetails = sessionManager.getRememberMeDetailsFromSession2();
            Hm.getEditText().setText(rememberMeDetails.get(SessionManager.KEY_SESSIONHOW));

        }
        if(b.isActivated()) {
            final String userEnteredNumber = Hm.getEditText().getText().toString().trim();
            sessionManager.createRememberMe2(userEnteredNumber);
        }
    }
    public void back2 (View backbutton){
        onBackPressed();
    }

}