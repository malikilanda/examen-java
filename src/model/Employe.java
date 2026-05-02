package model;

/**
 * Classe Employe - Couche Modèle (model)
 * Représente un employé de l'entreprise avec ses informations et calculs de salaire.
 */
public class Employe {

    // ==================== ATTRIBUTS PRIVÉS ====================

    private String matricule;      // Identifiant unique de l'employé
    private String nom;            // Nom de l'employé
    private String prenom;         // Prénom de l'employé
    private String departement;    // Département de rattachement
    private double salaireBrut;    // Salaire brut mensuel

    // Taux des charges sociales
    private static final double TAUX_CHARGES = 0.22;

    // ==================== CONSTRUCTEUR ====================

    /**
     * Constructeur avec tous les paramètres
     * @param matricule   Identifiant unique
     * @param nom         Nom de l'employé
     * @param prenom      Prénom de l'employé
     * @param departement Département de rattachement
     * @param salaireBrut Salaire brut mensuel
     */
    public Employe(String matricule, String nom, String prenom,
                   String departement, double salaireBrut) {
        this.matricule   = matricule;
        this.nom         = nom;
        this.prenom      = prenom;
        this.departement = departement;
        this.salaireBrut = salaireBrut;
    }

    // ==================== GETTERS ====================

    public String getMatricule()   { return matricule; }
    public String getNom()         { return nom; }
    public String getPrenom()      { return prenom; }
    public String getDepartement() { return departement; }
    public double getSalaireBrut() { return salaireBrut; }

    // ==================== MÉTHODES ====================

    /**
     * Calcule le salaire net après déduction des charges sociales (22 %)
     * @return salaire net
     */
    public double calculerSalaireNet() {
        return salaireBrut * (1 - TAUX_CHARGES);
    }

    /**
     * Affiche la fiche complète de l'employé de manière formatée
     */
    public void afficher() {
        double charges    = salaireBrut * TAUX_CHARGES;
        double salaireNet = calculerSalaireNet();

        System.out.println("===== FICHE EMPLOYÉ =====");
        System.out.printf("Matricule   : %s%n", matricule);
        System.out.printf("Nom         : %s%n", nom);
        System.out.printf("Prénom      : %s%n", prenom);
        System.out.printf("Département : %s%n", departement);
        System.out.printf("Salaire brut : %.0f F%n", salaireBrut);
        System.out.printf("Charges (22%%): %.0f F%n", charges);
        System.out.printf("Salaire net  : %.0f F%n", salaireNet);
        System.out.println("=========================");
    }
}
