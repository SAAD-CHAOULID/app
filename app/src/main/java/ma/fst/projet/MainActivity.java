package ma.fst.projet;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import ma.fst.projet.classes.Etudiant;
import ma.fst.projet.service.EtudiantService;

public class MainActivity extends AppCompatActivity {

    private EditText champNom;
    private EditText champPrenom;
    private Button boutonAjouter;

    private EditText champIdSaisi;
    private Button boutonRechercher;
    private Button boutonSupprimer;
    
    private TextView resNom;
    private TextView resPrenom;

    private EtudiantService gestionEtudiants;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        champNom = findViewById(R.id.champNom);
        champPrenom = findViewById(R.id.champPrenom);
        boutonAjouter = findViewById(R.id.boutonAjouter);

        champIdSaisi = findViewById(R.id.champIdSaisi);
        boutonRechercher = findViewById(R.id.boutonRechercher);
        boutonSupprimer = findViewById(R.id.boutonSupprimer);
        
        resNom = findViewById(R.id.resNom);
        resPrenom = findViewById(R.id.resPrenom);

        gestionEtudiants = new EtudiantService(this);

        try {
            if (gestionEtudiants.listerTout().isEmpty()) {
                gestionEtudiants.enregistrer(new Etudiant("CHAOULID", "Saad"));
                gestionEtudiants.enregistrer(new Etudiant("ANASI", "Mouad"));
                gestionEtudiants.enregistrer(new Etudiant("RAHIBI", "Widad"));
                gestionEtudiants.enregistrer(new Etudiant("EODKZZO", "Ekseo"));
                gestionEtudiants.enregistrer(new Etudiant("BOUTOU", "Nada"));
            }
        } catch (Exception e) {
            Log.e("MA_BASE", "Erreur init : " + e.getMessage());
        }

        boutonAjouter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String n = champNom.getText().toString().trim();
                String p = champPrenom.getText().toString().trim();

                if (n.isEmpty() || p.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Veuillez remplir le nom et le prénom", Toast.LENGTH_SHORT).show();
                    return;
                }

                Etudiant nouvelEleve = new Etudiant(n, p);
                gestionEtudiants.enregistrer(nouvelEleve);

                champNom.setText("");
                champPrenom.setText("");

                afficherLogs();
                Toast.makeText(MainActivity.this, "Élève enregistré !", Toast.LENGTH_SHORT).show();
            }
        });

        boutonRechercher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idTexte = champIdSaisi.getText().toString().trim();
                
                if (idTexte.isEmpty()) {
                    resNom.setText("Nom : ---");
                    resPrenom.setText("Prénom : ---");
                    Toast.makeText(MainActivity.this, "Entrez un ID valide", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    int idCherche = Integer.parseInt(idTexte);
                    Etudiant trouve = gestionEtudiants.chercherParId(idCherche);

                    if (trouve != null) {
                        resNom.setText("Nom : " + trouve.getNom());
                        resPrenom.setText("Prénom : " + trouve.getPrenom());
                    } else {
                        resNom.setText("Nom : ---");
                        resPrenom.setText("Prénom : ---");
                        Toast.makeText(MainActivity.this, "Aucun élève trouvé", Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Format ID invalide", Toast.LENGTH_SHORT).show();
                }
            }
        });

        boutonSupprimer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idTexte = champIdSaisi.getText().toString().trim();

                if (idTexte.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Saisir un ID d'abord", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    int idASupprimer = Integer.parseInt(idTexte);
                    Etudiant cible = gestionEtudiants.chercherParId(idASupprimer);

                    if (cible != null) {
                        gestionEtudiants.retirer(cible);
                        resNom.setText("Nom : ---");
                        resPrenom.setText("Prénom : ---");
                        champIdSaisi.setText("");
                        Toast.makeText(MainActivity.this, "Élève supprimé", Toast.LENGTH_SHORT).show();
                        afficherLogs();
                    } else {
                        Toast.makeText(MainActivity.this, "Élève introuvable", Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Format ID invalide", Toast.LENGTH_SHORT).show();
                }
            }
        });

        afficherLogs();
    }

    private void afficherLogs() {
        try {
            List<Etudiant> liste = gestionEtudiants.listerTout();
            Log.d("MA_BASE", "--- Liste Actuelle ---");
            for (Etudiant e : liste) {
                Log.d("MA_BASE", "ID " + e.getId() + " : " + e.getNom() + " " + e.getPrenom());
            }
        } catch (Exception e) {
            Log.e("MA_BASE", "Erreur logs : " + e.getMessage());
        }
    }
}