package com.example.conversormonedasapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etCantidad;
    Spinner spinnerMonedas;
    Button btnConvertir, btnLimpiar;

    String[] opciones = {"Dólar a Euro", "Dólar a Peso", "Peso a Dólar", "Euro a Yen"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCantidad = findViewById(R.id.etCantidad);
        spinnerMonedas = findViewById(R.id.spinnerMonedas);
        btnConvertir = findViewById(R.id.btnConvertir);
        btnLimpiar = findViewById(R.id.btnLimpiar);


        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, opciones);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMonedas.setAdapter(adapter);


        btnConvertir.setOnClickListener(v -> {
            String cantidadStr = etCantidad.getText().toString().trim();
            if (cantidadStr.isEmpty()) {
                Toast.makeText(this, "Ingrese un valor", Toast.LENGTH_SHORT).show();
                return;
            }

            double cantidad;
            try {
                cantidad = Double.parseDouble(cantidadStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "El valor ingresado no es valido", Toast.LENGTH_SHORT).show();
                return;
            }

            String seleccion = spinnerMonedas.getSelectedItem().toString();
            double resultado = 0;

            switch (seleccion) {
                case "Dolar a Euro":
                    resultado = cantidad * 0.92;
                    break;
                case "Dolar a Peso":
                    resultado = cantidad * 4000;
                    break;
                case "Peso a Dolar":
                    resultado = cantidad / 4000;
                    break;
                case "Euro a Yen":
                    resultado = cantidad * 157.5;
                    break;
            }

            Toast.makeText(this, "Resultado: " + resultado, Toast.LENGTH_LONG).show();
        });


        btnLimpiar.setOnClickListener(v -> {
            etCantidad.setText("");
            spinnerMonedas.setSelection(0);
            Toast.makeText(this, "Formulario reiniciado", Toast.LENGTH_SHORT).show();
        });
    }
}
