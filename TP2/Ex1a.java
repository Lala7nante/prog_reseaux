// ============================================================
// Ex1a.java
// Application qui lit des chaînes au clavier et les affiche
// Arrêt quand l'utilisateur tape "stop"
// Compilation : javac Ex1a.java
// Exécution   : java Ex1a
// ============================================================
package TP2; 
import java.util.Scanner;

public class Ex1a {
    public static void main(String[] args) {

        // Créer un Scanner pour lire depuis le clavier (System.in)
        Scanner scanner = new Scanner(System.in);

        String ligne;

        System.out.println("Tapez des chaînes (tapez 'stop' pour quitter):");

        // Lire en boucle jusqu'à ce que l'utilisateur tape "stop"
        while (true) {

            // Lire une ligne au clavier
            ligne = scanner.nextLine();

            // Condition d'arrêt : si la ligne est "stop", on quitte
            if (ligne.equals("stop")) {
                System.out.println("Arrêt de l'application.");
                break;
            }

            // Afficher la chaîne lue
            System.out.println("Vous avez saisi : " + ligne);
        }

        // Fermer le scanner
        scanner.close();
    }
}