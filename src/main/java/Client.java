public class Client {
    private String id ;
    private String prenom;
    private String nom;
    private String adresse;
    private String email;

    public Client(String prenom, String nom, String id, String adresse, String email) {
        this.prenom = prenom;
        this.nom = nom;
        this.id = id;
        this.adresse = adresse;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
