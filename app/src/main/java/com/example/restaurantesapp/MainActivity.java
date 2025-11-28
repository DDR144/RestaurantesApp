package com.example.restaurantesapp;

import android.content.Intent;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private RecyclerView recyclerView;
    private RestauranteAdapter adapter;
    private DatabaseHelper databaseHelper;
    private List<Restaurante> restauranteList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.nav_header_title, R.string.nav_header_subtitle);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        databaseHelper = new DatabaseHelper(this);
        
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, FormularioActivity.class);
            startActivity(intent);
        });

        setupSwipeToDelete();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadRestaurantes();
    }

    private void loadRestaurantes() {
        restauranteList = databaseHelper.getAllRestaurantes();
        adapter = new RestauranteAdapter(this, restauranteList, restaurante -> {
            Intent intent = new Intent(MainActivity.this, DetallesActivity.class);
            intent.putExtra("ID_RESTAURANTE", restaurante.getId());
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);
    }

    private void setupSwipeToDelete() {
        ItemTouchHelper.SimpleCallback simpleItemTouchCallback = new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                Restaurante restauranteToDelete = adapter.getRestauranteAt(position);

                new MaterialAlertDialogBuilder(MainActivity.this)
                        .setTitle(R.string.menu_eliminar)
                        .setMessage(R.string.msg_confirmar_eliminar)
                        .setPositiveButton(R.string.btn_si, (dialog, which) -> {
                            databaseHelper.deleteRestaurante(restauranteToDelete.getId());
                            adapter.removeRestauranteAt(position);
                            Snackbar.make(recyclerView, "Restaurante eliminado", Snackbar.LENGTH_LONG).show();
                        })
                        .setNegativeButton(R.string.btn_no, (dialog, which) -> {
                            adapter.notifyItemChanged(position);
                        })
                        .show();
            }
            
            @Override
            public void onChildDraw(@NonNull Canvas c, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, float dX, float dY, int actionState, boolean isCurrentlyActive) {
                // Optional: Add delete icon or background color
                super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive);
            }
        };

        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(simpleItemTouchCallback);
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_home) {
            // Already here
        } else if (id == R.id.nav_add) {
            Intent intent = new Intent(MainActivity.this, FormularioActivity.class);
            startActivity(intent);
        } else if (id == R.id.nav_about) {
            new MaterialAlertDialogBuilder(this)
                    .setTitle(R.string.menu_about)
                    .setMessage(R.string.about_msg)
                    .setPositiveButton("OK", null)
                    .show();
        } else if (id == R.id.nav_settings) {
            Toast.makeText(this, "Configuración no implementada", Toast.LENGTH_SHORT).show();
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
