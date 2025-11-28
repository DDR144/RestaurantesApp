package com.example.restaurantesapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.Arrays;
import java.util.List;

public class DetallesActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;
    private int restauranteId;
    private Restaurante restaurante;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalles);

        Toolbar toolbar = findViewById(R.id.toolbar_detail);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        databaseHelper = new DatabaseHelper(this);

        if (getIntent().hasExtra("ID_RESTAURANTE")) {
            restauranteId = getIntent().getIntExtra("ID_RESTAURANTE", -1);
        } else {
            finish();
            return;
        }

        FloatingActionButton fabEdit = findViewById(R.id.fab_edit);
        fabEdit.setOnClickListener(v -> {
            Intent intent = new Intent(DetallesActivity.this, FormularioActivity.class);
            intent.putExtra("ID_RESTAURANTE", restauranteId);
            startActivity(intent);
        });

        setupSlider();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        restaurante = databaseHelper.getRestaurante(restauranteId);
        if (restaurante != null) {
            TextView tvNombre = findViewById(R.id.tv_nombre_detail);
            TextView tvCategoria = findViewById(R.id.tv_categoria_detail);
            RatingBar ratingBar = findViewById(R.id.rating_detail);
            TextView tvDireccion = findViewById(R.id.tv_direccion_detail);
            TextView tvTelefono = findViewById(R.id.tv_telefono_detail);
            TextView tvDescripcion = findViewById(R.id.tv_descripcion_detail);

            tvNombre.setText(restaurante.getNombre());
            tvCategoria.setText(restaurante.getCategoria());
            ratingBar.setRating(restaurante.getPuntuacion());
            tvDireccion.setText(restaurante.getDireccion());
            tvTelefono.setText(restaurante.getTelefono());
            tvDescripcion.setText(restaurante.getDescripcion());
        } else {
            Toast.makeText(this, "Error al cargar restaurante", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void setupSlider() {
        ViewPager2 viewPager = findViewById(R.id.view_pager_images);
        // Using placeholders
        List<Integer> images = Arrays.asList(
                android.R.drawable.ic_menu_gallery,
                android.R.drawable.ic_menu_camera,
                android.R.drawable.ic_menu_view
        );
        ImageSliderAdapter adapter = new ImageSliderAdapter(images);
        viewPager.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
