package com.example.myapplication;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import com.example.myapplication.Databases.SessionManager;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;

public class LoginPage extends AppCompatActivity {

    Button login_btn;
    TextInputLayout number, password;
    CheckBox rememberMe;
    TextInputEditText phoneNumberEditText, passwordEditText;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_page);

        login_btn = findViewById(R.id.btn_Login);
        number = findViewById(R.id.edt_number1);
        password = findViewById(R.id.edt_password1);
        rememberMe = findViewById(R.id.remember_me);
        phoneNumberEditText = findViewById(R.id.Login_phone_number_editText);
        passwordEditText = findViewById(R.id.Login_password_editText);
        Toast.makeText(LoginPage.this, "Firebase connection success", Toast.LENGTH_LONG).show();

        SessionManager sessionManager = new SessionManager(LoginPage.this, SessionManager.SESSION_REMEMBERME);
        if(sessionManager.checkRememberMe()){
            HashMap<String,String> rememberMeDetails = sessionManager.getRememberMeDetailsFromSession();
                phoneNumberEditText.setText(rememberMeDetails.get(SessionManager.KEY_SESSIONPHONENUMBER));
                passwordEditText.setText(rememberMeDetails.get(SessionManager.KEY_SESSIONPASSWORD));
        }


    }

    private Boolean validateEmail1(){
        String val = number.getEditText().getText().toString();
        if(val.isEmpty()){
            number.setError("Field cannot be empty");
            return false;
        }
        else{
            number.setError(null);
            number.setErrorEnabled(false);
            return true;
        }
    }

    private Boolean validatePass1(){
        String val = password.getEditText().getText().toString();
        if(val.isEmpty()) {
            password.setError("Field cannot be empty");
            return false;
        }
        else{
            password.setError(null);
            password.setErrorEnabled(false);
            return true;
        }
    }

    public void loginUser(View view){
        if(!validateEmail1() | !validatePass1()){
            return;
        }
        else{
            isUser();
        }
    }

    private void isUser() {
        final String userEnteredNumber = number.getEditText().getText().toString().trim();
        final String userEnteredPassword = password.getEditText().getText().toString().trim();

        if(rememberMe.isChecked()) {
            SessionManager sessionManager = new SessionManager(LoginPage.this, SessionManager.SESSION_REMEMBERME);
            sessionManager.createRememberMe(userEnteredNumber, userEnteredPassword);
        }

        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("Users");

        Query checkEmail = reference.orderByChild("number").equalTo(userEnteredNumber);

        checkEmail.addListenerForSingleValueEvent(new ValueEventListener() {

            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {

                if(dataSnapshot.exists() ) {

                    number.setError(null);
                    number.setErrorEnabled(false);

                    String passwordFromDB = dataSnapshot.child(userEnteredNumber).child("password").getValue(String.class);

                    if(passwordFromDB.equals(userEnteredPassword)) {
                        number.setError(null);
                        number.setErrorEnabled(false);

                        String numberFromDB = dataSnapshot.child(userEnteredNumber).child("number").getValue(String.class);
                        String emailFromDB = dataSnapshot.child(userEnteredNumber).child("email").getValue(String.class);
                        String passswordFromDB = dataSnapshot.child(userEnteredNumber).child("password").getValue(String.class);


                        SessionManager sessionManager = new SessionManager(LoginPage.this, SessionManager.SESSION_USERSESSION);
                        sessionManager.createLoginSession(numberFromDB, emailFromDB, passwordFromDB);

                        Intent intent = new Intent(getApplicationContext(),SplashPageActivity.class);
                        intent.putExtra("number",numberFromDB);
                        intent.putExtra("password",passwordFromDB);
                        intent.putExtra("email", emailFromDB);

                        startActivity(intent);
                    }
                    else {
                        password.setError("Wrong password");
                        password.requestFocus();
                    }

                }
                else{
                    number.setError("No such number exists");
                    number.requestFocus();
                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }


        });
    }

    public void letTheUserLoggedIn(View view) {



    }

}