package com.example.conversornumericoinforme;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class HexToDecActivity extends AppCompatActivity {

    // Declaración de variables
    private EditText etInput2;
    private EditText etOutput2;

    private Button btnConvert2;
    private Button btnSwitch2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hex_to_dec);


        etInput2 = findViewById(R.id.etInput2);
        etOutput2 = findViewById(R.id.etOutput2);
        btnConvert2 = findViewById(R.id.btnConvert2);
        btnSwitch2 = findViewById(R.id.btnSwitch2);

        // 2. Manejo de Eventos (Listeners)

        // Botón CALCULAR
        btnConvert2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertHexToDecimal();
            }
        });

        // Botón de CAMBIO
        btnSwitch2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switchToDecToHex();
            }
        });
    }

    /**
     * Realiza la conversión de un número hexadecimal ingresado a su valor decimal.
     */
    private void convertHexToDecimal() {
        String hexString = etInput2.getText().toString().trim().toUpperCase();

        if (hexString.isEmpty()) {
            Toast.makeText(this, "Por favor, introduce un número hexadecimal.", Toast.LENGTH_SHORT).show();
            etOutput2.setText("-"); // Actualizamos el nuevo campo de salida
            return;
        }

        try {
            // Conversión nativa: String Hexadecimal (base 16) a Long
            long decimalValue = Long.parseLong(hexString, 16);

            // Usamos etOutput2.setText() para mostrar el resultado
            etOutput2.setText(String.valueOf(decimalValue));
            etInput2.setText("");
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Error: Entrada hexadecimal inválida.", Toast.LENGTH_LONG).show();
            etOutput2.setText("ERROR"); // Actualizamos el nuevo campo de salida con el error
        }
    }

    /**
     * Navega a la Activity de conversión Decimal a Hexadecimal.
     */
    private void switchToDecToHex() {
        Intent intent = new Intent(HexToDecActivity.this, DecToHexActivity.class);
        startActivity(intent);
        finish();
    }
}