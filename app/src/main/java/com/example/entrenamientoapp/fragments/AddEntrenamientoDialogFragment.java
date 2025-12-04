package com.example.entrenamientoapp.fragments;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;

import com.example.entrenamientoapp.R;

public class AddEntrenamientoDialogFragment extends DialogFragment {
    private EditText editTextNombre;
    private EditText editTextDescripcion;

    // Interfaz para comunicación
    public interface AddEntrenamientoListener {
        void onEntrenamientoAdded(String nombre, String descripcion);
        boolean verificarNombreExistente(String nombre);
    }

    private AddEntrenamientoListener listener;

    public static AddEntrenamientoDialogFragment newInstance() {
        return new AddEntrenamientoDialogFragment();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_add_entrenamiento, null);

        editTextNombre = view.findViewById(R.id.editTextTitulo);
        editTextDescripcion = view.findViewById(R.id.editTextDescripcion);
        Button btnCancelar = view.findViewById(R.id.btnCancelar);
        Button btnGuardar = view.findViewById(R.id.btnGuardar);

        builder.setView(view)
                .setTitle("Añadir Entrenamiento");

        btnCancelar.setOnClickListener(v -> dismiss());
        btnGuardar.setOnClickListener(v -> guardarEntrenamiento());

        return builder.create();
    }

    @Override
    public void onAttach(android.content.Context context) {
        super.onAttach(context);
        try {
            listener = (AddEntrenamientoListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString()
                    + " debe implementar AddEntrenamientoListener");
        }
    }

    private void guardarEntrenamiento() {
        String nombre = editTextNombre.getText().toString().trim();
        String descripcion = editTextDescripcion.getText().toString().trim();

        // Validaciones
        if (nombre.isEmpty()) {
            Toast.makeText(requireActivity(), "El nombre no puede estar vacío", Toast.LENGTH_SHORT).show();
            return;
        }
        if (nombre.length() > 30) {
            Toast.makeText(requireActivity(), "Máximo 30 caracteres para el nombre", Toast.LENGTH_SHORT).show();
            return;
        }
        if (descripcion.isEmpty()) {
            Toast.makeText(requireActivity(), "La descripción no puede estar vacía", Toast.LENGTH_SHORT).show();
            return;
        }
        if (descripcion.length() > 100) {
            Toast.makeText(requireActivity(), "Máximo 100 caracteres para la descripción", Toast.LENGTH_SHORT).show();
            return;
        }

        // Verificar duplicados
        if (listener.verificarNombreExistente(nombre)) {
            Toast.makeText(requireActivity(), "Ya existe un entrenamiento con ese nombre", Toast.LENGTH_SHORT).show();
            return;
        }

        // Añadir entrenamiento
        listener.onEntrenamientoAdded(nombre, descripcion);
        Toast.makeText(requireActivity(), "Entrenamiento añadido correctamente", Toast.LENGTH_SHORT).show();
        dismiss();
    }
}