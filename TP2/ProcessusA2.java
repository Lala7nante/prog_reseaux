package TP2;
// ============================================================
// ProcessusA2.java — Client TCP
// Thread 1 : lit clavier et envoie à B
// Thread 2 : détecte si B ferme la connexion
// Compilation : javac ProcessusA2.java
// Exécution   : java ProcessusA2
// ============================================================

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ProcessusA2 {
    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("localhost", 1027);
        System.out.println("A: connecté à B");

        PrintStream out = new PrintStream(socket.getOutputStream());
        BufferedReader reader = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );

        // Thread 2 : surveille si B ferme la connexion
        Thread surveillant = new Thread(() -> {
            try {
                // Si B ferme, readLine() retourne null
                while (reader.readLine() != null) {}
                System.out.println("A: B a fermé la connexion. A se termine.");
                socket.close(); // fermer la socket de A aussi
            } catch (IOException e) {
                System.out.println("A: connexion interrompue par B.");
            }
        });

        surveillant.setDaemon(true); // s'arrête si le programme principal s'arrête
        surveillant.start();

        // Thread principal : lit clavier et envoie à B
        Scanner scanner = new Scanner(System.in);
        System.out.println("A: tapez des chaînes:");

        while (!socket.isClosed()) {
            if (System.in.available() > 0) {
                String ligne = scanner.nextLine();
                out.println(ligne);
            }
        }

        scanner.close();
        System.out.println("A: terminé.");
    }
}