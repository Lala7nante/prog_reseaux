// ============================================================
// ClientActif.java — Client TCP (port 1027)
// Lit une adresse au clavier et vérifie si la machine est active
// Compilation : javac TP4/ClientActif.java
// Exécution   : java TP4.ClientActif
// ============================================================

package TP4;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ClientActif {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez l'adresse de la machine à tester : ");
        String adresse = scanner.nextLine();

        // Vérifier si la machine est active
        verifierMachine(adresse);

        scanner.close();
    }

    // Méthode qui vérifie si une machine est active sur le port 1027
    static void verifierMachine(String adresse) {
        try {
            // Tentative de connexion TCP (timeout 2 secondes)
            Socket socket = new Socket();
            socket.connect(
                new InetSocketAddress(adresse, 1027), 2000
            );

            // Lire le message envoyé par le serveur
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            String message = reader.readLine();
            System.out.println(adresse + " ACTIVE → " + message);

            socket.close();

        } catch (IOException e) {
            // Connexion échouée = machine inactive
            System.out.println(adresse + " INACTIVE");
        }
    }
}