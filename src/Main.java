import java.io.IOException;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestionnaireBudget gestionnaire = new GestionnaireBudget();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Budget Tracker Java ===");
        System.out.print("Revenu mensuel (EUR) : ");
        double revenu = lireDouble(scanner);

        System.out.print("Objectif d'epargne total (EUR) : ");
        double objectifEpargne = lireDouble(scanner);

        System.out.print("Epargne deja mise de cote (EUR) : ");
        double epargneActuelle = lireDouble(scanner);

        System.out.print("Epargne prevue ce mois-ci (EUR) : ");
        double epargneMois = lireDouble(scanner);

        System.out.print("Jours restants dans le mois : ");
        int joursRestants = (int) lireDouble(scanner);

        boolean continuer = true;
        while (continuer) {
            System.out.print("Mois (ex: 2026-12) ou 'fin' : ");
            String mois = scanner.nextLine().trim();
            if (mois.equalsIgnoreCase("fin")) {
                continuer = false;
                continue;
            }

            System.out.print("Categorie (ex: Alimentation, Transport) : ");
            String categorie = scanner.nextLine().trim();

            System.out.print("Libelle : ");
            String libelle = scanner.nextLine().trim();

            System.out.print("Montant (EUR) : ");
            double montant = lireDouble(scanner);

            try {
                gestionnaire.ajouterDepense(new Depense(mois, categorie, libelle, montant));
            } catch (IllegalArgumentException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }

        System.out.print("Mois a analyser (ex: 2026-12) : ");
        String moisAnalyse = scanner.nextLine().trim();

        double total = gestionnaire.totalMois(moisAnalyse);
        double resteJour = gestionnaire.resteAVivreJournalier(revenu, epargneMois, moisAnalyse, joursRestants);
        double pctEpargne = gestionnaire.pourcentageObjectifEpargne(epargneActuelle, objectifEpargne);

        System.out.printf("Total depenses (%s) : %.2f EUR%n", moisAnalyse, total);
        System.out.printf("Reste a vivre / jour : %.2f EUR%n", resteJour);
        System.out.printf("Progression objectif epargne : %.1f%%%n", pctEpargne);

        Map<String, Double> parCategorie = gestionnaire.totauxParCategorie(moisAnalyse);
        for (Map.Entry<String, Double> entry : parCategorie.entrySet()) {
            System.out.printf(" - %s : %.2f EUR%n", entry.getKey(), entry.getValue());
        }

        try {
            gestionnaire.exporterCsv("depenses.csv");
            System.out.println("Export CSV reussi : depenses.csv");
        } catch (IOException e) {
            System.out.println("Erreur export CSV : " + e.getMessage());
        }

        scanner.close();
    }

    private static double lireDouble(Scanner scanner) {
        while (true) {
            String ligne = scanner.nextLine().trim().replace(",", ".");
            try {
                return Double.parseDouble(ligne);
            } catch (NumberFormatException e) {
                System.out.print("Valeur invalide, reessaie : ");
            }
        }
    }
}
