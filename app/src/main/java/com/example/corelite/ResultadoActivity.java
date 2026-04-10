package com.example.corelite;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;

public class ResultadoActivity extends AppCompatActivity {

    TextView txtResultado;
    Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado);

        txtResultado = findViewById(R.id.txtResultado);
        btnVoltar = findViewById(R.id.btnVoltar);

        // pega valor enviado da outra tela
        double valor = getIntent().getDoubleExtra("valor", 0);

        // pegar total salvo
        SharedPreferences prefs = getSharedPreferences("core", MODE_PRIVATE);
        double totalAtual = Double.longBitsToDouble(
                prefs.getLong("total", Double.doubleToLongBits(0))
        );

        // soma novo valor
        double novoTotal = totalAtual + valor;

        // salva novo total
        SharedPreferences.Editor editor = prefs.edit();
        editor.putLong("total", Double.doubleToLongBits(novoTotal));
        editor.apply();

        // mostra na tela
        txtResultado.setText(
                "Gasto: " + String.format("R$ %.2f", valor) +
                        "\nTotal: " + String.format("R$ %.2f", novoTotal)
        );

        // botão voltar
        btnVoltar.setOnClickListener(v -> finish());

        Button btnZerar = findViewById(R.id.btnZerar);

        btnZerar.setOnClickListener(v -> {
            prefs.edit().putLong("total", Double.doubleToLongBits(0)).apply();

            txtResultado.setText("Total zerado");
        });
    }
}