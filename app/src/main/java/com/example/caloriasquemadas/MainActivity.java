package com.example.caloriasquemadas;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    private EditText inputMinutes;
    private Spinner spinnerExercise;
    private RadioGroup radioIntensity;
    private TextView tvResult;
    private Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vinculamos los elementos de la interfaz
        inputMinutes = findViewById(R.id.inputMinutes);
        spinnerExercise = findViewById(R.id.spinnerExercise);
        radioIntensity = findViewById(R.id.radioIntensity);
        tvResult = findViewById(R.id.tvResult);
        btnCalculate = findViewById(R.id.btnCalculate);

        // Evento del botón
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCalories();
            }
        });
    }

    private void calculateCalories() {
        String minutesStr = inputMinutes.getText().toString();

        if (minutesStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_empty_field), Toast.LENGTH_SHORT).show();
            return;
        }

        int minutes = Integer.parseInt(minutesStr);
        String exercise = spinnerExercise.getSelectedItem().toString();

        double factor = 0;
        switch (exercise) {
            case "Correr":
            case "Running":
                factor = 10;
                break;
            case "Nadar":
            case "Swimming":
                factor = 8;
                break;
            case "Ciclismo":
            case "Cycling":
                factor = 7;
                break;
            case "Caminar":
            case "Walking":
                factor = 4;
                break;
        }

        int selectedId = radioIntensity.getCheckedRadioButtonId();
        double intensityMultiplier = 1.0;
        if (selectedId == R.id.rbMedium) intensityMultiplier = 1.2;
        else if (selectedId == R.id.rbHigh) intensityMultiplier = 1.5;

        double calories = minutes * factor * intensityMultiplier;
        String resultText = getString(R.string.result_text, calories);
        tvResult.setText(resultText);
    }
}
