public class Main {
    public static void main(String[] args) {
        Adherent a = new Adherent("Akazi", "Yassine", "yass@gmail.com", "0600000000", 22, 101);
        Auteur aut = new Auteur("Hugo", "Victor", "vhugo@mail.com", "0612345678", 65, 1);
        Livre l = new Livre(12345, "Les Misérables", aut);

        System.out.println("=== Adhérent ===");
        System.out.println(a);

        System.out.println("\n=== Livre ===");
        System.out.println(l);
    }
}