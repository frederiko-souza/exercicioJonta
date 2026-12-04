package com.example.atividade;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_NOME = "nome";
    public static final String EXTRA_CIDADE = "cidade";
    public static final String EXTRA_COR = "cor";

    private static final String STATE_CIDADE = "state_cidade";
    private static final String STATE_COR = "state_cor";

    private EditText editNome;
    private TextView textCidade;
    private TextView textCor;

    // Launcher declarado como campo da classe
    private final ActivityResultLauncher<Intent> thirdLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK
                                && result.getData() != null
                                && result.getData().getStringExtra(EXTRA_COR) != null) {
                            textCor.setText("Cor favorita: "
                                    + result.getData().getStringExtra(EXTRA_COR));
                        } else {
                            // RESULT_CANCELED (botão Voltar) ou retorno sem dados
                            textCor.setText("Nenhuma cor escolhida");
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editNome = findViewById(R.id.editNome);
        textCidade = findViewById(R.id.textCidade);
        textCor = findViewById(R.id.textCor);
        Button btnSecond = findViewById(R.id.btnSecond);
        Button btnThird = findViewById(R.id.btnThird);

        if (savedInstanceState != null) {
            textCidade.setText(savedInstanceState.getString(STATE_CIDADE, textCidade.getText().toString()));
            textCor.setText(savedInstanceState.getString(STATE_COR, textCor.getText().toString()));
        } else {
            tratarIntent(getIntent());
        }

        btnSecond.setOnClickListener(v -> {
            String nome = lerNome();
            if (nome == null) return;
            Intent i = new Intent(this, SecondActivity.class);
            i.putExtra(EXTRA_NOME, nome);
            startActivity(i);
        });

        btnThird.setOnClickListener(v -> {
            String nome = lerNome();
            if (nome == null) return;
            Intent i = new Intent(this, ThirdActivity.class);
            i.putExtra(EXTRA_NOME, nome);
            thirdLauncher.launch(i);
        });
    }

    // Chamado quando a Second reabre a Home (singleTop + CLEAR_TOP)
    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        tratarIntent(intent);
    }

    private void tratarIntent(Intent intent) {
        if (intent == null) return;
        String cidade = intent.getStringExtra(EXTRA_CIDADE);
        if (cidade != null) {
            textCidade.setText("Cidade: " + cidade);
            intent.removeExtra(EXTRA_CIDADE); // evita reaplicar em recriações
        }
    }

    private String lerNome() {
        String nome = editNome.getText().toString().trim();
        if (nome.isEmpty()) {
            editNome.setError("Digite seu nome");
            return null;
        }
        return nome;
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(STATE_CIDADE, textCidade.getText().toString());
        outState.putString(STATE_COR, textCor.getText().toString());
    }
}
