package TP4;

// ============================================================
// ServeurPeriodique.java — Serveur TCP (port 1027)
// Envoie l'heure toutes les 3 secondes au client
// Gère plusieurs clients simultanément (1 thread par client)
// Arrêt à l'initiative du client
// Compilation : javac TP4/ServeurPeriodique.java
// Exécution   : java TP4.ServeurPeriodique
// ============================================================

import java.net.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ServeurPeriodique {
    public static void main(String[] args) throws IOException {

        try (ServerSocket serverSocket = new ServerSocket(1027)) {
            System.out.println("Serveur périodique démarré...");

            while (true) {
                // Accepter un client
                Socket socket = serverSocket.accept();
                System.out.println("Client connecté : "
                    + socket.getInetAddress().getHostAddress());

                // Lancer un thread par client
                new Thread(() -> gererClient(socket)).start();
            }
        }
    }

    // Gère un client connecté : envoie l'heure toutes les 3 secondes
    static void gererClient(Socket socket) {
        try {
            PrintStream out = new PrintStream(socket.getOutputStream());

            // Envoyer l'heure toutes les 3 secondes
            while (!socket.isClosed()) {
                String heure = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
                );
                out.println("Heure serveur : " + heure);

                // Vérifier si le client est encore connecté
                if (out.checkError()) {
                    System.out.println("Client déconnecté.");
                    break;
                }

                // Attendre 3 secondes avant le prochain envoi
                Thread.sleep(3000);
            }

        } catch (IOException e) {
            System.out.println("Erreur client : " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("Thread interrompu.");
        } finally {
            // Fermer la socket du client dans tous les cas
            try {
                socket.close();
            } catch (IOException e) {
                System.err.println("Erreur fermeture : " + e.getMessage());
            }
        }
    }
}