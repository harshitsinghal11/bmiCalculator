package com.harshit.demo;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText etHeight, etWeight;
        Button calcBMI;
        TextView bmiResult, bmiValue;
        LinearLayout main;
        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);
        calcBMI = findViewById(R.id.calcBMI);
        bmiResult = findViewById(R.id.bmiResult);
        bmiValue = findViewById(R.id.bmiValue);
        main = findViewById(R.id.main);
        calcBMI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                float height = Float.parseFloat(etHeight.getText().toString());
                float weight = Float.parseFloat(etWeight.getText().toString());
                float result = weight / ((height/100) * (height/100));
                MainActivity.this.getCurrentFocus();
                if (view != null) {
                    InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
                if (result >= 40) {
                    bmiResult.setText(R.string.class3obese);
                    main.setBackgroundColor(Color.parseColor("#B71C1C")); // Dark Red
                } else if (result >= 35 && result < 39.9) {
                    bmiResult.setText(R.string.class2obese);
                    main.setBackgroundColor(Color.parseColor("#FF6D00")); // Dark Orange
                } else if (result >= 25 && result < 35) {
                    bmiResult.setText(R.string.class1obese);
                    main.setBackgroundColor(Color.parseColor("#FBC02D"));// Deep Orange-Brown
                } else if (result >= 18.5 && result < 25) {
                    bmiResult.setText(R.string.normalWeight);
                    main.setBackgroundColor(Color.parseColor("#1B5E20")); // Dark Green
                } else {
                    bmiResult.setText(R.string.underWeight);
                    main.setBackgroundColor(Color.parseColor("#0D47A1")); // Dark Blue
                }
                bmiValue.setText(String.valueOf(result));
            }
        });
    }
}