// ============================================================
// Serveur.java — Serveur TCP Chat (port 1027)
// - Accepte plusieurs clients simultanément (1 thread par client)
// - Reçoit une chaîne d'un client → la broadcast à TOUS les clients
// - Synchronisation via synchronized(clients)
// Compilation : javac Serveur.java
// Exécution   : java Serveur
// ============================================================
package TP3;

import java.net.*;
import java.io.*;
import java.util.*;

public class Serveur {

    // Liste partagée de tous les flux d'écriture vers les clients
    static ArrayList<PrintStream> clients = new ArrayList<>();

    public static void main(String[] args) throws IOException {

        // try-with-resources : ferme automatiquement le serverSocket
        // même en cas d'exception
        try (ServerSocket serverSocket = new ServerSocket(1027)) {

            System.out.println("Serveur démarré sur le port 1027...");

            // Boucle principale : accepter les connexions en continu
            while (true) {

                // Attendre un nouveau client
                Socket socket = serverSocket.accept();
                System.out.println("Nouveau client connecté : "
                    + socket.getInetAddress());

                // Créer un flux d'écriture vers ce client
                PrintStream out = new PrintStream(socket.getOutputStream());

                // Ajouter ce client à la liste (synchronized pour thread-safety)
                synchronized (clients) {
                    clients.add(out);
                }

                // Créer et lancer un thread dédié à ce client
                Thread t = new Thread(new GestionClient(socket, out));
                t.start();
            }
        }
    }

    // Envoyer une chaîne à TOUS les clients connectés
    static synchronized void broadcast(String message) {
        synchronized (clients) {
            for (PrintStream client : clients) {
                client.println(message);
            }
        }
    }
}