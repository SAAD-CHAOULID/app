package ma.fst.projet.service;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

import ma.fst.projet.classes.Etudiant;
import ma.fst.projet.util.MySQLiteHelper;

public class EtudiantService {

    private final MySQLiteHelper dbHelper;

    public EtudiantService(Context ctx) {
        this.dbHelper = new MySQLiteHelper(ctx);
    }

    public void enregistrer(Etudiant obj) {
        SQLiteDatabase sqlBase = this.dbHelper.getWritableDatabase();
        ContentValues val = new ContentValues();
        val.put("nom", obj.getNom());
        val.put("prenom", obj.getPrenom());

        sqlBase.insert("etudiant", null, val);
        sqlBase.close();
    }

    public void mettreAJour(Etudiant obj) {
        SQLiteDatabase sqlBase = this.dbHelper.getWritableDatabase();
        ContentValues val = new ContentValues();
        val.put("nom", obj.getNom());
        val.put("prenom", obj.getPrenom());

        sqlBase.update("etudiant", val, "id = ?", new String[]{String.valueOf(obj.getId())});
        sqlBase.close();
    }

    public Etudiant chercherParId(int identifiant) {
        SQLiteDatabase sqlBase = this.dbHelper.getReadableDatabase();
        Cursor cur = sqlBase.query("etudiant", new String[]{"id", "nom", "prenom"}, 
                "id = ?", new String[]{String.valueOf(identifiant)}, null, null, null);

        if (cur != null && cur.moveToFirst()) {
            Etudiant res = new Etudiant();
            res.setId(cur.getInt(0));
            res.setNom(cur.getString(1));
            res.setPrenom(cur.getString(2));
            cur.close();
            sqlBase.close();
            return res;
        }
        
        if (cur != null) cur.close();
        sqlBase.close();
        return null;
    }

    public void retirer(Etudiant obj) {
        SQLiteDatabase sqlBase = this.dbHelper.getWritableDatabase();
        sqlBase.delete("etudiant", "id = ?", new String[]{String.valueOf(obj.getId())});
        sqlBase.close();
    }

    public List<Etudiant> listerTout() {
        List<Etudiant> listResult = new ArrayList<>();
        SQLiteDatabase sqlBase = this.dbHelper.getReadableDatabase();
        Cursor cur = sqlBase.rawQuery("SELECT * FROM etudiant", null);

        if (cur.moveToFirst()) {
            do {
                Etudiant etd = new Etudiant();
                etd.setId(cur.getInt(0));
                etd.setNom(cur.getString(1));
                etd.setPrenom(cur.getString(2));
                listResult.add(etd);
            } while (cur.moveToNext());
        }

        cur.close();
        sqlBase.close();
        return listResult;
    }
}