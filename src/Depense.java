public class Depense {
    private String mois;
    private String categorie;
    private String libelle;
    private double montant;

    public Depense(String mois, String categorie, String libelle, double montant) {
        this.mois = mois;
        this.categorie = categorie;
        this.libelle = libelle;
        this.montant = montant;
    }

    public String getMois() {
        return mois;
    }

    public String getCategorie() {
        return categorie;
    }

    public String getLibelle() {
        return libelle;
    }

    public double getMontant() {
        return montant;
    }
}
