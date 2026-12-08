package com.example.atividade4;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "chamadas.db";
    private static final int DATABASE_VERSAO = 1;

    private static final String TABELA_CHAMADAS = "chamadas";

    private static final String COL_ID = "id";
    private static final String COL_NUMERO = "numero";
    private static final String COL_NOME = "nome";
    private static final String COL_QNT_LIGACOES = "qntLigacoes";

    public DbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSAO);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABELA_CHAMADAS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NUMERO + " TEXT UNIQUE, " +
                COL_NOME + " TEXT, " +
                COL_QNT_LIGACOES + " INTEGER)";

        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Nenhuma atualização de estrutura definida por enquanto.
    }

    public void registroChamada(String numero) {
        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.query(
                TABELA_CHAMADAS,
                new String[]{COL_ID, COL_QNT_LIGACOES},
                COL_NUMERO + " = ?",
                new String[]{numero},
                null, null, null
        );

        if (cursor.moveToFirst()) {
            int quantidade = cursor.getInt(
                    cursor.getColumnIndexOrThrow(COL_QNT_LIGACOES)
            );

            ContentValues valores = new ContentValues();
            valores.put(COL_QNT_LIGACOES, quantidade + 1);

            db.update(
                    TABELA_CHAMADAS,
                    valores,
                    COL_NUMERO + " = ?",
                    new String[]{numero}
            );

        } else {
            ContentValues valores = new ContentValues();
            valores.put(COL_NUMERO, numero);
            valores.put(COL_NOME, "Desconhecido");
            valores.put(COL_QNT_LIGACOES, 1);

            db.insert(TABELA_CHAMADAS, null, valores);
        }

        cursor.close();
        db.close();
    }

    public ArrayList<ChamadaRecebida> getTodasChamadas() {
        ArrayList<ChamadaRecebida> lista = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABELA_CHAMADAS,
                null
        );

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(
                        cursor.getColumnIndexOrThrow(COL_ID)
                );

                String numero = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_NUMERO)
                );

                String nome = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_NOME)
                );

                int quantidade = cursor.getInt(
                        cursor.getColumnIndexOrThrow(COL_QNT_LIGACOES)
                );

                ChamadaRecebida chamada = new ChamadaRecebida(
                        id, numero, nome, quantidade
                );

                lista.add(chamada);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return lista;
    }

    public void updateNome(int id, String novoNome) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues valores = new ContentValues();
        valores.put(COL_NOME, novoNome);

        db.update(
                TABELA_CHAMADAS,
                valores,
                COL_ID + " = ?",
                new String[]{String.valueOf(id)}
        );

        db.close();
    }

    public void deleteChamada(int id) {
        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(
                TABELA_CHAMADAS,
                COL_ID + " = ?",
                new String[]{String.valueOf(id)}
        );

        db.close();
    }
}