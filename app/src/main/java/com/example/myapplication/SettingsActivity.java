package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.myapplication.Databases.SessionManager;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.internal.api.FirebaseNoSignedInUserException;

import java.util.HashMap;

public class SettingsActivity extends AppCompatActivity {

    //TextInputLayout email, pNumber, password;
    Button GS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        TextInputLayout Temail = findViewById(R.id.edt_emailL);
        TextInputLayout pNumber = findViewById(R.id.edt_phonenumberR);
        TextInputLayout passWord = findViewById(R.id.edt_passwordD);
        GS = findViewById(R.id.buttonS);

        SessionManager sessionManager = new SessionManager(this, SessionManager.SESSION_USERSESSION );
        HashMap<String, String> userDetails = sessionManager.getUserDetailFromSession();


        String phoneNumber = userDetails.get(SessionManager.KEY_PHONENUMBER);
        String email = userDetails.get(SessionManager.KEY_EMAIl);
        String password = userDetails.get(SessionManager.KEY_PASSWORD);

        Temail.getEditText().setText(email);
        pNumber.getEditText().setText(phoneNumber);
        passWord.getEditText().setText(password);

       // showAllUserData();
    }

  /*  private void showAllUserData() {
        Intent intent = getIntent();
        String user_email = intent.getStringExtra("email");
        String user_pNumber = intent.getStringExtra("number");
        String user_password = intent.getStringExtra("password");

        email.getEditText().setText(user_email);
        pNumber.getEditText().setText(user_pNumber);
        password.getEditText().setText(user_password);

    }*/
    public void launchSS(View v) {
        Intent i = new Intent(this, SplashPageActivity.class);
        startActivity(i);
    }

}