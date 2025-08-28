import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;

        while (continuer) {
            int iterations = 0;

            // On demande le nombre d'itérations (1 à 10)
            while (true) {
                System.out.print("Entrez le nombre d'itérations (1 à 10) : ");
                if (scanner.hasNextInt()) {
                    iterations = scanner.nextInt();
                    if (iterations >= 1 && iterations <= 10) {
                        break;
                    } else {
                        System.out.println(" Valeur invalide. Entrez un entier entre 1 et 10.");
                    }
                } else {
                    System.out.println(" Entrée invalide. Veuillez entrer un entier.");
                    scanner.next(); // On vide l'entrée invalide
                }
            }

            // On lance le jeu
            GameOfLife game = new GameOfLife();
            for (int i = 0; i < iterations; i++) {
                game.printStats(i);
                game.nextGeneration();
            }

            // On demande si on recommence
            while (true) {
                System.out.print("Voulez-vous relancer une simulation ? (O/N) : ");
                String choix = scanner.next().toUpperCase();
                if (choix.equals("O")) {
                    break; // on recommence
                } else if (choix.equals("N")) {
                    continuer = false;
                    System.out.println("Fin du programme.");
                    break;
                } else {
                    System.out.println(" Réponse invalide. Tapez 'O' pour Oui ou 'N' pour Non.");
                }
            }
        }
        scanner.close();
    }
}
