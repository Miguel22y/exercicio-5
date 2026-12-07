package com.example.exercicio5;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DbHelper extends SQLiteOpenHelper {
    private static final String NOME_BANCO = "senai_clientes.db";
    private static final int VERSAO_BANCO = 1;

    public DbHelper(Context context) {
        super(context, NOME_BANCO, null, VERSAO_BANCO);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE cliente (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT NOT NULL, " +
                "telefone TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int antigaVersion, int novaVersion) {
        db.execSQL("DROP TABLE IF EXISTS cliente");
        onCreate(db);
    }
}