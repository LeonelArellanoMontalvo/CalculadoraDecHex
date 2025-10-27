package com.example.conversornumericoinforme;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class DecToHexActivity extends AppCompatActivity {

    // Declaración de variables
    private EditText etInput;
    private EditText etOutput;
    private Button btnConvert;
    private Button btnSwitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dec_to_hex);

        // 1. Enlace de Views (findViewById)
        etInput = findViewById(R.id.etInput);
        etOutput = findViewById(R.id.etOutput);
        btnConvert = findViewById(R.id.btnConvert);
        btnSwitch = findViewById(R.id.btnSwitch);

        // 2. Manejo de Eventos (Listeners)
        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertDecimalToHex();
            }
        });

        btnSwitch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switchToHexToDec();
            }
        });
    }

    /**
     * Realiza la conversión de un número decimal ingresado a su valor hexadecimal.
     */
    private void convertDecimalToHex() {
        String decimalString = etInput.getText().toString().trim();

        if (decimalString.isEmpty()) {
            Toast.makeText(this, "Por favor, introduce un número decimal.", Toast.LENGTH_SHORT).show();
            etOutput.setText("-");
            return;
        }

        try {
            long decimalValue = Long.parseLong(decimalString);
            String hexString = Long.toHexString(decimalValue).toUpperCase();

            // Usamos etOutput.setText() para mostrar el resultado
            etOutput.setText(hexString);
            etInput.setText("");
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Error: Entrada decimal inválida o fuera de rango.", Toast.LENGTH_LONG).show();
            etOutput.setText("ERROR");
        }
    }

    /**
     * Navega a la Activity de conversión Hexadecimal a Decimal.
     */
    private void switchToHexToDec() {
        Intent intent = new Intent(DecToHexActivity.this, HexToDecActivity.class);
        startActivity(intent);
        finish();
    }
}