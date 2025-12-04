package com.example.entrenamientoapp.fragments;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.entrenamientoapp.R;
import com.example.entrenamientoapp.model.Entrenamiento;

public class DetalleFragment extends Fragment {
    private static final String ARG_ENTRENAMIENTO = "entrenamiento";

    private TextView textViewNombre;
    private TextView textViewDescripcion;
    private Button btnEditar;
    private Button btnEliminar;
    private Button btnVolver;

    private Entrenamiento entrenamiento;

    public void actualizarDatos(Bundle bundle) {
    }

    // Interfaz para comunicación
    public interface DetalleFragmentListener {
        void onEditarEntrenamiento(Entrenamiento entrenamiento);
        void onEliminarEntrenamiento(Entrenamiento entrenamiento);
        void onVolverLista();
    }

    private DetalleFragmentListener listener;

    public static DetalleFragment newInstance(Entrenamiento entrenamiento) {
        DetalleFragment fragment = new DetalleFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_ENTRENAMIENTO, entrenamiento);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            entrenamiento = (Entrenamiento) getArguments().getSerializable(ARG_ENTRENAMIENTO);
        }
    }

    @SuppressLint("MissingInflatedId")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detalle, container, false);

        textViewNombre = view.findViewById(R.id.textViewNombreDetalle);
        textViewDescripcion = view.findViewById(R.id.textViewDescripcionDetalle);
        btnEditar = view.findViewById(R.id.btnEditar);
        btnEliminar = view.findViewById(R.id.btnEliminar);
        btnVolver = view.findViewById(R.id.btnVolver);

        // Mostrar datos del entrenamiento
        if (entrenamiento != null) {
            textViewNombre.setText(entrenamiento.getNombre());
            textViewDescripcion.setText(entrenamiento.getDescripcion());
        } else {
            textViewNombre.setText("No hay datos");
            textViewDescripcion.setText("");
        }

        // Configurar botones
        btnEditar.setOnClickListener(v -> {
            if (entrenamiento != null && listener != null) {
                listener.onEditarEntrenamiento(entrenamiento);
            } else {
                Toast.makeText(getContext(), "No se puede editar", Toast.LENGTH_SHORT).show();
            }
        });

        btnEliminar.setOnClickListener(v -> {
            if (entrenamiento != null && listener != null) {
                // Confirmar eliminación
                listener.onEliminarEntrenamiento(entrenamiento);
            } else {
                Toast.makeText(getContext(), "No se puede eliminar", Toast.LENGTH_SHORT).show();
            }
        });

        btnVolver.setOnClickListener(v -> {
            if (listener != null) {
                listener.onVolverLista();
            }
        });

        return view;
    }

    @Override
    public void onAttach(android.content.Context context) {
        super.onAttach(context);
        try {
            listener = (DetalleFragmentListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString()
                    + " debe implementar DetalleFragmentListener");
        }
    }

    // Método para actualizar los datos
    public void actualizarEntrenamiento(Entrenamiento nuevoEntrenamiento) {
        this.entrenamiento = nuevoEntrenamiento;
        if (textViewNombre != null && textViewDescripcion != null) {
            textViewNombre.setText(nuevoEntrenamiento.getNombre());
            textViewDescripcion.setText(nuevoEntrenamiento.getDescripcion());
        }
    }
}