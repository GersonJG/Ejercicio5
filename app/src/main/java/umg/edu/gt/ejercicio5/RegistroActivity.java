package umg.edu.gt.ejercicio5;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class RegistroActivity extends AppCompatActivity {
    private EditText editNacionalidad, editNombre, editEdad;
    private Spinner spinnerSexo;
    private Button btnRegistrar;
    private UsuarioDAO usuarioDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        editNacionalidad = findViewById(R.id.editNacionalidad);
        editNombre = findViewById(R.id.editNombre);
        editEdad = findViewById(R.id.editEdad);
        spinnerSexo = findViewById(R.id.spinnerSexo);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        usuarioDAO = new UsuarioDAO(this);
        usuarioDAO.open();

        // Configurar Spinner de sexo
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.sexo_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSexo.setAdapter(adapter);

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registrarUsuario();
            }
        });

        Button btnVolverMenu = findViewById(R.id.btnVolverMenu);
        btnVolverMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void registrarUsuario() {
        String nacionalidad = editNacionalidad.getText().toString().trim();
        String nombre = editNombre.getText().toString().trim();
        String edadStr = editEdad.getText().toString().trim();
        String sexo = spinnerSexo.getSelectedItem().toString();

        // Validaciones
        if (nacionalidad.isEmpty()) {
            Toast.makeText(this, "La nacionalidad es obligatoria", Toast.LENGTH_SHORT).show();
            return;
        }
        if (nombre.isEmpty()) {
            Toast.makeText(this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show();
            return;
        }
        if (edadStr.isEmpty()) {
            Toast.makeText(this, "La edad es obligatoria", Toast.LENGTH_SHORT).show();
            return;
        }
        int edad;
        try {
            edad = Integer.parseInt(edadStr);
            if (edad <= 0) {
                Toast.makeText(this, "La edad debe ser un número positivo", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Edad inválida", Toast.LENGTH_SHORT).show();
            return;
        }

        // Simulación de procesamiento
        long tiempoInicio = System.currentTimeMillis();
        long tiempoProcesamiento = simularTiempoProcesamiento();
        boolean accesoPermitido = simularAccesoPermitido();
        long timestamp = System.currentTimeMillis();

        // Guardar usuario
        Usuario usuario = new Usuario();
        usuario.setNacionalidad(nacionalidad);
        usuario.setNombre(nombre);
        usuario.setEdad(edad);
        usuario.setSexo(sexo);
        usuario.setTiempoProcesamiento(tiempoProcesamiento);
        usuario.setAccesoPermitido(accesoPermitido);
        usuario.setTimestamp(timestamp);

        long id = usuarioDAO.insertarUsuario(usuario);
        if (id > 0) {
            String mensaje = accesoPermitido ? "Acceso permitido. Registro exitoso." : "Acceso denegado. Registro guardado.";
            Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
            limpiarCampos();
        } else {
            Toast.makeText(this, "Error al registrar usuario", Toast.LENGTH_SHORT).show();
        }
    }

    private long simularTiempoProcesamiento() {
        Random random = new Random();
        // Simular entre 100 y 5000 ms
        return 100 + random.nextInt(4901);
    }

    private boolean simularAccesoPermitido() {
        Random random = new Random();
        // 95% permitido, 5% denegado
        return random.nextInt(100) < 95;
    }

    private void limpiarCampos() {
        editNacionalidad.setText("");
        editNombre.setText("");
        editEdad.setText("");
        spinnerSexo.setSelection(0);
    }

    @Override
    protected void onDestroy() {
        usuarioDAO.close();
        super.onDestroy();
    }
}
