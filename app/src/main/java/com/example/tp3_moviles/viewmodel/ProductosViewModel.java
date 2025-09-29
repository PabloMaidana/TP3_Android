package com.example.tp3_moviles.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.tp3_moviles.model.Producto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ProductosViewModel extends AndroidViewModel {

    private static final List<Producto> listaProductos = new ArrayList<>();
    private MutableLiveData<List<Producto>> mProductos;
    private MutableLiveData<String> mMensaje;
    public ProductosViewModel(@NonNull Application application) {
        super(application);
    }
    public LiveData<List<Producto>> getProductos() {
        if (mProductos == null){
            mProductos = new MutableLiveData<>();
        }
        return mProductos;
    }
    public LiveData<String> getMensaje() {
        if (mMensaje == null){
            mMensaje = new MutableLiveData<>();
        }
        return mMensaje;
    }
    public void cargarProductos() {
        if (mProductos == null) mProductos = new MutableLiveData<>();
        List<Producto> prod = new ArrayList<>(listaProductos);
        Collections.sort(prod, Comparator.comparing(Producto::getDescripcion, String::compareToIgnoreCase));
        mProductos.setValue(prod);
    }
    public void agregarProducto(String codigo, String descripcion, String precioTexto) {

        if (codigo == null || codigo.trim().isEmpty()
                || descripcion == null || descripcion.trim().isEmpty()
                || precioTexto == null || precioTexto.trim().isEmpty()) {
            mMensaje.setValue("Los campos son obligatorios.");
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(precioTexto.trim());
        } catch (NumberFormatException e) {
            mMensaje.setValue("El precio debe ser numérico.");
            return;
        }
        if (precio < 0) {
            mMensaje.setValue("el precio no puede ser negativo.");
            return;
        }

        for (Producto p : listaProductos) {
            if (p.getCodigo().equalsIgnoreCase(codigo.trim())) {
                mMensaje.setValue("ya existe un producto con ese codigo.");
                return;
            }
        }

        listaProductos.add(new Producto(codigo.trim(), descripcion.trim(), precio));
        mMensaje.setValue("Producto agregado correctamente.");

        cargarProductos();
    }
}
