package com.example.tp3_moviles.view;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.tp3_moviles.R;
import com.example.tp3_moviles.databinding.ActivityCargarProductoBinding;
import com.example.tp3_moviles.viewmodel.ProductosViewModel;

public class CargarProductoActivity extends AppCompatActivity {
    private ActivityCargarProductoBinding binding;
    private ProductosViewModel vm;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCargarProductoBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        vm = new ViewModelProvider(this).get(ProductosViewModel.class);

        vm.getMensaje().observe(this, msg -> {
            if (msg != null && !msg.isEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
                if (msg.contains("correctamente")) {

                    binding.etCodigo.setText("");
                    binding.etDescripcion.setText("");
                    binding.etPrecio.setText("");
                    binding.etCodigo.requestFocus();
                }
            }
        });

        binding.btnGuardar.setOnClickListener(v ->
                vm.agregarProducto(
                        binding.etCodigo.getText().toString(),
                        binding.etDescripcion.getText().toString(),
                        binding.etPrecio.getText().toString()
                )
        );
    }
}