package com.example.exercicio5;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

public class ClienteDao {
    private final DbHelper helper;

    public ClienteDao(Context context) {
        this.helper = new DbHelper(context);
    }

    public void adicionar(String nome, String telefone) {
        SQLiteDatabase db = helper.getWritableDatabase();
        try {
            ContentValues valores = new ContentValues();
            valores.put("nome", nome);
            valores.put("telefone", telefone);
            db.insert("cliente", null, valores);
        } finally {
            db.close();
        }
    }

    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = null;

        try {
            // Requisito: Ordenado por uma coluna (nome)
            cursor = db.rawQuery("SELECT id, nome, telefone FROM cliente ORDER BY nome ASC", null);

            while (cursor.moveToNext()) {
                int id = cursor.getInt(0);
                String nome = cursor.getString(1);
                String telefone = cursor.getString(2);
                lista.add(new Cliente(id, nome, telefone));
            }
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }
        return lista;
    }
}