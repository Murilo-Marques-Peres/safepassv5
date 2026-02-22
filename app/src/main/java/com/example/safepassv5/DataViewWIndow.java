package com.example.safepassv5;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class DataViewWIndow extends AppCompatActivity {

    private ArrayList<InfoPass> lista1;
    RecyclerView rvListagem;
    Conexao conexao;
    SQLiteDatabase db;
    Adaptador adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_data_view_window);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        conexao = new Conexao(this);

        db = conexao.getWritableDatabase();
        List<InfoPass> listaInfo = pegarTodasInfo();

        rvListagem = findViewById(R.id.rvListagem);
        rvListagem.setHasFixedSize(true);

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvListagem.setLayoutManager(layoutManager);

        RecyclerView.ItemDecoration itemDecoration = new DividerItemDecoration(this, DividerItemDecoration.VERTICAL);
        rvListagem.addItemDecoration(itemDecoration);

        adaptador = new Adaptador();
        rvListagem.setAdapter(adaptador);
        adaptador.atualizarListagemCompleta(lista1);


    }
    public List<InfoPass> pegarTodasInfo() {
        List<InfoPass> infoList = new ArrayList<>();
        Cursor cursor = db.rawQuery("SELECT plataforma, usuariodata, senhadata FROM passdata ORDER BY plataforma ASC", null);
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String plataformaCapt = cursor.getString(cursor.getColumnIndexOrThrow("plataforma"));
                String usuarioCapt = cursor.getString(cursor.getColumnIndexOrThrow("usuariodata"));
                String senhaCapt = cursor.getString(cursor.getColumnIndexOrThrow("senhadata"));
                infoList.add(new InfoPass(plataformaCapt,usuarioCapt,senhaCapt));

            } while (cursor.moveToNext());
            cursor.close();
        }

        return infoList;
    }

}