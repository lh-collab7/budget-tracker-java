import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestionnaireBudget {
    private final List<Depense> depenses = new ArrayList<>();

    public void ajouterDepense(Depense depense) {
        if (depense == null || depense.getMontant() < 0) {
            throw new IllegalArgumentException("Montant de depense invalide.");
        }
        depenses.add(depense);
    }

    public double totalMois(String mois) {
        double total = 0.0;
        for (Depense d : depenses) {
            if (d.getMois().equalsIgnoreCase(mois)) {
                total += d.getMontant();
            }
        }
        return total;
    }

    public Map<String, Double> totauxParCategorie(String mois) {
        Map<String, Double> totaux = new HashMap<>();
        for (Depense d : depenses) {
            if (d.getMois().equalsIgnoreCase(mois)) {
                String cat = d.getCategorie();
                totaux.put(cat, totaux.getOrDefault(cat, 0.0) + d.getMontant());
            }
        }
        return totaux;
    }

    public double resteAVivreJournalier(double revenuMensuel, double epargneCible, String mois, int joursRestants) {
        if (joursRestants <= 0) {
            return 0.0;
        }
        double disponible = revenuMensuel - epargneCible - totalMois(mois);
        return disponible / joursRestants;
    }

    public double pourcentageObjectifEpargne(double epargneActuelle, double objectifEpargne) {
        if (objectifEpargne <= 0) {
            return 0.0;
        }
        return (epargneActuelle / objectifEpargne) * 100.0;
    }

    public void exporterCsv(String cheminFichier) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(cheminFichier))) {
            writer.println("mois,categorie,libelle,montant");
            for (Depense d : depenses) {
                writer.printf("%s,%s,%s,%.2f%n",
                        d.getMois(),
                        d.getCategorie(),
                        d.getLibelle().replace(",", " "),
                        d.getMontant());
            }
        }
    }
}
