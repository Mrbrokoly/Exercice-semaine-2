public class CompteCourrant {
    private String numero_compte;
    private float solde;

    public CompteCourrant(String numero_compte, float solde) {
        this.numero_compte = numero_compte;
        this.solde = solde;
    }

    public float getSolde() {
        return solde;
    }

    public void setSolde(float solde) {
        this.solde = solde;
    }

    public String getNumero_compte() {
        return numero_compte;
    }

    public void setNumero_compte(String numero_compte) {
        this.numero_compte = numero_compte;
    }


}





