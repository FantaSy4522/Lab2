import java.util.Date;

public class Ticket {
    private int ticketID;
    private String title;
    private String description;
    private String status;
    private String priority;
    private Date creationDate;
    private Date updateDate;

    public Ticket(int ticketID, String title, String description, String priority) {
        this.ticketID = ticketID;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = "OUVERT";
        this.creationDate = new Date();
        this.updateDate = new Date();
    }

    public void assignTo(User user) {
        this.status = "ASSIGNÉ";
        System.out.println("Ticket " + title + " assigné à " + user.toString());
    }

    public void updateStatus(String status) {
        this.status = status;
        this.updateDate = new Date();
        System.out.println("Ticket " + title + " mis à jour au statut: " + status);
    }

    public void addComment(String comment) {
        System.out.println("Commentaire ajouté au ticket " + title + ": " + comment);
    }

    // Getters et Setters utiles
    public String getTitle() {
        return title;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

   @Override
public String toString() {
    return "\n----- Ticket -----" +
           "\nID        : " + ticketID +
           "\nTitre     : " + title +
           "\nDescription: " + description +
           "\nStatut    : " + status +
           "\nPriorité  : " + priority +
           "\nCréé le   : " + creationDate +
           "\nMis à jour: " + updateDate +
           "\n------------------\n";
}

}
