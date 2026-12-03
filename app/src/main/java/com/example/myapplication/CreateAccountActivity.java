package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.LinkedHashSet;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

public class CreateAccountActivity extends AppCompatActivity {

    TextInputLayout regEmail, regNumber, regPass, regPassC;
    Button regButton;
   // public Random r;


    FirebaseDatabase rootNode;
    DatabaseReference reference;

    private Boolean validateEmail(){
        String val = regEmail.getEditText().getText().toString();
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";

        if(val.isEmpty()){
            regEmail.setError("Field cannot be empty");
            return false;
        } else if(!val.matches(emailPattern)) {
            regEmail.setError("Invalid email address");
            return false;
        }
        else{
            regEmail.setError(null);
            regEmail.setErrorEnabled(false);
            return true;
        }
    }
    private Boolean validateNumber(){
        String val = regNumber.getEditText().getText().toString();
        String NumberPattern = ("^(\\d{3}[- .]?){2}\\d{4}$");

        if(val.isEmpty()){
            regNumber.setError("Field cannot be empty");
            return false;
        } else if(!val.matches(NumberPattern)) {
            regNumber.setError("Invalid phone number");
            return false;
        }
        else{
            regNumber.setError(null);
            regNumber.setErrorEnabled(false);
            return true;
        }
    }

    private Boolean validatePass(){
        String val = regPass.getEditText().getText().toString();
        String passwordVal = ("^" +
                "(?=.*[0-9])" +
                "(?=.*[a-z])" +
                "(?=.*[A-Z])" +
                "(?=.*[@#$%^&+=_])" +
                //    "(?=\\s+$)" +
                ".{4,}" +
                "$");


        if(val.isEmpty()){
            regPass.setError("Field cannot be empty");
            return false;
        }
        else if(!val.matches(passwordVal)) {
            regPass.setError("Password is too weak");
            return false;
        }
        else{
            regPass.setError(null);
            regPass.setErrorEnabled(false);
            return true;
        }
    }
    private Boolean validateCPass(){
        String val = regPass.getEditText().getText().toString();
        String val2 = regPassC.getEditText().getText().toString();

        if(val2.isEmpty()){
            regPassC.setError("Field cannot be empty");
            return false;
        }  if (!val.equals(val2)) {
            regPassC.setError("Password Would not be matched");
            return false;
        } else {
           regPassC.setError("Matched");
            return true;
        }
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_account);
        Toast.makeText(CreateAccountActivity.this, "Firebase connection success", Toast.LENGTH_LONG).show();
        regEmail = findViewById(R.id.edt_email);
        regNumber = findViewById(R.id.edt_phonenumber);
        regPass = findViewById(R.id.edt_password);
        regPassC = findViewById(R.id.edt_passwordR);
        regButton = findViewById(R.id.btn_Create);

        rootNode = FirebaseDatabase.getInstance();

        reference = rootNode.getReference("Users");
    }

     public void registerUser(View view) {


         /*   Random r = new Random();
            Set<Integer> set = new LinkedHashSet<>();

         while (set.size() < 1) {
                set.add(r.nextInt(1));
           }*/



         if(!validateEmail() | !validatePass() | !validateCPass() | !validateNumber()) {
                return;
            }


            String email = regEmail.getEditText().getText().toString();
            String phoneNumber = regNumber.getEditText().getText().toString();
            String pass = regPass.getEditText().getText().toString();
            String confirmpass = regPassC.getEditText().getText().toString();

            UserHelperClass helperClass = new UserHelperClass(email, phoneNumber, pass, confirmpass);

       //  reference.child(String.valueOf(r.nextInt(100 ))).setValue(helperClass);
         reference.child(phoneNumber).setValue(helperClass);

        }

    }



