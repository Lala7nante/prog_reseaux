package TP4;

// ============================================================
// ServeurActif.java — Serveur TCP (port 1027)
// Attend une requête du client et envoie l'heure locale
// Compilation : javac TP4/ServeurActif.java
// Exécution   : java TP4.ServeurActif
// ============================================================

import java.net.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ServeurActif {
    public static void main(String[] args) throws IOException {

        try (ServerSocket serverSocket = new ServerSocket(1027)) {

            System.out.println("Serveur actif sur le port 1027...");

            while (true) {

                // Attendre une connexion client
                Socket socket = serverSocket.accept();
                System.out.println("Requête de : "
                    + socket.getInetAddress().getHostAddress());

                // Envoyer l'heure locale au client
                PrintStream out = new PrintStream(socket.getOutputStream());

                // Formater l'heure locale
                String heure = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
                );
                out.println("Machine active — Heure locale : " + heure);

                // Fermer la connexion après envoi
                socket.close();
            }
        }
    }
}