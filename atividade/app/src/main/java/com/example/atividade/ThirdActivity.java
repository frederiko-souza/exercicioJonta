package com.example.atividade;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        String nome = getIntent().getStringExtra(MainActivity.EXTRA_NOME);
        if (nome == null) nome = "visitante";

        TextView textSaudacao = findViewById(R.id.textSaudacao);
        EditText editCor = findViewById(R.id.editCor);
        Button btnDevolver = findViewById(R.id.btnDevolverCor);

        textSaudacao.setText("Olá, " + nome + "! (Third)");

        // Se sair pelo Voltar, o resultado padrão é RESULT_CANCELED
        btnDevolver.setOnClickListener(v -> {
            String cor = editCor.getText().toString().trim();
            if (cor.isEmpty()) {
                editCor.setError("Digite uma cor");
                return;
            }
            Intent data = new Intent();
            data.putExtra(MainActivity.EXTRA_COR, cor);
            setResult(RESULT_OK, data);
            finish();
        });
    }
}
