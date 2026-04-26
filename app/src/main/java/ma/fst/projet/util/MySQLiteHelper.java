package ma.fst.projet.util;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class MySQLiteHelper extends SQLiteOpenHelper {

    private static final String FICHIER_BD = "scolarite.db";
    private static final int VERSION = 1;

    private static final String REQUETE_TABLE = 
            "CREATE TABLE etudiant (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "nom TEXT, " +
            "prenom TEXT)";

    public MySQLiteHelper(Context contexte) {
        super(contexte, FICHIER_BD, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(REQUETE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS etudiant");
        onCreate(db);
    }
}