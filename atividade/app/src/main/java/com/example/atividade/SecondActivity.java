package com.example.atividade;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        String nome = getIntent().getStringExtra(MainActivity.EXTRA_NOME);
        if (nome == null) nome = "visitante";

        TextView textSaudacao = findViewById(R.id.textSaudacao);
        EditText editCidade = findViewById(R.id.editCidade);
        Button btnEnviar = findViewById(R.id.btnEnviarCidade);

        textSaudacao.setText("Olá, " + nome + "! (Second)");

        btnEnviar.setOnClickListener(v -> {
            String cidade = editCidade.getText().toString().trim();
            if (cidade.isEmpty()) {
                editCidade.setError("Digite uma cidade");
                return;
            }
            // Reabre a Home sem setResult/finish: CLEAR_TOP + SINGLE_TOP
            // reaproveita a Home existente e entrega o Intent em onNewIntent.
            Intent i = new Intent(this, MainActivity.class);
            i.putExtra(MainActivity.EXTRA_CIDADE, cidade);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(i);
        });
    }
}
