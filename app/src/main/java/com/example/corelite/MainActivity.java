package com.example.corelite;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtValor;
    Button btnAdicionar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtValor = findViewById(R.id.edtValor);
        btnAdicionar = findViewById(R.id.btnAdicionar);

        btnAdicionar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String valorTexto = edtValor.getText().toString().trim();

                // valida se está vazio
                if (valorTexto.isEmpty()) {
                    edtValor.setError("Digite um valor");
                    return;
                }

                try {
                    double valor = Double.parseDouble(valorTexto);

                    // valida se é maior que zero
                    if (valor <= 0) {
                        edtValor.setError("Digite um valor válido");
                        return;
                    }

                    Intent intent = new Intent(MainActivity.this, ResultadoActivity.class);
                    intent.putExtra("valor", valor);

                    startActivity(intent);

                } catch (NumberFormatException e) {
                    edtValor.setError("Valor inválido");
                }
            }
        });
    }
}