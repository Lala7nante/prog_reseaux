// ============================================================
// ClientProxy.java — Client TCP (port 1026)
// Envoie une requête au serveur proxy local
// Le proxy interroge la machine distante et retransmet la réponse
// Compilation : javac TP4/ClientProxy.java
// Exécution   : java TP4.ClientProxy
// ============================================================

package TP4;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ClientProxy {
    public static void main(String[] args) {

        // Connexion au serveur proxy local sur le port 1026
        try (Socket socket = new Socket("localhost", 1026)) {

            PrintStream out = new PrintStream(socket.getOutputStream());
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            Scanner scanner = new Scanner(System.in);
            System.out.println("Tapez une adresse IP ('stop' pour quitter):");

            while (true) {
                String adresse = scanner.nextLine();

                if (adresse.equals("stop")) {
                    System.out.println("Arrêt du client proxy.");
                    break;
                }

                // Envoyer la requête au proxy (format: GET <adresse>)
                out.println("GET " + adresse);

                // Afficher la réponse du proxy
                String reponse = reader.readLine();
                System.out.println("Réponse : " + reponse);
            }

            scanner.close();

        } catch (IOException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
    }
}