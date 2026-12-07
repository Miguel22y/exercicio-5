package com.example.exercicio5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SegundaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segunda);

        TextView tvSaudacao = findViewById(R.id.tvSaudacao);
        Button btnVoltar = findViewById(R.id.btnVoltar);

        String nome = getIntent().getStringExtra("nome_usuario");
        if (nome == null || nome.trim().isEmpty()) {
            nome = "Visitante";
        }

        final String nomeFinal = nome;
        tvSaudacao.setText("Olá, " + nomeFinal + "!\nSeja bem-vindo(a) à Tela 2.");

        btnVoltar.setOnClickListener(v -> {
            Intent resultadoIntent = new Intent();
            resultadoIntent.putExtra("resposta", "Sucesso: " + nomeFinal + " visualizou a Tela 2.");
            setResult(RESULT_OK, resultadoIntent);
            finish();
        });
    }
}