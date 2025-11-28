package com.example.restaurantesapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "restaurantes.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_NAME = "restaurantes";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NOMBRE = "nombre";
    public static final String COLUMN_CATEGORIA = "categoria";
    public static final String COLUMN_PUNTUACION = "puntuacion";
    public static final String COLUMN_DIRECCION = "direccion";
    public static final String COLUMN_TELEFONO = "telefono";
    public static final String COLUMN_DESCRIPCION = "descripcion";
    public static final String COLUMN_IMAGENES = "imagenes";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NOMBRE + " TEXT, " +
                COLUMN_CATEGORIA + " TEXT, " +
                COLUMN_PUNTUACION + " REAL, " +
                COLUMN_DIRECCION + " TEXT, " +
                COLUMN_TELEFONO + " TEXT, " +
                COLUMN_DESCRIPCION + " TEXT, " +
                COLUMN_IMAGENES + " TEXT)";
        db.execSQL(createTable);
        
        // Insert sample data
        insertSampleData(db);
    }

    private void insertSampleData(SQLiteDatabase db) {
        // Helper method inside onCreate to populate initial data
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, "La Piazza");
        values.put(COLUMN_CATEGORIA, "Italiano");
        values.put(COLUMN_PUNTUACION, 4.5);
        values.put(COLUMN_DIRECCION, "Av. Principal 123");
        values.put(COLUMN_TELEFONO, "555-0101");
        values.put(COLUMN_DESCRIPCION, "La mejor pasta de la ciudad.");
        values.put(COLUMN_IMAGENES, ""); // Empty for placeholders
        db.insert(TABLE_NAME, null, values);

        values.clear();
        values.put(COLUMN_NOMBRE, "Sushi Master");
        values.put(COLUMN_CATEGORIA, "Japonés");
        values.put(COLUMN_PUNTUACION, 4.8);
        values.put(COLUMN_DIRECCION, "Calle Tokyo 456");
        values.put(COLUMN_TELEFONO, "555-0102");
        values.put(COLUMN_DESCRIPCION, "Sushi fresco todos los días.");
        values.put(COLUMN_IMAGENES, "");
        db.insert(TABLE_NAME, null, values);
        
        values.clear();
        values.put(COLUMN_NOMBRE, "El Café de la Esquina");
        values.put(COLUMN_CATEGORIA, "Cafetería");
        values.put(COLUMN_PUNTUACION, 4.2);
        values.put(COLUMN_DIRECCION, "Plaza Central 789");
        values.put(COLUMN_TELEFONO, "555-0103");
        values.put(COLUMN_DESCRIPCION, "Café de especialidad y postres caseros.");
        values.put(COLUMN_IMAGENES, "");
        db.insert(TABLE_NAME, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public long addRestaurante(Restaurante restaurante) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, restaurante.getNombre());
        values.put(COLUMN_CATEGORIA, restaurante.getCategoria());
        values.put(COLUMN_PUNTUACION, restaurante.getPuntuacion());
        values.put(COLUMN_DIRECCION, restaurante.getDireccion());
        values.put(COLUMN_TELEFONO, restaurante.getTelefono());
        values.put(COLUMN_DESCRIPCION, restaurante.getDescripcion());
        values.put(COLUMN_IMAGENES, restaurante.getImagenes());
        long id = db.insert(TABLE_NAME, null, values);
        db.close();
        return id;
    }

    public int updateRestaurante(Restaurante restaurante) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, restaurante.getNombre());
        values.put(COLUMN_CATEGORIA, restaurante.getCategoria());
        values.put(COLUMN_PUNTUACION, restaurante.getPuntuacion());
        values.put(COLUMN_DIRECCION, restaurante.getDireccion());
        values.put(COLUMN_TELEFONO, restaurante.getTelefono());
        values.put(COLUMN_DESCRIPCION, restaurante.getDescripcion());
        values.put(COLUMN_IMAGENES, restaurante.getImagenes());
        int rows = db.update(TABLE_NAME, values, COLUMN_ID + " = ?", new String[]{String.valueOf(restaurante.getId())});
        db.close();
        return rows;
    }

    public void deleteRestaurante(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public List<Restaurante> getAllRestaurantes() {
        List<Restaurante> lista = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NAME;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Restaurante r = new Restaurante();
                r.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                r.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)));
                r.setCategoria(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORIA)));
                r.setPuntuacion(cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_PUNTUACION)));
                r.setDireccion(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIRECCION)));
                r.setTelefono(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TELEFONO)));
                r.setDescripcion(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPCION)));
                r.setImagenes(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGENES)));
                lista.add(r);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }
    
    public Restaurante getRestaurante(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_NAME, null, COLUMN_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);
        Restaurante r = null;
        if (cursor != null && cursor.moveToFirst()) {
            r = new Restaurante();
            r.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            r.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)));
            r.setCategoria(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORIA)));
            r.setPuntuacion(cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_PUNTUACION)));
            r.setDireccion(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIRECCION)));
            r.setTelefono(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TELEFONO)));
            r.setDescripcion(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPCION)));
            r.setImagenes(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGENES)));
            cursor.close();
        }
        db.close();
        return r;
    }
}
