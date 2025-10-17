package com.example.caloriasquemadas;

import android.content.Context;
import android.widget.Toast;
import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

public class CaloriasViewModel extends BaseObservable {
    private Context context;
    private String minutes = "";
    private int selectedExercisePosition = 0;
    private int selectedIntensityId = R.id.rbLight;
    private String resultText = "";
    private String[] exerciseTypes;

    public CaloriasViewModel(Context context, String[] exerciseTypes) {
        this.context = context;
        this.exerciseTypes = exerciseTypes;
    }

    @Bindable
    public String getMinutes() {
        return minutes;
    }

    public void setMinutes(String minutes) {
        this.minutes = minutes;
        notifyPropertyChanged(BR.minutes);
    }

    @Bindable
    public int getSelectedExercisePosition() {
        return selectedExercisePosition;
    }

    public void setSelectedExercisePosition(int selectedExercisePosition) {
        this.selectedExercisePosition = selectedExercisePosition;
        notifyPropertyChanged(BR.selectedExercisePosition);
    }

    @Bindable
    public int getSelectedIntensityId() {
        return selectedIntensityId;
    }

    public void setSelectedIntensityId(int selectedIntensityId) {
        this.selectedIntensityId = selectedIntensityId;
        notifyPropertyChanged(BR.selectedIntensityId);
    }

    @Bindable
    public String getResultText() {
        return resultText;
    }

    public void setResultText(String resultText) {
        this.resultText = resultText;
        notifyPropertyChanged(BR.resultText);
    }

    public void calculateCalories() {
        if (minutes.isEmpty()) {
            Toast.makeText(context, context.getString(R.string.error_empty_field), Toast.LENGTH_SHORT).show();
            return;
        }

        int min = Integer.parseInt(minutes);
        String exercise = exerciseTypes[selectedExercisePosition];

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

        double intensityMultiplier = 1.0;
        if (selectedIntensityId == R.id.rbMedium) {
            intensityMultiplier = 1.2;
        } else if (selectedIntensityId == R.id.rbHigh) {
            intensityMultiplier = 1.5;
        }

        double calories = min * factor * intensityMultiplier;
        String result = context.getString(R.string.result_text, calories);
        setResultText(result);
    }
}