package relasiClass;

/**
 * Nama: ChristianSuwondo
 */
public class mainKomputerKomposisi {
    // main class
    public static void main(String[] args) {
        // create object laptop1
        laptopKomposisi laptop1 = new laptopKomposisi(" Asus", "A435");
        laptop1.addKomponen(new cpuKomposisi("Intel Core i7"), new vgaKomposisi("NVidia", 2));
        laptop1.displayData();

        // create object laptop2
        laptopKomposisi laptop2 = new laptopKomposisi(" Toshiba", "S006");
        laptop2.addKomponen(new cpuKomposisi("Intel Core i5"), new vgaKomposisi("NVidia", 2));
        laptop2.displayData();
    }
}