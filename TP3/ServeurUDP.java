// ============================================================
// ServeurUDP.java — Serveur UDP (port 9876)
// Reçoit une chaîne du client et l'affiche
// Compilation : javac ServeurUDP.java
// Exécution   : java ServeurUDP
// ============================================================
package TP3;
import java.net.*;

public class ServeurUDP {
    public static void main(String[] args) throws Exception {

        // try-with-resources : ferme automatiquement le socket
        // même en cas d'exception (équivalent de finally { socket.close(); })
        try (DatagramSocket socket = new DatagramSocket(9876)) {

            System.out.println("Serveur UDP démarré sur le port 9876...");

            // Buffer de réception
            byte[] buffer = new byte[1024];

            // Boucle de réception en continu
            while (true) {

                // Préparer le paquet de réception
                DatagramPacket paquet = new DatagramPacket(buffer, buffer.length);

                // Attendre un paquet UDP (bloquant)
                socket.receive(paquet);

                // Extraire la chaîne reçue
                String message = new String(
                    paquet.getData(), 0, paquet.getLength()
                );

                // Afficher le message et l'adresse du client
                System.out.println("Reçu de "
                    + paquet.getAddress() + ":" + paquet.getPort()
                    + " → " + message);
            }
        }
    }
}