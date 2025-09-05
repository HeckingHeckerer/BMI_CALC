package com.kayeltech.bmicalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText inputAge, inputHeight, inputWeight;
    RadioGroup genderGroup;
    Button btnCalculate;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Apply edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Link UI elements
        inputAge = findViewById(R.id.inputAge);
        inputHeight = findViewById(R.id.inputHeight);
        inputWeight = findViewById(R.id.inputWeight);
        genderGroup = findViewById(R.id.genderGroup);
        btnCalculate = findViewById(R.id.btnCalculate);
        resultText = findViewById(R.id.resultText);

        // Button click listener
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBMI();
            }
        });
    }

    private void calculateBMI() {
        // Validate inputs
        if (inputAge.getText().toString().isEmpty() ||
                inputHeight.getText().toString().isEmpty() ||
                inputWeight.getText().toString().isEmpty() ||
                genderGroup.getCheckedRadioButtonId() == -1) {
            Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int age = Integer.parseInt(inputAge.getText().toString());
        float heightCm = Float.parseFloat(inputHeight.getText().toString());
        float weightKg = Float.parseFloat(inputWeight.getText().toString());

        // Convert height to meters
        float heightM = heightCm / 100;

        // BMI formula
        float bmi = weightKg / (heightM * heightM);

        // Gender
        int selectedGenderId = genderGroup.getCheckedRadioButtonId();
        RadioButton selectedGender = findViewById(selectedGenderId);
        String gender = selectedGender.getText().toString();

        // BMI Category
        String category;
        if (bmi < 18.5) {
            category = "Underweight";
        } else if (bmi < 25) {
            category = "Normal weight";
        } else if (bmi < 30) {
            category = "Overweight";
        } else {
            category = "Obese";
        }

        // Show result
        String result = "Age: " + age +
                "\nGender: " + gender +
                "\nBMI: " + String.format("%.2f", bmi) +
                "\nCategory: " + category;

        resultText.setText(result);
    }
}
