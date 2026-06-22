package com.example.econolearn_v2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class tela_login extends AppCompatActivity {

    EditText edtNome;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_login);

        edtNome = findViewById(R.id.edtNome);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String nome = edtNome.getText().toString();

            Intent intent =
                    new Intent(tela_login.this,
                            tela_menu.class);

            intent.putExtra("nome_usuario", nome);

            startActivity(intent);

        });

    }
}