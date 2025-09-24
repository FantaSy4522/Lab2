import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Création d'utilisateurs
        User user1 = new User(1, "Fanta", "fssavane@etu.uqac.ca", "Developer");
        User user2 = new User(2, "Ines", "ilyagoubi@etu.uqac.ca", "Developer");

        // Création d'un admin
        Admin admin = new Admin(1, "Fanta&Ines", "ilyagoubi&fssavane@etu.uqac.ca");

        // Création de tickets
        Ticket t1 = new Ticket(001, "problème de connexion", "Impossible de se connecter", "HAUTE");
        Ticket t2 = new Ticket(002, "Erreur affichage", "Page accueil mal alignée", "MOYENNE");

        // L'utilisateur crée et consulte un ticket
        user1.createTicket(t1);
        user1.viewTicket(t1);

        // Admin assigne le ticket
        admin.assignTicket(t1, user2);

        // L’utilisateur met à jour le ticket
        user2.updateTicket(t1);

        // Ajout de commentaire
        t1.addComment("Problème en cours de résolution.");

        // Changer statut
        t1.updateStatus("VALIDATION");
        t1.updateStatus("TERMINÉ");

        // Admin ferme un ticket
        admin.closeTicket(t2);

        // Voir tous les tickets
        List<Ticket> tickets = new ArrayList<>();
        tickets.add(t1);
        tickets.add(t2);
        admin.viewAllTickets(tickets);
    }
}
