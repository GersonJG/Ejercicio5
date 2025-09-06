package umg.edu.gt.ejercicio5;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "airportreg.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_USUARIOS = "usuarios";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NACIONALIDAD = "nacionalidad";
    public static final String COLUMN_NOMBRE = "nombre";
    public static final String COLUMN_EDAD = "edad";
    public static final String COLUMN_SEXO = "sexo";
    public static final String COLUMN_TIEMPO_PROCESAMIENTO = "tiempo_procesamiento";
    public static final String COLUMN_ACCESO_PERMITIDO = "acceso_permitido";
    public static final String COLUMN_TIMESTAMP = "timestamp";

    private static final String TABLE_CREATE =
            "CREATE TABLE " + TABLE_USUARIOS + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NACIONALIDAD + " TEXT NOT NULL, " +
                    COLUMN_NOMBRE + " TEXT NOT NULL, " +
                    COLUMN_EDAD + " INTEGER NOT NULL, " +
                    COLUMN_SEXO + " TEXT NOT NULL, " +
                    COLUMN_TIEMPO_PROCESAMIENTO + " INTEGER NOT NULL, " +
                    COLUMN_ACCESO_PERMITIDO + " INTEGER NOT NULL, " +
                    COLUMN_TIMESTAMP + " INTEGER NOT NULL);";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USUARIOS);
        onCreate(db);
    }
}

