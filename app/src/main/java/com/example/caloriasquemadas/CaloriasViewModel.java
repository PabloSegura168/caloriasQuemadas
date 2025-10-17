package com.example.caloriasquemadas;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.caloriasquemadas.R;

import java.util.Locale;

public class CaloriasViewModel extends ViewModel {
    public MutableLiveData<String> selectedSport = new MutableLiveData<>();
    public MutableLiveData<String> weight = new MutableLiveData<>();
    public MutableLiveData<String> duration = new MutableLiveData<>();
    public MutableLiveData<String> result = new MutableLiveData<>();
    public MutableLiveData<Integer> sportImage = new MutableLiveData<>();

    public void calculateCalories() {
        try {
            double w = Double.parseDouble(weight.getValue());
            double t = Double.parseDouble(duration.getValue());
            double factor;

            switch (selectedSport.getValue()) {
                case "Correr": factor = 0.12; sportImage.setValue(R.drawable.run); break;
                case "Nadar": factor = 0.13; sportImage.setValue(R.drawable.swim); break;
                case "Ciclismo": factor = 0.11; sportImage.setValue(R.drawable.bike); break;
                case "Caminar": factor = 0.05; sportImage.setValue(R.drawable.walk); break;
                default: factor = 0; break;
            }

            double total = w * t * factor;
            result.setValue(String.format(Locale.getDefault(), "%.2f kcal", total));
        } catch (Exception e) {
            result.setValue("Error en los datos");
        }
    }
}
