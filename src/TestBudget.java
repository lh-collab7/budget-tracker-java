import java.nio.file.Files;
import java.nio.file.Path;

public class TestBudget {
    public static void main(String[] args) throws Exception {
        GestionnaireBudget g = new GestionnaireBudget();
        g.ajouterDepense(new Depense("2026-12", "Alimentation", "Courses", 120.0));
        g.ajouterDepense(new Depense("2026-12", "Transport", "Navigo", 80.0));

        double total = g.totalMois("2026-12");
        if (Math.abs(total - 200.0) > 0.001) {
            throw new AssertionError("Total attendu 200.0, obtenu " + total);
        }

        double pct = g.pourcentageObjectifEpargne(500.0, 2000.0);
        if (Math.abs(pct - 25.0) > 0.001) {
            throw new AssertionError("Pourcentage attendu 25.0, obtenu " + pct);
        }

        Path csv = Path.of("test_depenses.csv");
        g.exporterCsv(csv.toString());
        if (!Files.exists(csv) || Files.size(csv) == 0) {
            throw new AssertionError("Export CSV non genere");
        }
        Files.deleteIfExists(csv);

        System.out.println("OK - tous les tests sont passes.");
    }
}
