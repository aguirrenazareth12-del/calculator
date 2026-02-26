package com.example.calculadora;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText etn1, etn2;
    Button btnsuma, btnresta, btndivi, btnmulti;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etn1 = findViewById(R.id.etNumero1);
        etn2 = findViewById(R.id.etNumero2);

        btnsuma = findViewById(R.id.btnSuma);
        btnresta = findViewById(R.id.btnResta);
        btndivi = findViewById(R.id.btnDivision);
        btnmulti = findViewById(R.id.btnMultiplicacion);

        btnsuma.setOnClickListener(v -> calcular("suma"));
        btnresta.setOnClickListener(v -> calcular("resta"));
        btndivi.setOnClickListener(v -> calcular("division"));
        btnmulti.setOnClickListener(v -> calcular("multiplicacion"));

    }
        private void calcular(String operacion){

                String n1 = etn1.getText().toString();
                String n2 = etn2.getText().toString();

                if (n1.isEmpty() || n2.isEmpty()) {
                    Toast.makeText(this, "Ingrese ambos números", Toast.LENGTH_SHORT).show();
                    return;
                }

                double numero1 = Double.parseDouble(n1);
                double numero2 = Double.parseDouble(n2);

                operacioneeees op = new operacioneeees(numero1, numero2);

                double resultado = 0;

                try {
                    switch (operacion) {
                        case "suma":
                            resultado = op.sumar();
                            break;
                        case "resta":
                            resultado = op.restar();
                            break;
                        case "division":
                            resultado = op.dividir();
                            break;
                        case "multiplicacion":
                            resultado = op.multiplicar();
                            break;
                    }

                    Intent intent = new Intent(MainActivity.this, resultadoactivity.class);
                    intent.putExtra("resultado", resultado);
                    startActivity(intent);

                } catch (ArithmeticException e) {
                    Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
                }


        }
    }
