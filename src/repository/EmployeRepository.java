package repository;

import model.Employe;

/**
 * Classe EmployeRepository - Couche Dépôt (repository)
 * Responsable du stockage et de la récupération des données des employés.
 * Simule une base de données PostgreSQL via un tableau en mémoire.
 * Aucune logique métier dans cette couche.
 */
public class EmployeRepository {

    // ==================== ATTRIBUTS ====================

    private static final int CAPACITE_MAX = 10;  // Taille maximale du tableau
    private Employe[] employes;                   // Tableau de stockage
    private int nombreEmployes;                   // Compteur d'employés enregistrés

    // ==================== CONSTRUCTEUR ====================

    /**
     * Initialise le dépôt avec un tableau vide
     */
    public EmployeRepository() {
        this.employes       = new Employe[CAPACITE_MAX];
        this.nombreEmployes = 0;
    }

    // ==================== MÉTHODES ====================

    /**
     * Ajoute un employé au tableau de stockage
     * @param e L'employé à ajouter
     */
    public void ajouter(Employe e) {
        if (nombreEmployes >= CAPACITE_MAX) {
            System.out.println("ERREUR : Le dépôt est plein. Impossible d'ajouter un nouvel employé.");
            return;
        }
        employes[nombreEmployes] = e;
        nombreEmployes++;
    }

    /**
     * Retourne tous les employés enregistrés (tableau sans cases vides)
     * @return tableau d'employés
     */
    public Employe[] listerTous() {
        Employe[] liste = new Employe[nombreEmployes];
        for (int i = 0; i < nombreEmployes; i++) {
            liste[i] = employes[i];
        }
        return liste;
    }

    /**
     * Recherche un employé par son matricule
     * @param matricule Le matricule à rechercher
     * @return l'employé trouvé, ou null si non trouvé
     */
    public Employe rechercherParMatricule(String matricule) {
        for (int i = 0; i < nombreEmployes; i++) {
            if (employes[i].getMatricule().equalsIgnoreCase(matricule)) {
                return employes[i];
            }
        }
        return null;
    }

    /**
     * Retourne le nombre total d'employés enregistrés
     * @return nombre d'employés
     */
    public int compter() {
        return nombreEmployes;
    }
}
