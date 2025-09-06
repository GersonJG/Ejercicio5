package umg.edu.gt.ejercicio5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultadosActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultados);

        TextView textResultado = findViewById(R.id.textResultado);
        Button btnVolver = findViewById(R.id.btnVolver);

        // Obtener datos del intent
        Intent intent = getIntent();
        String resultado = intent.getStringExtra("resultado");
        if (resultado != null) {
            textResultado.setText(resultado);
        } else {
            textResultado.setText("No hay resultado para mostrar.");
        }

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ResultadosActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}

