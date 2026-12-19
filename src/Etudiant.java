public class Etudiant extends Personne {
    private String filiere;

    public Etudiant(String nom, int age, String filiere) {
        super(nom, age);
        this.filiere = filiere;
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

    public boolean changerFiliere(String nouvelleFiliere) {
        if (nouvelleFiliere != null && !nouvelleFiliere.trim().isEmpty()) {
            this.filiere = nouvelleFiliere.trim();
            return true;
        }
        return false;
    }

    public void afficherEtudiant() {
        afficherInfos();
        System.out.println("Filière : " + filiere);
    }
}
