// ============================================================
// ClientPeriodique.java — Client TCP (port 1027)
// Reçoit et affiche les messages périodiques du serveur
// Tape "stop" pour arrêter la communication
// Compilation : javac TP4/ClientPeriodique.java
// Exécution   : java TP4.ClientPeriodique
// ============================================================

package TP4;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ClientPeriodique {

    static volatile boolean termine = false;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Adresse du serveur : ");
        String adresse = scanner.nextLine();

        try (Socket socket = new Socket(adresse, 1027)) {
            System.out.println("Connecté. Tapez 'stop' pour arrêter.");

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            // Thread récepteur : affiche les messages du serveur
            Thread recepteur = new Thread(() -> {
                try {
                    String ligne;
                    while (!termine && (ligne = reader.readLine()) != null) {
                        System.out.println(ligne);
                    }
                } catch (IOException e) {
                    if (!termine)
                        System.out.println("Connexion fermée.");
                }
            });
            recepteur.setDaemon(true);
            recepteur.start();

            // Thread principal : attend "stop" au clavier
            while (true) {
                String cmd = scanner.nextLine();
                if (cmd.equals("stop")) {
                    termine = true;
                    System.out.println("Arrêt du client.");
                    break;
                }
            }

        } catch (IOException e) {
            System.err.println("Erreur : " + e.getMessage());
        }

        scanner.close();
    }
}