package umg.edu.gt.ejercicio5;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnalisisActivity extends AppCompatActivity {
    private UsuarioDAO usuarioDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analisis);

        TextView textAnalisis = findViewById(R.id.textAnalisis);
        usuarioDAO = new UsuarioDAO(this);
        usuarioDAO.open();
        List<Usuario> usuarios = usuarioDAO.obtenerTodosUsuarios();
        String analisis = generarAnalisis(usuarios);
        textAnalisis.setText(analisis);

        Button btnVolverMenu = findViewById(R.id.btnVolverMenu);
        btnVolverMenu.setOnClickListener(v -> finish());
    }

    private String generarAnalisis(List<Usuario> usuarios) {
        if (usuarios.isEmpty()) return "No hay datos para analizar.";
        StringBuilder sb = new StringBuilder();
        // Promedio de tiempos por nacionalidad
        Map<String, Long> sumaTiempos = new HashMap<>();
        Map<String, Integer> cuentaNac = new HashMap<>();
        for (Usuario u : usuarios) {
            sumaTiempos.put(u.getNacionalidad(), sumaTiempos.getOrDefault(u.getNacionalidad(), 0L) + u.getTiempoProcesamiento());
            cuentaNac.put(u.getNacionalidad(), cuentaNac.getOrDefault(u.getNacionalidad(), 0) + 1);
        }
        sb.append("Promedio de tiempo por nacionalidad:\n");
        for (String nac : sumaTiempos.keySet()) {
            long prom = sumaTiempos.get(nac) / cuentaNac.get(nac);
            sb.append("- ").append(nac).append(": ").append(prom).append(" ms\n");
        }
        // Correlación entre longitud de nombre y tiempo
        long sumaLong = 0, sumaTiempo = 0;
        for (Usuario u : usuarios) {
            sumaLong += u.getNombre().length();
            sumaTiempo += u.getTiempoProcesamiento();
        }
        double promLong = (double) sumaLong / usuarios.size();
        double promTiempo = (double) sumaTiempo / usuarios.size();
        sb.append("\nPromedio longitud de nombre: ").append(String.format("%.2f", promLong)).append("\n");
        sb.append("Promedio tiempo procesamiento: ").append(String.format("%.2f", promTiempo)).append(" ms\n");
        // Distribución por grupos de edad
        int menores = 0, adultos = 0, mayores = 0;
        for (Usuario u : usuarios) {
            if (u.getEdad() < 18) menores++;
            else if (u.getEdad() < 60) adultos++;
            else mayores++;
        }
        sb.append("\nDistribución por grupos de edad:\n");
        sb.append("- Menores de 18: ").append(menores).append("\n");
        sb.append("- Adultos (18-59): ").append(adultos).append("\n");
        sb.append("- Mayores de 60: ").append(mayores).append("\n");
        return sb.toString();
    }

    @Override
    protected void onDestroy() {
        usuarioDAO.close();
        super.onDestroy();
    }
}
