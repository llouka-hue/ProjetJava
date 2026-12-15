public class Main {
    public static void main(String[] args) {
        Personne p1 = new Personne("Alex", 20);
        Personne p2 = new Personne("Sam", 16);

        p1.afficherInfos();
        p2.afficherInfos();

        p2.setAge(18);
        System.out.println("Après anniversaire :");
        p2.afficherInfos();

        Etudiant e1 = new Etudiant("Léa", 19, "Informatique");
        e1.afficherEtudiant();

        if (e1.changerFiliere("Mathématiques")) {
            System.out.println("Après changement de filière :");
            e1.afficherEtudiant();
        }
    }
}
