// ============================================================
// Client.java — Client TCP Chat (port 1027)
// - Lit une chaîne au clavier et l'envoie au serveur
// - Attend et affiche les chaînes broadcastées par le serveur
// - 2 threads : un pour envoyer, un pour recevoir
// Compilation : javac Client.java
// Exécution   : java Client
// ============================================================
package TP3;
import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {

        // Connexion au serveur sur localhost port 1027
        try (Socket socket = new Socket("localhost", 1027)) {

            System.out.println("Connecté au serveur.");

            // Flux d'envoi vers le serveur
            PrintStream out = new PrintStream(socket.getOutputStream());

            // Flux de réception depuis le serveur
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            // --- Thread récepteur : affiche les messages broadcastés ---
            Thread recepteur = new Thread(() -> {
                try {
                    String ligne;
                    // Lire et afficher les messages reçus du serveur
                    while ((ligne = reader.readLine()) != null) {
                        System.out.println(">> " + ligne);
                    }
                } catch (IOException e) {
                    System.out.println("Déconnecté du serveur.");
                }
            });

            // Lancer le thread récepteur en arrière-plan
            recepteur.setDaemon(true);
            recepteur.start();

            // --- Thread principal : lit clavier et envoie au serveur ---
            Scanner scanner = new Scanner(System.in);
            System.out.println("Tapez vos messages ('stop' pour quitter):");

            while (true) {
                String ligne = scanner.nextLine();

                // Envoyer la chaîne au serveur
                out.println(ligne);

                // Arrêt si l'utilisateur tape "stop"
                if (ligne.equals("stop")) {
                    System.out.println("Déconnexion...");
                    break;
                }
            }

            scanner.close();

        } catch (IOException e) {
            System.err.println("Erreur Client : " + e.getMessage());
        }
    }
}