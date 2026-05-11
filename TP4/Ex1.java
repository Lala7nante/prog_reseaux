// ============================================================
// Ex1.java — Affiche l'adresse IP de la machine locale
// Puis lit un nom de machine au clavier et affiche son IP
// Arrêt à la lecture de "stop"
// Compilation : javac TP4/Ex1.java
// Exécution   : java TP4.Ex1
// ============================================================

package TP4;

import java.net.*;
import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {

        try {
            // Afficher l'adresse IP de la machine locale
            // InetAddress.getLocalHost() retourne l'adresse de la machine
            InetAddress localhost = InetAddress.getLocalHost();
            System.out.println("Adresse de cette machine : "
                + localhost.getHostName()
                + " / " + localhost.getHostAddress());

        } catch (UnknownHostException e) {
            System.err.println("Erreur adresse locale : " + e.getMessage());
        }

        // Lire des noms de machines au clavier
        Scanner scanner = new Scanner(System.in);
        System.out.println("Tapez un nom de machine ('stop' pour quitter):");

        while (true) {
            String nom = scanner.nextLine();

            // Arrêt si "stop"
            if (nom.equals("stop")) {
                System.out.println("Arrêt.");
                break;
            }

            try {
                // Résoudre le nom en adresse IP
                // getByName() fait la résolution DNS
                InetAddress adresse = InetAddress.getByName(nom);
                System.out.println(nom + " → " + adresse.getHostAddress());

            } catch (UnknownHostException e) {
                System.out.println("Machine inconnue : " + nom);
            }
        }

        scanner.close();
    }
}