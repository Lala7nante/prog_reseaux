// ============================================================
// MulticastSender.cpp
// Émetteur multicast UDP en C++
// Compilation (Linux/Mac) : g++ MulticastSender.cpp -o sender
// Exécution : ./sender <adresse_multicast> <port>
// Exemple   : ./sender 230.0.0.1 1234
// ============================================================

#include <iostream>
#include <cstring>        // pour memset(), strlen()
#include <sys/socket.h>   // pour socket(), sendto()
#include <arpa/inet.h>    // pour inet_addr(), htons()
#include <unistd.h>       // pour close()

int main(int argc, char* argv[]) {

    // --- Vérification des arguments ---
    if (argc != 3) {
        std::cerr << "Usage: " << argv[0]
                  << " <adresse_multicast> <port>" << std::endl;
        return 1;
    }

    // --- Récupération des paramètres ---
    const char* multicastAddr = argv[1];   // ex: 230.0.0.1
    int port = std::stoi(argv[2]);         // ex: 1234

    // --- Création du socket UDP ---
    // Équivalent de new MulticastSocket() en Java
    int sock = socket(AF_INET, SOCK_DGRAM, 0);
    if (sock < 0) {
        std::cerr << "Erreur: création du socket échouée" << std::endl;
        return 1;
    }

    // --- Réglage du TTL (Time To Live) ---
    // TTL = 1 : le paquet reste dans le LAN (même réseau local)
    // Équivalent du TTL par défaut de java.net (TTL=1)
    unsigned char ttl = 1;
    setsockopt(sock, IPPROTO_IP, IP_MULTICAST_TTL,
               (char*)&ttl, sizeof(ttl));

    // --- Configuration de l'adresse destination (groupe multicast) ---
    struct sockaddr_in groupAddr;
    memset(&groupAddr, 0, sizeof(groupAddr));
    groupAddr.sin_family      = AF_INET;
    groupAddr.sin_port        = htons(port);
    groupAddr.sin_addr.s_addr = inet_addr(multicastAddr);

    std::cout << "Begin typing (return to send, ctrl-C to quit):" << std::endl;

    // --- Boucle de lecture clavier + envoi ---
    // Équivalent du while((sendString = stdin.readLine()) != null) en Java
    std::string sendString;
    while (std::getline(std::cin, sendString)) {

        // Convertir la chaîne en tableau d'octets (comme getBytes() en Java)
        const char* sendBytes = sendString.c_str();
        int len = sendString.length();

        // --- Envoyer le paquet UDP vers le groupe multicast ---
        // Équivalent de ms.send(packet) en Java
        int bytesSent = sendto(sock, sendBytes, len, 0,
                               (struct sockaddr*)&groupAddr, sizeof(groupAddr));
        if (bytesSent < 0) {
            std::cerr << "Erreur: sendto échoué" << std::endl;
            break;
        }

        std::cout << "Envoyé: " << sendString << std::endl;
    }

    // --- Fermer le socket ---
    close(sock);
    return 0;
}