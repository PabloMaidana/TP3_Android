package com.example.tp3_moviles.view;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.tp3_moviles.R;
import com.example.tp3_moviles.databinding.ActivityListarProductosBinding;
import com.example.tp3_moviles.view.adapter.ProductoAdapter;
import com.example.tp3_moviles.viewmodel.ProductosViewModel;

import java.util.ArrayList;

public class ListarProductosActivity extends AppCompatActivity {
    private ActivityListarProductosBinding binding;
    private ProductosViewModel vm;
    private ProductoAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityListarProductosBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        vm = new ViewModelProvider(this).get(ProductosViewModel.class);

        adapter = new ProductoAdapter(new ArrayList<>(), this);
        binding.recycler.setLayoutManager(new LinearLayoutManager(this));
        binding.recycler.setAdapter(adapter);

        vm.getProductos().observe(this, productos -> adapter.actualizarLista(productos));
    }

    @Override
    protected void onResume() {
        super.onResume();
        vm.cargarProductos();
    }
}