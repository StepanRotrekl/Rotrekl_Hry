import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Hra {
    private String nazev;
    private double cena;

    public Hra(String nazev, double cena) {
        this.nazev = nazev;
        this.cena = cena;
    }

    public String getNazev() {
        return nazev;
    }

    public double getCena() {
        return cena;
    }

    @Override
    public String toString() {
        return nazev + " (" + cena + " Kč)";
    }
}

public class SpravaHer {
    private static ArrayList<Hra> hry = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int volba;
        do {
            System.out.println("\n--- Správa deskových her ---");
            System.out.println("1. Přidat hru");
            System.out.println("2. Vypsat všechny hry");
            System.out.println("3. Smazat hru");
            System.out.println("4. Seřadit hry podle ceny");
            System.out.println("0. Konec");
            System.out.print("Zadejte volbu: ");
            volba = Integer.parseInt(scanner.nextLine());

            switch (volba) {
                case 1 -> pridatHru();
                case 2 -> vypsatHry();
                case 3 -> smazatHru();
                case 4 -> seraditPodleCeny();
                case 0 -> System.out.println("Ukončuji program...");
                default -> System.out.println("Neplatná volba!");
            }
        } while (volba != 0);
    }

    private static void pridatHru() {
        System.out.print("Zadejte název hry: ");
        String nazev = scanner.nextLine();
        System.out.print("Zadejte cenu hry: ");
        double cena = Double.parseDouble(scanner.nextLine());
        hry.add(new Hra(nazev, cena));
        System.out.println("Hra přidána!");
    }

    private static void vypsatHry() {
        if (hry.isEmpty()) {
            System.out.println("Seznam je prázdný.");
        } else {
            System.out.println("--- Seznam her ---");
            for (Hra hra : hry) {
                System.out.println(hra);
            }
        }
    }

    private static void smazatHru() {
        System.out.print("Zadejte název hry ke smazání: ");
        String nazev = scanner.nextLine();
        boolean odstraneno = hry.removeIf(hra -> hra.getNazev().equalsIgnoreCase(nazev));
        if (odstraneno) {
            System.out.println("Hra smazána.");
        } else {
            System.out.println("Hra nebyla nalezena.");
        }
    }

    private static void seraditPodleCeny() {
        if (hry.isEmpty()) {
            System.out.println("Seznam je prázdný.");
        } else {
            hry.sort(Comparator.comparingDouble(Hra::getCena));
            System.out.println("Hry byly seřazeny podle ceny (od nejlevnější).");
            vypsatHry();
        }
    }
}