package umg.edu.gt.ejercicio5;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.UsuarioViewHolder> {
    private List<Usuario> usuarios;

    public UsuarioAdapter(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public interface OnUsuarioLongClickListener {
        void onUsuarioLongClick(Usuario usuario, int position);
    }

    private OnUsuarioLongClickListener longClickListener;

    public void setOnUsuarioLongClickListener(OnUsuarioLongClickListener listener) {
        this.longClickListener = listener;
    }

    public void eliminarUsuario(int position) {
        usuarios.remove(position);
        notifyItemRemoved(position);
    }

    @NonNull
    @Override
    public UsuarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
        return new UsuarioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UsuarioViewHolder holder, int position) {
        Usuario usuario = usuarios.get(position);
        String linea1 = usuario.getNombre() + " (" + usuario.getNacionalidad() + ")";
        String linea2 = "Edad: " + usuario.getEdad() + ", Sexo: " + usuario.getSexo() + ", Acceso: " + (usuario.isAccesoPermitido() ? "Permitido" : "Denegado") + ", Tiempo: " + usuario.getTiempoProcesamiento() + " ms";
        holder.text1.setText(linea1);
        holder.text2.setText(linea2);
        holder.itemView.setOnLongClickListener(v -> {
            if (longClickListener != null) {
                longClickListener.onUsuarioLongClick(usuario, position);
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return usuarios.size();
    }

    public static class UsuarioViewHolder extends RecyclerView.ViewHolder {
        TextView text1, text2;
        public UsuarioViewHolder(@NonNull View itemView) {
            super(itemView);
            text1 = itemView.findViewById(android.R.id.text1);
            text2 = itemView.findViewById(android.R.id.text2);
        }
    }
}
