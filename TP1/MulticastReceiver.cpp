// ============================================================
// MulticastReceiver.cpp
// Récepteur multicast UDP en C++
// Compilation (Linux/Mac) : g++ MulticastReceiver.cpp -o receiver
// Exécution : ./receiver <adresse_multicast> <port>
// Exemple   : ./receiver 230.0.0.1 1234
// ============================================================

#include <iostream>
#include <cstring>        // pour memset()
#include <sys/socket.h>   // pour socket(), bind(), recvfrom()
#include <arpa/inet.h>    // pour inet_addr(), htons()
#include <unistd.h>       // pour close()

int main(int argc, char* argv[]) {

    // --- Vérification des arguments ---
    if (argc != 3) {
        std::cerr << "Usage: " << argv[0]
                  << " <adresse_multicast> <port>" << std::endl;
        return 1;
    }

    // --- Récupération des paramètres (adresse multicast classe D + port) ---
    const char* multicastAddr = argv[1];       // ex: 230.0.0.1
    int port = std::stoi(argv[2]);             // ex: 1234

    // --- Création du socket UDP ---
    // AF_INET    = IPv4
    // SOCK_DGRAM = UDP (comme DatagramSocket en Java)
    int sock = socket(AF_INET, SOCK_DGRAM, 0);
    if (sock < 0) {
        std::cerr << "Erreur: création du socket échouée" << std::endl;
        return 1;
    }

    // --- Option SO_REUSEADDR ---
    // Permet à plusieurs processus d'écouter sur le même port
    // (équivalent de ms.setReuseAddress(true) en Java)
    int reuse = 1;
    setsockopt(sock, SOL_SOCKET, SO_REUSEADDR,
               (char*)&reuse, sizeof(reuse));

    // --- Configuration de l'adresse d'écoute ---
    struct sockaddr_in localAddr;
    memset(&localAddr, 0, sizeof(localAddr));
    localAddr.sin_family      = AF_INET;
    localAddr.sin_port        = htons(port);     // port en network byte order
    localAddr.sin_addr.s_addr = INADDR_ANY;      // écoute sur toutes les interfaces

    // --- Bind : attacher le socket au port ---
    if (bind(sock, (struct sockaddr*)&localAddr, sizeof(localAddr)) < 0) {
        std::cerr << "Erreur: bind échoué" << std::endl;
        close(sock);
        return 1;
    }

    // --- Rejoindre le groupe multicast ---
    // Équivalent de ms.joinGroup(ia) en Java
    struct ip_mreq group;
    group.imr_multiaddr.s_addr = inet_addr(multicastAddr); // adresse du groupe
    group.imr_interface.s_addr = INADDR_ANY;               // interface locale

    if (setsockopt(sock, IPPROTO_IP, IP_ADD_MEMBERSHIP,
                   (char*)&group, sizeof(group)) < 0) {
        std::cerr << "Erreur: joinGroup échoué" << std::endl;
        close(sock);
        return 1;
    }

    std::cout << "Joined multicast group: " << multicastAddr << std::endl;

    // --- Boucle de réception des paquets ---
    // Équivalent du while(!done) { ms.receive(dp); } en Java
    char buffer[1024];
    struct sockaddr_in senderAddr;
    socklen_t senderLen = sizeof(senderAddr);

    while (true) {
        memset(buffer, 0, sizeof(buffer));

        // Recevoir un paquet UDP
        int bytesReceived = recvfrom(sock, buffer, sizeof(buffer), 0,
                                     (struct sockaddr*)&senderAddr, &senderLen);
        if (bytesReceived < 0) {
            std::cerr << "Erreur: recvfrom échoué" << std::endl;
            break;
        }

        // Afficher les infos du paquet reçu
        std::cout << "Received " << bytesReceived
                  << " bytes from " << inet_ntoa(senderAddr.sin_addr)
                  << ": " << buffer << std::endl;
    }

    // --- Quitter le groupe multicast ---
    // Équivalent de ms.leaveGroup(ia) en Java
    setsockopt(sock, IPPROTO_IP, IP_DROP_MEMBERSHIP,
               (char*)&group, sizeof(group));

    // --- Fermer le socket ---
    close(sock);
    return 0;
}