package com.example.entrenamientoapp;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.entrenamientoapp.fragments.AddEntrenamientoDialogFragment;
import com.example.entrenamientoapp.fragments.DetalleFragment;
import com.example.entrenamientoapp.fragments.ListaFragment;
import com.example.entrenamientoapp.R;

public class MainActivity extends AppCompatActivity {
    private Toolbar toolbar;
    private FrameLayout fragmentContainerPortrait;
    private LinearLayout containerLandscape;
    private FrameLayout fragmentContainer1;
    private FrameLayout fragmentContainer2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Configurar Toolbar
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Referenciar vistas
        fragmentContainerPortrait = findViewById(R.id.fragment_container_portrait);
        containerLandscape = findViewById(R.id.container_landscape);
        fragmentContainer1 = findViewById(R.id.fragment_container_1);
        fragmentContainer2 = findViewById(R.id.fragment_container_2);

        // Configurar navegación back
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
                    getSupportFragmentManager().popBackStack();
                } else {
                    finish();
                }
            }
        });

        // Cargar fragmento inicial
        cargarFragmentoInicial();
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarUIsegunOrientacion();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        actualizarUIsegunOrientacion();
    }

    private void actualizarUIsegunOrientacion() {
        int orientation = getResources().getConfiguration().orientation;

        if (orientation == Configuration.ORIENTATION_LANDSCAPE) {
            // MODO LANDSCAPE
            fragmentContainerPortrait.setVisibility(View.GONE);
            containerLandscape.setVisibility(View.VISIBLE);
            cargarFragmentsParaLandscape();
        } else {
            // MODO PORTRAIT
            containerLandscape.setVisibility(View.GONE);
            fragmentContainerPortrait.setVisibility(View.VISIBLE);
        }
    }

    private void cargarFragmentoInicial() {
        ListaFragment listaFragment = new ListaFragment();
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container_portrait, listaFragment, "ListaFragment");
        transaction.commit();
    }

    private void cargarFragmentsParaLandscape() {
        FragmentManager fm = getSupportFragmentManager();

        // Panel izquierdo: Lista
        if (fm.findFragmentById(R.id.fragment_container_1) == null) {
            ListaFragment listaFragment = new ListaFragment();
            FragmentTransaction transaction = fm.beginTransaction();
            transaction.replace(R.id.fragment_container_1, listaFragment, "ListaFragment_Land");
            transaction.commit();
        }

        // Panel derecho: Detalle
        if (fm.findFragmentById(R.id.fragment_container_2) == null) {
            FragmentTransaction transaction = fm.beginTransaction();
            transaction.replace(R.id.fragment_container_2, new DetalleFragment(), "DetalleFragment_Land");
            transaction.commit();
        }
    }

    // Método para cargar fragmento de detalle
    public void cargarFragmentoDetalle(Bundle bundle) {
        int orientation = getResources().getConfiguration().orientation;

        if (orientation == Configuration.ORIENTATION_LANDSCAPE) {
            // LANDSCAPE: Actualizar fragment existente
            FragmentManager fm = getSupportFragmentManager();
            DetalleFragment detalleFragment = (DetalleFragment) fm.findFragmentById(R.id.fragment_container_2);

            if (detalleFragment != null) {
                detalleFragment.actualizarDatos(bundle);
            }
        } else {
            // PORTRAIT: Reemplazar fragment
            DetalleFragment detalleFragment = new DetalleFragment();
            detalleFragment.setArguments(bundle);

            FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container_portrait, detalleFragment);
            transaction.addToBackStack("detalle");
            transaction.setCustomAnimations(
                    R.anim.slide_in_right,
                    R.anim.slide_out_left,
                    R.anim.slide_in_left,
                    R.anim.slide_out_right
            );
            transaction.commit();
        }
    }

    // Método para añadir nuevo entrenamiento
    public void onEntrenamientoAdded(String nombre, String descripcion) {
        FragmentManager fm = getSupportFragmentManager();
        ListaFragment listaFragment = null;

        if (getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE) {
            listaFragment = (ListaFragment) fm.findFragmentById(R.id.fragment_container_1);
        } else {
            listaFragment = (ListaFragment) fm.findFragmentById(R.id.fragment_container_portrait);
        }

        if (listaFragment != null) {
            listaFragment.agregarEntrenamientoPersonalizado(nombre, descripcion);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_add) {
            AddEntrenamientoDialogFragment dialog = new AddEntrenamientoDialogFragment();
            dialog.show(getSupportFragmentManager(), "AddEntrenamientoDialog");
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}