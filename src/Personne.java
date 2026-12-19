public class Personne {
    private String nom;
    private int age;

    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }

    public boolean estMajeur() {
        return age >= 18;
    }

    public void afficherInfos() {
        System.out.println("Nom : " + nom + ", Age : " + age + " (" + (estMajeur() ? "Majeur" : "Mineur") + ")");
    }
}
