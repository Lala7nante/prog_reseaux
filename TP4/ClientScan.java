// ============================================================
// ClientScan.java — Client TCP scan réseau
// L'utilisateur donne une adresse de base (ex: 192.168.1.1)
// Le client teste 25 machines depuis cette adresse
// Compilation : javac TP4/ClientScan.java
// Exécution   : java TP4.ClientScan
// ============================================================

package TP4;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ClientScan {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Entrez l'adresse de base (ex: 192.168.1.1) : ");
        String adresseBase = scanner.nextLine();

        // Extraire le préfixe réseau (ex: "192.168.1.")
        // et le dernier octet (ex: 1)
        int dernierPoint = adresseBase.lastIndexOf(".");
        String prefixe = adresseBase.substring(0, dernierPoint + 1);
        int debut = Integer.parseInt(
            adresseBase.substring(dernierPoint + 1)
        );

        System.out.println("Scan de " + prefixe + debut
            + " à " + prefixe + (debut + 24) + "...\n");

        // Tester 25 machines depuis l'adresse de base
        for (int i = debut; i < debut + 25; i++) {
            String adresse = prefixe + i;

            // Créer un thread par machine pour aller plus vite
            final String adr = adresse;
            new Thread(() -> verifierMachine(adr)).start();
        }

        scanner.close();
    }

    // Méthode qui vérifie si une machine est active
    static void verifierMachine(String adresse) {
        try {
            Socket socket = new Socket();
            socket.connect(
                new InetSocketAddress(adresse, 1027), 2000
            );

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            String message = reader.readLine();
            System.out.println(adresse + " ACTIVE → " + message);

            socket.close();

        } catch (IOException e) {
            System.out.println(adresse + " INACTIVE");
        }
    }
}