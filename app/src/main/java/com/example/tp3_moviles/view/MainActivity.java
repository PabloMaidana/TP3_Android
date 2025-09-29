package com.example.tp3_moviles.view;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.tp3_moviles.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnCargar.setOnClickListener(v ->
                startActivity(new Intent(this, CargarProductoActivity.class))
        );

        binding.btnListar.setOnClickListener(v ->
                startActivity(new Intent(this, ListarProductosActivity.class))
        );

        binding.btnSalir.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Salir")
                    .setMessage("¿Desea cerrar la aplicación?")
                    .setPositiveButton("Sí", (d, w) -> finishAffinity())
                    .setNegativeButton("No", null)
                    .show();
        });
    }
}