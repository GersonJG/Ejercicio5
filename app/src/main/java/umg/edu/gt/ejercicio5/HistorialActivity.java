package umg.edu.gt.ejercicio5;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import umg.edu.gt.ejercicio5.UsuarioAdapter;

public class HistorialActivity extends AppCompatActivity {
    private RecyclerView recyclerHistorial;
    private UsuarioDAO usuarioDAO;
    private UsuarioAdapter usuarioAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historial);

        recyclerHistorial = findViewById(R.id.recyclerHistorial);
        recyclerHistorial.setLayoutManager(new LinearLayoutManager(this));

        usuarioDAO = new UsuarioDAO(this);
        usuarioDAO.open();
        List<Usuario> usuarios = usuarioDAO.obtenerTodosUsuarios();
        usuarioAdapter = new UsuarioAdapter(usuarios);
        recyclerHistorial.setAdapter(usuarioAdapter);

        Button btnVolverMenu = findViewById(R.id.btnVolverMenu);
        btnVolverMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        usuarioAdapter.setOnUsuarioLongClickListener((usuario, position) -> {
            new androidx.appcompat.app.AlertDialog.Builder(HistorialActivity.this)
                .setTitle("Eliminar registro")
                .setMessage("¿Deseas eliminar este registro de " + usuario.getNombre() + "?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    usuarioDAO.eliminarUsuario(usuario.getId());
                    usuarioAdapter.eliminarUsuario(position);
                })
                .setNegativeButton("Cancelar", null)
                .show();
        });
    }

    @Override
    protected void onDestroy() {
        usuarioDAO.close();
        super.onDestroy();
    }
}
