package com.example.entrenamientoapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.entrenamientoapp.R;
import com.example.entrenamientoapp.model.Entrenamiento;
import java.util.List;

public class EntrenamientoAdapter extends ArrayAdapter<Entrenamiento> {
    private Context context;
    private List<Entrenamiento> entrenamientos;
    private LayoutInflater inflater;

    public EntrenamientoAdapter(Context context, List<Entrenamiento> entrenamientos) {
        super(context, R.layout.item_entrenamiento, entrenamientos);
        this.context = context;
        this.entrenamientos = entrenamientos;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_entrenamiento, parent, false);
            holder = new ViewHolder();
            holder.imagenItem = convertView.findViewById(R.id.imagenItem);
            holder.nombreItem = convertView.findViewById(R.id.tituloItem);
            holder.descripcionItem = convertView.findViewById(R.id.tipoItem);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Entrenamiento entrenamiento = entrenamientos.get(position);
        holder.nombreItem.setText(entrenamiento.getNombre());
        holder.descripcionItem.setText(entrenamiento.getDescripcion());
        holder.imagenItem.setImageResource(entrenamiento.getImagenId());

        return convertView;
    }

    private static class ViewHolder {
        ImageView imagenItem;
        TextView nombreItem;
        TextView descripcionItem;
    }
}