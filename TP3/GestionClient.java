package TP3;

// ============================================================
// GestionClient.java — Gère un client connecté au serveur TCP
// Reçoit les chaînes du client et les broadcast à tous
// ============================================================

import java.net.*;
import java.io.*;

class GestionClient implements Runnable {

    private Socket socket;
    private PrintStream out;

    public GestionClient(Socket socket, PrintStream out) {
        this.socket = socket;
        this.out = out;
    }

    @Override
    public void run() {
        try {
            // Flux de lecture depuis ce client
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            String ligne;

            // Lire les chaînes envoyées par ce client
            while ((ligne = reader.readLine()) != null) {
                System.out.println("Reçu : " + ligne);

                // Broadcaster la chaîne à tous les clients
                Serveur.broadcast(ligne);
            }

        } catch (IOException e) {
            System.out.println("Client déconnecté : "
                + socket.getInetAddress());

        } finally {
            // Retirer ce client de la liste quand il se déconnecte
            synchronized (Serveur.clients) {
                Serveur.clients.remove(out);
                System.out.println("Client retiré. Clients restants : "
                    + Serveur.clients.size());
            }

            // Fermer la socket du client
            try {
                socket.close();
            } catch (IOException e) {
                System.err.println("Erreur fermeture socket : "
                    + e.getMessage());
            }
        }
    }
}