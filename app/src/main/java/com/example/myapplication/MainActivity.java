package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;



public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }
    public void disable(View v){
        View myView = findViewById(R.id.login);
        myView.setEnabled(false);
        Button button = (Button) myView;
        button.setText("NewDisabled");


    }


    public void launchLogin(View v){
        Intent i = new Intent(this, LoginPage.class);
        startActivity(i);

    }
    public void launchCreate(View v){
        Intent i = new Intent(this, CreateAccountActivity.class);
       startActivity(i);

    }
   // public void handleText(View v){
   //     TextView t = findViewById(R.id.Hello);
   //     String input = t.getText().toString();
     //   ((TextView)findViewById(R.id.View)).setText(input);
     //   Toast.makeText(this,input, Toast.LENGTH_LONG).show();
     //   /*Log.d("info", input);*/



   // }

}