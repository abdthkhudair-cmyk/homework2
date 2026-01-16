package com.example.abdullah_homework2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class activity_home_screen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_screen);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferences prefs = getSharedPreferences("UserData", MODE_PRIVATE);
                String savedName = prefs.getString("username", "");

                if (savedName.isEmpty()) {
                    Intent intent = new Intent(activity_home_screen.this, activity_user_registration.class);
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(activity_home_screen.this, loginactivitys.class);
                    startActivity(intent);
                }

                finish();
            }
        }, 3000);
    }
}