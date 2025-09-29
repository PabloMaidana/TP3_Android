package com.example.tp3_moviles.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp3_moviles.R;
import com.example.tp3_moviles.model.Producto;

import java.util.List;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ViewHolderProducto> {

    private List<Producto> listado;
    private Context context;
    private LayoutInflater inflater;

    public ProductoAdapter(List<Producto> listado, Context context) {
        this.listado = listado;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ViewHolderProducto onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = inflater.inflate(R.layout.item_producto, parent, false);
        return new ViewHolderProducto(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderProducto holder, int position) {
        Producto productoActual = listado.get(position);
        holder.tvCodigo.setText("Código: " + productoActual.getCodigo());
        holder.tvDescripcion.setText("Descripción: " + productoActual.getDescripcion());
        holder.tvPrecio.setText("Precio: $ " + productoActual.getPrecio());
    }

    @Override
    public int getItemCount() {
        return listado.size();
    }

    public void actualizarLista(List<Producto> nuevaLista){
        this.listado = nuevaLista;
        notifyDataSetChanged();
    }

    public static class ViewHolderProducto extends RecyclerView.ViewHolder {
        TextView tvCodigo, tvDescripcion, tvPrecio;

        public ViewHolderProducto(@NonNull View itemView) {
            super(itemView);
            tvCodigo = itemView.findViewById(R.id.tvCodigo);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
        }
    }
}
