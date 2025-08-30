package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtCaja1, edtCaja2;
    TextView txtResultado;
    AppCompatButton btnCalcular;
    Spinner spinnerOperacion; 

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtCaja1 = findViewById(R.id.edtCaja1);
        edtCaja2 = findViewById(R.id.edtCaja2);
        txtResultado = findViewById(R.id.txtResultado);
        btnCalcular = findViewById(R.id.btnCalcular);
        spinnerOperacion = findViewById(R.id.spinnerOperacion);

        // Crea el array para las operaciones
        String[] operaciones = {"+", "-", "*", "/"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, operaciones);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinnerOperacion.setAdapter(adapter);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String val1 = edtCaja1.getText().toString();
                String val2 = edtCaja2.getText().toString();

                if (val1.isEmpty() || val2.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Por favor digita todos los campos.", Toast.LENGTH_LONG).show();
                } else {
                    try {

                        double num1 = Double.parseDouble(val1);
                        double num2 = Double.parseDouble(val2);
                        double resultado = 0;

                        // Obtiene la operación seleccionada del Spinner
                        String operacionSeleccionada = spinnerOperacion.getSelectedItem().toString();

                        // Realiza la operación según lo seleccionado
                        if (operacionSeleccionada.equals("+")) {
                            resultado = num1 + num2;
                        } else if (operacionSeleccionada.equals("-")) {
                            resultado = num1 - num2;
                        } else if (operacionSeleccionada.equals("*")) {
                            resultado = num1 * num2;
                        } else if (operacionSeleccionada.equals("/")) {
                            if (num2 != 0) {
                                resultado = num1 / num2;
                            } else {
                                Toast.makeText(MainActivity.this,
                                        "No se puede dividir entre cero ", Toast.LENGTH_LONG).show();
                                return;
                            }
                        }

                        // Mostrar el resultad0
                        if (resultado == (long) resultado) {
                            txtResultado.setText(String.valueOf((long) resultado));
                        } else {
                            txtResultado.setText(String.valueOf(resultado));
                        }

                    } catch (NumberFormatException e) {
                        Toast.makeText(MainActivity.this,
                                "Por favor ingresa números válidos.", Toast.LENGTH_LONG).show();
                    }
                }
            }
        });
    }
}