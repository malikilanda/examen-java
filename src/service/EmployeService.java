package service;

import model.Employe;
import repository.EmployeRepository;

/**
 * Classe EmployeService - Couche Service (service)
 * Contient toute la logique métier de l'application.
 * Fait le lien entre la couche présentation et la couche dépôt.
 */
public class EmployeService {

    // ==================== ATTRIBUT ====================

    private EmployeRepository repository;  // Dépendance vers la couche dépôt

    // ==================== CONSTRUCTEUR ====================

    /**
     * Initialise le service avec un repository
     */
    public EmployeService() {
        this.repository = new EmployeRepository();
    }

    // ==================== MÉTHODES ====================

    /**
     * Valide les données puis enregistre un nouvel employé.
     * Applique les règles métier avant d'appeler le repository.
     *
     * @param matricule   Identifiant unique
     * @param nom         Nom de l'employé
     * @param prenom      Prénom de l'employé
     * @param departement Département de rattachement
     * @param salaireBrut Salaire brut mensuel
     */
    public void inscrireEmploye(String matricule, String nom, String prenom,
                                String departement, double salaireBrut) {

        // --- Règle 1 : Le matricule ne doit pas être vide ---
        if (matricule == null || matricule.trim().isEmpty()) {
            System.out.println("ERREUR : Le matricule ne peut pas être vide.");
            return;
        }

        // --- Règle 2 : Le matricule ne doit pas déjà exister ---
        if (repository.rechercherParMatricule(matricule) != null) {
            System.out.println("ERREUR : Un employé avec le matricule " + matricule + " existe déjà.");
            return;
        }

        // --- Règle 3 : Le nom ne doit pas être vide ---
        if (nom == null || nom.trim().isEmpty()) {
            System.out.println("ERREUR : Le nom ne peut pas être vide.");
            return;
        }

        // --- Règle 4 : Le prénom ne doit pas être vide ---
        if (prenom == null || prenom.trim().isEmpty()) {
            System.out.println("ERREUR : Le prénom ne peut pas être vide.");
            return;
        }

        // --- Règle 5 : Le salaire brut doit être strictement supérieur à 0 ---
        if (salaireBrut <= 0) {
            System.out.println("ERREUR : Le salaire brut doit être strictement supérieur à 0.");
            return;
        }

        // Toutes les validations sont passées → création et enregistrement
        Employe nouvelEmploye = new Employe(matricule.trim(), nom.trim(),
                                            prenom.trim(), departement, salaireBrut);
        repository.ajouter(nouvelEmploye);
        System.out.println("✓ Employé enregistré avec succès.");
    }

    /**
     * Affiche la liste complète de tous les employés enregistrés.
     */
    public void afficherTousLesEmployes() {
        Employe[] liste = repository.listerTous();

        if (liste.length == 0) {
            System.out.println("Aucun employé enregistré pour le moment.");
            return;
        }

        System.out.println("=== Liste des employés (" + liste.length + ") ===");
        for (Employe emp : liste) {
            emp.afficher();
        }
    }

    /**
     * Recherche un employé par matricule et affiche sa fiche,
     * ou un message d'erreur si non trouvé.
     *
     * @param matricule Le matricule à rechercher
     */
    public void rechercherEtAfficher(String matricule) {
        Employe emp = repository.rechercherParMatricule(matricule);

        if (emp == null) {
            System.out.println("ERREUR : Aucun employé trouvé avec le matricule : " + matricule);
        } else {
            emp.afficher();
        }
    }

    /**
     * Affiche les statistiques globales :
     * - Nombre total d'employés
     * - Salaire brut moyen
     * - Salaire net moyen
     */
    public void afficherStatistiques() {
        Employe[] liste = repository.listerTous();
        int total = liste.length;

        if (total == 0) {
            System.out.println("Aucun employé enregistré. Statistiques indisponibles.");
            return;
        }

        double totalBrut = 0;
        double totalNet  = 0;

        for (Employe emp : liste) {
            totalBrut += emp.getSalaireBrut();
            totalNet  += emp.calculerSalaireNet();
        }

        double moyenneBrut = totalBrut / total;
        double moyenneNet  = totalNet  / total;

        System.out.println("===== STATISTIQUES =====");
        System.out.printf("Nombre d'employés   : %d%n",      total);
        System.out.printf("Salaire brut moyen  : %.0f F%n",  moyenneBrut);
        System.out.printf("Salaire net moyen   : %.0f F%n",  moyenneNet);
        System.out.println("========================");
    }
}
