package com.example.restaurantesapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class FormularioActivity extends AppCompatActivity {

    private TextInputEditText etNombre, etDireccion, etTelefono, etDescripcion;
    private Spinner spinnerCategoria;
    private RatingBar ratingBar;
    private DatabaseHelper databaseHelper;
    private int restauranteId = -1; // -1 for new, else update

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario);
        setTitle(R.string.title_activity_formulario);

        etNombre = findViewById(R.id.et_nombre);
        etDireccion = findViewById(R.id.et_direccion);
        etTelefono = findViewById(R.id.et_telefono);
        etDescripcion = findViewById(R.id.et_descripcion);
        spinnerCategoria = findViewById(R.id.spinner_categoria);
        ratingBar = findViewById(R.id.rating_bar);
        Button btnGuardar = findViewById(R.id.btn_guardar);
        Button btnCancelar = findViewById(R.id.btn_cancelar);

        databaseHelper = new DatabaseHelper(this);

        // Setup Spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.categorias_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategoria.setAdapter(adapter);

        // Check if we are editing
        if (getIntent().hasExtra("ID_RESTAURANTE")) {
            restauranteId = getIntent().getIntExtra("ID_RESTAURANTE", -1);
            cargarDatosRestaurante(restauranteId);
        }

        btnGuardar.setOnClickListener(v -> guardarRestaurante());
        btnCancelar.setOnClickListener(v -> finish());
    }

    private void cargarDatosRestaurante(int id) {
        Restaurante r = databaseHelper.getRestaurante(id);
        if (r != null) {
            etNombre.setText(r.getNombre());
            etDireccion.setText(r.getDireccion());
            etTelefono.setText(r.getTelefono());
            etDescripcion.setText(r.getDescripcion());
            ratingBar.setRating(r.getPuntuacion());

            String[] categorias = getResources().getStringArray(R.array.categorias_array);
            for (int i = 0; i < categorias.length; i++) {
                if (categorias[i].equals(r.getCategoria())) {
                    spinnerCategoria.setSelection(i);
                    break;
                }
            }
        }
    }

    private void guardarRestaurante() {
        String nombre = etNombre.getText().toString().trim();
        String direccion = etDireccion.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();
        String categoria = spinnerCategoria.getSelectedItem().toString();
        float puntuacion = ratingBar.getRating();

        if (TextUtils.isEmpty(nombre)) {
            etNombre.setError(getString(R.string.msg_campo_requerido));
            return;
        }
        if (TextUtils.isEmpty(telefono)) { // Basic validation
             etTelefono.setError(getString(R.string.msg_campo_requerido));
             return;
        }
        
        Restaurante r = new Restaurante(nombre, categoria, puntuacion, direccion, telefono, descripcion, "");
        
        if (restauranteId != -1) {
            r.setId(restauranteId);
            databaseHelper.updateRestaurante(r);
        } else {
            databaseHelper.addRestaurante(r);
        }

        Toast.makeText(this, R.string.msg_guardado_exito, Toast.LENGTH_SHORT).show();
        finish();
    }
}
