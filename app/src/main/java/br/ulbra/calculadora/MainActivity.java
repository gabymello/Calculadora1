package br.ulbra.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TextView txtresult;
    EditText edtVal1, edtVal2;
    Button btnSomar;
    Button btnMultiplicar;
    Button btnDiminuir;
    Button btnDividir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        edtVal1 = findViewById(R.id.edtVal1);
        edtVal2 = findViewById(R.id.edtVal2);
        btnSomar = findViewById(R.id.btnSomar);
        btnDividir = findViewById(R.id.btnDividir);
        btnDiminuir = findViewById(R.id.btnDiminuir);
        btnMultiplicar = findViewById(R.id.btnMultiplicar);
        txtresult = findViewById(R.id.txtResultado);

        btnSomar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double val1, val2, res;
                val1 = Double.parseDouble(edtVal1.getText().toString());
                val2 = Double.parseDouble(edtVal2.getText().toString());
                res = val1 + val2;
                txtresult.setText("A soma é: " + res);

            }
        });

        btnDividir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double val1, val2, res;
                val1 = Double.parseDouble(edtVal1.getText().toString());
                val2 = Double.parseDouble(edtVal2.getText().toString());
                res = val1 / val2;
                txtresult.setText("A divisão é: " + res);


            }
        });

        btnDiminuir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double val1, val2, res;
                val1 = Double.parseDouble(edtVal1.getText().toString());
                val2 = Double.parseDouble(edtVal2.getText().toString());
                res = val1 - val2;
                txtresult.setText("A soma é: " + res);

            }
        });

        btnMultiplicar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double val1, val2, res;
                val1 = Double.parseDouble(edtVal1.getText().toString());
                val2 = Double.parseDouble(edtVal2.getText().toString());
                res = val1 * val2;
                txtresult.setText("A soma é: " + res);

            }
        });
    }
}



