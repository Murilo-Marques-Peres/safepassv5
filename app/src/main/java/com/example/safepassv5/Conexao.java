package com.example.safepassv5;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class Conexao extends SQLiteOpenHelper {
    private static final String name = "bancoPass";
    private static final int version = 1;

    public Conexao(Context context){
        super(context, name, null, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE passinitial (id INTEGER PRIMARY KEY AUTOINCREMENT, senhainitial TEXT)";
        db.execSQL(CREATE_TABLE);

        String INSERT_INITIAL_ROW = "INSERT INTO passinitial (senhainitial) VALUES ('Spidersnow')";
        db.execSQL(INSERT_INITIAL_ROW);

        String CREATE_TABLE2 = "CREATE TABLE passdata (id INTEGER PRIMARY KEY AUTOINCREMENT, plataforma TEXT, usuariodata TEXT, senhadata TEXT)";
        db.execSQL(CREATE_TABLE2);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
