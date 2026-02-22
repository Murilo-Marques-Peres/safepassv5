package com.example.safepassv5;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PasswordWIndow extends AppCompatActivity {
    Button btnConfirmar;
    EditText campoSenha;
    String senhaInicial;

    Conexao conexao = new Conexao(this);
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_password_window);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = conexao.getWritableDatabase();
        campoSenha = findViewById(R.id.editTextPassword);
        btnConfirmar = findViewById(R.id.buttonLogIn);

        btnConfirmar.setOnClickListener(v-> {

            String senhaCapt = campoSenha.getText().toString();

            String query = "SELECT senhainitial FROM passinitial";
            Cursor cursor = db.rawQuery(query, null);

            if(cursor != null && cursor.moveToFirst()){
                do{
                    senhaInicial = cursor.getString(cursor.getColumnIndexOrThrow("senhainitial"));

                }while(cursor.moveToNext());
            }
            if(senhaInicial != null && senhaInicial.equals(senhaCapt)) {
                Intent intent = new Intent(PasswordWIndow.this, DataViewWIndow.class);
                startActivity(intent);
            }else{
                campoSenha.setText("");
                Toast.makeText(PasswordWIndow.this, "Senha Errada, Tente Novamente!",Toast.LENGTH_LONG).show();
            }
        });
    }
}