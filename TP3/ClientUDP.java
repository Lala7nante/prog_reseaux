// ============================================================
// ClientUDP.java — Client UDP (port 9876)
// Lit une chaîne au clavier et l'envoie au serveur UDP
// Compilation : javac ClientUDP.java
// Exécution   : java ClientUDP
// ============================================================
package TP3;
import java.net.*;
import java.util.Scanner;

public class ClientUDP {
    public static void main(String[] args) throws Exception {

        // Créer un DatagramSocket (port aléatoire côté client)
        // UDP : pas de Socket(), pas de connexion
        DatagramSocket socket = new DatagramSocket();

        // Adresse du serveur
        InetAddress adresseServeur = InetAddress.getByName("localhost");
        int port = 9876;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Tapez des chaînes à envoyer ('stop' pour quitter):");

        while (true) {
            // Lire une chaîne au clavier
            String message = scanner.nextLine();

            // Convertir en tableau d'octets
            byte[] buffer = message.getBytes();

            // Créer et envoyer le paquet UDP
            DatagramPacket paquet = new DatagramPacket(
                buffer, buffer.length, adresseServeur, port
            );
            socket.send(paquet);

            // Arrêt si "stop"
            if (message.equals("stop")) {
                System.out.println("Client UDP arrêté.");
                break;
            }
        }

        socket.close();
        scanner.close();
    }
}