public class TestVehicule {
    public static void main(String[] args) {
        Voiture v = new Voiture("Mercedes", 350000, "C220", 2022);
        Moto m = new Moto("Yamaha", 95000, "R6", 120);
        Avion a = new Avion("Boeing 737", 45000000, "Royal Air Maroc", 850);

        v.emettreSon();
        v.afficherInformations();

        System.out.println();

        m.emettreSon();
        m.afficherInformations();

        System.out.println();

        a.emettreSon();
        a.afficherInformations();
    }
}