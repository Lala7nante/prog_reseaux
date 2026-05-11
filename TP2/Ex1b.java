// ============================================================
// Ex1b.java
// Lit deux noms de fichiers au clavier (in et out)
// Copie le contenu du fichier "in" dans le fichier "out"
// Utilise PrintStream pour l'écriture
// Compilation : javac Ex1b.java
// Exécution   : java Ex1b
// ============================================================
package TP2;
import java.util.Scanner;
import java.io.*;

public class Ex1b {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Lire le nom du fichier source
        System.out.print("Nom du fichier source (in) : ");
        String nomIn = scanner.nextLine();

        // Lire le nom du fichier destination
        System.out.print("Nom du fichier destination (out) : ");
        String nomOut = scanner.nextLine();

        try {
            // Ouvrir le fichier source en lecture
            BufferedReader reader = new BufferedReader(new FileReader(nomIn));

            // Ouvrir le fichier destination en écriture avec PrintStream
            PrintStream writer = new PrintStream(new File(nomOut));

            String ligne;

            // Lire ligne par ligne et écrire dans le fichier out
            while ((ligne = reader.readLine()) != null) {
                writer.println(ligne); // écrire la ligne dans out
            }

            // Fermer les flux
            reader.close();
            writer.close();

            System.out.println("Copie terminée : " + nomIn + " → " + nomOut);

        } catch (FileNotFoundException e) {
            System.err.println("Fichier introuvable : " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erreur de lecture/écriture : " + e.getMessage());
        }

        scanner.close();
    }
}