package TP2;
// ============================================================
// ProcessusA.java — Client TCP (port 1027)
// Lit des chaînes au clavier et les envoie à B
// Arrêt quand l'utilisateur tape "stop"
// Compilation : javac ProcessusA.java
// Exécution   : java ProcessusA
// ============================================================

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ProcessusA {
    public static void main(String[] args) {

        // Connexion à B sur localhost (même machine) port 1027
        try (Socket socket = new Socket("localhost", 1027)) {

            System.out.println("A: connecté à B");

            // Flux d'écriture vers B (PrintStream pour envoyer des chaînes)
            PrintStream out = new PrintStream(socket.getOutputStream());

            // Scanner pour lire au clavier
            Scanner scanner = new Scanner(System.in);
            String ligne;

            System.out.println("A: tapez des chaînes ('stop' pour quitter):");

            while (true) {
                // Lire une ligne au clavier
                ligne = scanner.nextLine();

                // Envoyer la chaîne à B
                out.println(ligne);

                // Si l'utilisateur tape "stop", A termine
                if (ligne.equals("stop")) {
                    System.out.println("A: envoi de stop, fermeture.");
                    break;
                }
            }

            scanner.close();

        } catch (IOException e) {
            System.err.println("Erreur A : " + e.getMessage());
        }
    }
}