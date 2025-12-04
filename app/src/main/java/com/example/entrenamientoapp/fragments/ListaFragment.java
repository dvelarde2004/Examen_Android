package com.example.entrenamientoapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.entrenamientoapp.R;
import com.example.entrenamientoapp.adapter.EntrenamientoAdapter;
import com.example.entrenamientoapp.model.Entrenamiento;

import java.util.ArrayList;
import java.util.List;

public class ListaFragment extends Fragment {
    private RecyclerView recyclerView;
    private EntrenamientoAdapter adapter;
    private List<Entrenamiento> entrenamientos;

    public void agregarEntrenamientoPersonalizado(String nombre, String descripcion) {

    }

    // Interfaz para comunicación
    public interface EntrenamientoClickListener {
        void onEntrenamientoClick(Entrenamiento entrenamiento);
        void onEntrenamientoLongClick(Entrenamiento entrenamiento);
    }

    private EntrenamientoClickListener listener;

    public static ListaFragment newInstance() {
        return new ListaFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_lista, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewEntrenamientos);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Inicializar lista de entrenamientos
        entrenamientos = new ArrayList<>();

        // Inicializar adaptador
        adapter = new EntrenamientoAdapter(entrenamientos, new EntrenamientoAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Entrenamiento entrenamiento) {
                if (listener != null) {
                    listener.onEntrenamientoClick(entrenamiento);
                }
            }

            @Override
            public void onItemLongClick(Entrenamiento entrenamiento) {
                if (listener != null) {
                    listener.onEntrenamientoLongClick(entrenamiento);
                }
            }
        });

        recyclerView.setAdapter(adapter);

        return view;
    }

    @Override
    public void onAttach(android.content.Context context) {
        super.onAttach(context);
        try {
            listener = (EntrenamientoClickListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString()
                    + " debe implementar EntrenamientoClickListener");
        }
    }

    // Método para actualizar la lista
    public void actualizarLista(List<Entrenamiento> nuevosEntrenamientos) {
        if (adapter != null) {
            entrenamientos.clear();
            entrenamientos.addAll(nuevosEntrenamientos);
            adapter.notifyDataSetChanged();

            if (entrenamientos.isEmpty()) {
                Toast.makeText(getContext(), "No hay entrenamientos disponibles", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Método para añadir un entrenamiento
    public void añadirEntrenamiento(Entrenamiento entrenamiento) {
        if (adapter != null) {
            entrenamientos.add(entrenamiento);
            adapter.notifyItemInserted(entrenamientos.size() - 1);
            recyclerView.smoothScrollToPosition(entrenamientos.size() - 1);
        }
    }

    // Método para eliminar un entrenamiento
    public void eliminarEntrenamiento(Entrenamiento entrenamiento) {
        if (adapter != null) {
            int position = entrenamientos.indexOf(entrenamiento);
            if (position != -1) {
                entrenamientos.remove(position);
                adapter.notifyItemRemoved(position);
            }
        }
    }
}