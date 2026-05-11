package TP2;
// ============================================================
// ProcessusB2.java — Serveur TCP
// B lit "stop" au clavier → arrête la communication
// Utilise 2 threads : un pour recevoir, un pour lire clavier
// Compilation : javac ProcessusB2.java
// Exécution   : java ProcessusB2
// ============================================================

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ProcessusB2 {
    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = new ServerSocket(1027);
        System.out.println("B: en attente de connexion...");

        Socket socket = serverSocket.accept();
        System.out.println("B: connecté à A");

        BufferedReader reader = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );

        // Thread 1 : affiche les chaînes reçues de A
        Thread recepteur = new Thread(() -> {
            try {
                String ligne;
                while ((ligne = reader.readLine()) != null) {
                    System.out.println("B reçoit : " + ligne);
                }
            } catch (IOException e) {
                System.out.println("B: connexion fermée.");
            }
        });

        recepteur.start();

        // Thread principal : B lit "stop" au clavier
        Scanner scanner = new Scanner(System.in);
        System.out.println("B: tapez 'stop' pour arrêter:");

        while (true) {
            String cmd = scanner.nextLine();
            if (cmd.equals("stop")) {
                System.out.println("B: arrêt initié par B.");
                break;
            }
        }

        // Fermer la socket → A détectera la fermeture
        socket.close();
        serverSocket.close();
        scanner.close();
    }
}