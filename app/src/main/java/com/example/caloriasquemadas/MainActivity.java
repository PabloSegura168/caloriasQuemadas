package com.example.caloriasquemadas;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import android.os.Bundle;
import com.example.caloriasquemadas.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private CaloriasViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Inicializar Data Binding
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);

        // Obtener el array de ejercicios desde resources
        String[] exerciseTypes = getResources().getStringArray(R.array.exercise_types);

        // Crear el ViewModel
        viewModel = new CaloriasViewModel(this, exerciseTypes);

        // Vincular el ViewModel al layout
        binding.setViewModel(viewModel);

        // Establecer el lifecycle owner
        binding.setLifecycleOwner(this);
    }
}