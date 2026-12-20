package com.example.dosecertaproject.Models;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.util.Log;

import androidx.annotation.Nullable;

import com.example.dosecertaproject.R;

import java.util.ArrayList;

public class BDHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "dosecerta";
    private static final int DB_VERSION = 2;
    private static final String TABLE_NAME = "packs";
    private final SQLiteDatabase db;

    private static final String ID = "id";
    private static final String NAME = "name";
    private static final String NUM_DISHES = "num_dishes";
    private static final String PRICE = "price";
    private static final String DESCRIPTION = "description";
    private static final String FOTO = "foto";


    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE_NAME + " (" +
                ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                NAME + " TEXT, " +
                NUM_DISHES + " INTEGER NOT NULL, " +
                PRICE + " DOUBLE NOT NULL, " +
                DESCRIPTION + " TEXT NOT NULL, " +
                FOTO + " INTENGER NOT NULL);";

        db.execSQL(sql);

        insertInitialPacks(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public BDHelper(@Nullable Context context) {
        super(context, DB_NAME, null, DB_VERSION);
        this.db = this.getWritableDatabase();
    }

    private void insertInitialPacks(SQLiteDatabase db) {
        insertPack(db, "Pack Individual", 1, 12.99, "Perfeito para quem quer receber apenas 1 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood);
        insertPack(db, "Pack Simples", 2, 23.99, "Perfeito para quem quer receber apenas 2 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood2);
        insertPack(db, "Pack Semanal", 5, 32.99, "Perfeito para quem quer receber apenas 5 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood);
        insertPack(db, "Pack Completo", 7, 51.99, "Perfeito para quem quer receber apenas 7 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood2);
        insertPack(db, "Pack Familiar", 10, 73.99, "Perfeito para quem quer receber apenas 10 refeições em casa, e nao se preocupar com mais nada.", R.drawable.platesoffood);
    }

    private void insertPack(SQLiteDatabase db, String name, int numDishes, double price, String description, int foto) {
        ContentValues values = new ContentValues();
        // do NOT put the ID here, SQLite generates it
        values.put(NAME, name);
        values.put(NUM_DISHES, numDishes);
        values.put(PRICE, price);
        values.put(DESCRIPTION, description);
        values.put(FOTO, foto);
        db.insert(TABLE_NAME, null, values);
    }


    //======CRUD=======
    public ArrayList<Pack> getAllPacksBD(){
        ArrayList<Pack> packs = new ArrayList<>();

        Cursor cursor = db.query(TABLE_NAME,
                new String[]{ID, NAME, NUM_DISHES, PRICE, DESCRIPTION, FOTO},
                null, null, null, null, null);

        if(cursor.moveToFirst()){
            do{
                Pack pack = new Pack(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getInt(2),
                        cursor.getDouble(3),
                        cursor.getString(4),
                        cursor.getString(5)
                );
                packs.add(pack);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return packs;
    }

    public Pack adicionarPackBD(Pack pack){
        ContentValues values = new ContentValues();

        values.put(ID, pack.getId());
        values.put(NAME, pack.getName());
        values.put(NUM_DISHES, pack.getNum_dishes());
        values.put(PRICE, pack.getPrice());
        values.put(DESCRIPTION, pack.getDescription());
        //values.put(FOTO, pack.getFoto());

        long result = db.insert(TABLE_NAME, null, values);
        if(result == -1){
            Log.d("DEBUG", "Erro");
            return null;
        }else {
            Log.d("DEBUG", "Deu bom");
            //livro.setId((int) result);
            return pack;
        }
    }

    public boolean editarPackBD(Pack pack){
        ContentValues values = new ContentValues();

        values.put(NAME, pack.getName());
        values.put(NUM_DISHES, pack.getNum_dishes());
        values.put(PRICE, pack.getPrice());
        values.put(DESCRIPTION, pack.getDescription());
        values.put(FOTO, pack.getFoto());

        Log.d("DEBUG", "A editar pack com id: " + pack.getId());

        int linhas = db.update(TABLE_NAME, values,
                ID + " = ?" ,
                new String[]{ String.valueOf(pack.getId())});

        Log.d("DEBUG", "Linhas alteradas: " + linhas);

        if(linhas > 0){
            return true;
        }else {
            return false;
        }
    }

    public boolean removerPackBD(int id){
        int linhas = db.delete(TABLE_NAME,
                ID + " = ?",
                new String[]{String.valueOf(id)});

        if(linhas > 0){
            return true;
        }else {
            return false;
        }
    }

    public Pack getPackBD(int id) {
        Cursor cursor = db.query(TABLE_NAME,
                new String[]{ID, NAME, NUM_DISHES, PRICE, DESCRIPTION, FOTO},
                ID + " = ?",
                new String[]{String.valueOf(id)},
                null, null, null);

        Pack pack= null;

        if (cursor.moveToFirst()) {
            pack = new Pack(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getInt(2),
                    cursor.getDouble(3),
                    cursor.getString(4),
                    cursor.getString(5)
            );
        }
        cursor.close();
        return pack;
    }

    public void removerAllPacksBD() {
        int linhas = db.delete(TABLE_NAME,
                null,
                null);
    }

}
