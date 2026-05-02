package presentation;

import service.EmployeService;
import java.util.Scanner;

/**
 * Classe Main - Couche Présentation (presentation)
 * Point d'entrée du programme. Seule couche qui interagit avec l'utilisateur.
 * Délègue toutes les opérations à EmployeService — aucune logique métier ici.
 */
public class Main {

    public static void main(String[] args) {

        EmployeService service = new EmployeService();
        Scanner scanner        = new Scanner(System.in);
        int choix              = 0;

        // Boucle principale du menu (continue jusqu'au choix 5)
        do {
            afficherMenu();

            try {
                choix = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("ERREUR : Veuillez saisir un nombre valide.");
                continue;
            }

            switch (choix) {
                case 1:
                    ajouterEmploye(service, scanner);
                    break;

                case 2:
                    service.afficherTousLesEmployes();
                    break;

                case 3:
                    rechercherEmploye(service, scanner);
                    break;

                case 4:
                    service.afficherStatistiques();
                    break;

                case 5:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("ERREUR : Choix invalide. Veuillez choisir entre 1 et 5.");
                    break;
            }

        } while (choix != 5);

        scanner.close();
    }

    // ==================== MÉTHODES PRIVÉES ====================

    /**
     * Affiche le menu principal
     */
    private static void afficherMenu() {
        System.out.println();
        System.out.println("====== GESTION DES EMPLOYÉS ======");
        System.out.println("1. Ajouter un employé");
        System.out.println("2. Afficher tous les employés");
        System.out.println("3. Rechercher un employé par matricule");
        System.out.println("4. Afficher les statistiques");
        System.out.println("5. Quitter");
        System.out.println("==================================");
        System.out.print("Votre choix : ");
    }

    /**
     * Saisie des informations d'un nouvel employé et délégation au service
     */
    private static void ajouterEmploye(EmployeService service, Scanner scanner) {
        System.out.println("=== Ajout d'un employé ===");

        System.out.print("Matricule    : ");
        String matricule = scanner.nextLine().trim();

        System.out.print("Nom          : ");
        String nom = scanner.nextLine().trim();

        System.out.print("Prénom       : ");
        String prenom = scanner.nextLine().trim();

        System.out.print("Département  : ");
        String departement = scanner.nextLine().trim();

        double salaireBrut = 0;
        System.out.print("Salaire brut : ");
        try {
            salaireBrut = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("ERREUR : Salaire invalide. Veuillez saisir un nombre.");
            return;
        }

        // Délégation au service — aucune logique métier dans Main
        service.inscrireEmploye(matricule, nom, prenom, departement, salaireBrut);
    }

    /**
     * Saisie du matricule et délégation de la recherche au service
     */
    private static void rechercherEmploye(EmployeService service, Scanner scanner) {
        System.out.println("=== Recherche ===");
        System.out.print("Matricule à rechercher : ");
        String matricule = scanner.nextLine().trim();

        // Délégation au service
        service.rechercherEtAfficher(matricule);
    }
}
