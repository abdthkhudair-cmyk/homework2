package com.example.abdullah_homework2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class loginactivitys extends AppCompatActivity {

    TextView tvWelcome, tvFontSize, tvContent;
    RadioGroup radioGroupSize;
    RadioButton radioSmall, radioMedium, radioLarge;
    Spinner spLanguage;
    Button btnSave;

    SharedPreferences sharedPreferences;
    final String PREF_NAME = "UserSettings";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loginactivitys);



        tvWelcome = findViewById(R.id.tv_Welcome);
        tvFontSize = findViewById(R.id.font_size);
        tvContent = findViewById(R.id.tv_content);
        radioGroupSize = findViewById(R.id.radioGroupSize);
        radioSmall = findViewById(R.id.radioSmall);
        radioMedium = findViewById(R.id.radioMedium);
        radioLarge = findViewById(R.id.radioLarge);
        spLanguage = findViewById(R.id.spLanguage);
        btnSave = findViewById(R.id.login_button);

        String[] languages = {"English", "Arabic"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, languages);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spLanguage.setAdapter(adapter);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        loadSettings();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveSettings();
            }
        });
    }

    private void saveSettings() {
        SharedPreferences.Editor editor = sharedPreferences.edit();

        String language = spLanguage.getSelectedItem().toString();
        editor.putString("language", language);

        int selectedId = radioGroupSize.getCheckedRadioButtonId();
        if (selectedId == R.id.radioSmall) {
            editor.putString("fontSize", "Small");
        } else if (selectedId == R.id.radioMedium) {
            editor.putString("fontSize", "Medium");
        } else {
            editor.putString("fontSize", "Large");
        }

        editor.apply();
        applySettings();

        Intent intent = new Intent(loginactivitys.this, Activity_data_success.class);
        intent.putExtra("USER_NAME", "");
        startActivity(intent);
    }

    private void loadSettings() {
        String language = sharedPreferences.getString("language", "English");
        String fontSize = sharedPreferences.getString("fontSize", "Medium");

        if (language.equals("Arabic")) {
            spLanguage.setSelection(1);
        } else {
            spLanguage.setSelection(0);
        }

        if (fontSize.equals("Small")) {
            radioSmall.setChecked(true);
        } else if (fontSize.equals("Medium")) {
            radioMedium.setChecked(true);
        } else {
            radioLarge.setChecked(true);
        }
        applySettings();
    }

    private void applySettings() {
        String language = spLanguage.getSelectedItem().toString();
        if (language.equals("Arabic")) {
            tvWelcome.setText("مرحباً بكم في تطبيقنا التعليمي");
            tvFontSize.setText("يرجى اختيار حجم الخط");
            tvContent.setText("يرجى اختيار اللغة المفضلة");
        } else {
            tvWelcome.setText("Welcome to our educational application!");
            tvFontSize.setText("Please select the font size.");
            tvContent.setText("Please select your preferred language.");
        }

        int selectedId = radioGroupSize.getCheckedRadioButtonId();
        float size;
        if (selectedId == R.id.radioSmall) {
            size = 14f;
        } else if (selectedId == R.id.radioMedium) {
            size = 18f;
        } else {
            size = 22f;
        }

        tvWelcome.setTextSize(size);
        tvFontSize.setTextSize(size);
        tvContent.setTextSize(size);
    }
}