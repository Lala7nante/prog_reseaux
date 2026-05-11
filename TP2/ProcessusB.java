package TP2;
// ============================================================
// ProcessusB.java — Serveur TCP (port 1027)
// Reçoit et affiche les chaînes envoyées par A
// Arrêt quand A envoie "stop"
// Compilation : javac ProcessusB.java
// Exécution   : java ProcessusB
// ============================================================

import java.net.*;
import java.io.*;

public class ProcessusB {
    public static void main(String[] args) {

        // Créer un ServerSocket sur le port 1027
        try (ServerSocket serverSocket = new ServerSocket(1027)) {

            System.out.println("B: en attente de connexion sur le port 1027...");

            // Accepter la connexion de A
            Socket socket = serverSocket.accept();
            System.out.println("B: connexion établie avec A");

            // Lire les chaînes envoyées par A
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            String ligne;

            // Lire en boucle jusqu'à recevoir "stop" ou fin de flux
            while ((ligne = reader.readLine()) != null) {

                // Afficher la chaîne reçue
                System.out.println("B reçoit : " + ligne);

                // Si A envoie "stop", B termine
                if (ligne.equals("stop")) {
                    System.out.println("B: réception de stop, fermeture.");
                    break;
                }
            }

            // Fermer la connexion
            socket.close();

        } catch (IOException e) {
            System.err.println("Erreur B : " + e.getMessage());
        }
    }
}