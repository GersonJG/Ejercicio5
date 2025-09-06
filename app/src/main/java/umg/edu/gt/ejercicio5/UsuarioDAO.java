package umg.edu.gt.ejercicio5;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    private SQLiteDatabase database;
    private DatabaseHelper dbHelper;

    public UsuarioDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public void open() throws SQLException {
        database = dbHelper.getWritableDatabase();
    }

    public void close() {
        dbHelper.close();
    }

    public long insertarUsuario(Usuario usuario) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_NACIONALIDAD, usuario.getNacionalidad());
        values.put(DatabaseHelper.COLUMN_NOMBRE, usuario.getNombre());
        values.put(DatabaseHelper.COLUMN_EDAD, usuario.getEdad());
        values.put(DatabaseHelper.COLUMN_SEXO, usuario.getSexo());
        values.put(DatabaseHelper.COLUMN_TIEMPO_PROCESAMIENTO, usuario.getTiempoProcesamiento());
        values.put(DatabaseHelper.COLUMN_ACCESO_PERMITIDO, usuario.isAccesoPermitido() ? 1 : 0);
        values.put(DatabaseHelper.COLUMN_TIMESTAMP, usuario.getTimestamp());
        return database.insert(DatabaseHelper.TABLE_USUARIOS, null, values);
    }

    public int actualizarUsuario(Usuario usuario) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_NACIONALIDAD, usuario.getNacionalidad());
        values.put(DatabaseHelper.COLUMN_NOMBRE, usuario.getNombre());
        values.put(DatabaseHelper.COLUMN_EDAD, usuario.getEdad());
        values.put(DatabaseHelper.COLUMN_SEXO, usuario.getSexo());
        values.put(DatabaseHelper.COLUMN_TIEMPO_PROCESAMIENTO, usuario.getTiempoProcesamiento());
        values.put(DatabaseHelper.COLUMN_ACCESO_PERMITIDO, usuario.isAccesoPermitido() ? 1 : 0);
        values.put(DatabaseHelper.COLUMN_TIMESTAMP, usuario.getTimestamp());
        return database.update(DatabaseHelper.TABLE_USUARIOS, values, DatabaseHelper.COLUMN_ID + " = ?", new String[]{String.valueOf(usuario.getId())});
    }

    public void eliminarUsuario(int id) {
        database.delete(DatabaseHelper.TABLE_USUARIOS, DatabaseHelper.COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }

    public Usuario obtenerUsuario(int id) {
        Cursor cursor = database.query(DatabaseHelper.TABLE_USUARIOS, null, DatabaseHelper.COLUMN_ID + " = ?", new String[]{String.valueOf(id)}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            Usuario usuario = cursorToUsuario(cursor);
            cursor.close();
            return usuario;
        }
        return null;
    }

    public List<Usuario> obtenerTodosUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        Cursor cursor = database.query(DatabaseHelper.TABLE_USUARIOS, null, null, null, null, null, DatabaseHelper.COLUMN_TIMESTAMP + " DESC");
        if (cursor != null && cursor.moveToFirst()) {
            do {
                usuarios.add(cursorToUsuario(cursor));
            } while (cursor.moveToNext());
            cursor.close();
        }
        return usuarios;
    }

    private Usuario cursorToUsuario(Cursor cursor) {
        Usuario usuario = new Usuario();
        usuario.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID)));
        usuario.setNacionalidad(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_NACIONALIDAD)));
        usuario.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_NOMBRE)));
        usuario.setEdad(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_EDAD)));
        usuario.setSexo(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_SEXO)));
        usuario.setTiempoProcesamiento(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TIEMPO_PROCESAMIENTO)));
        usuario.setAccesoPermitido(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ACCESO_PERMITIDO)) == 1);
        usuario.setTimestamp(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TIMESTAMP)));
        return usuario;
    }
}

