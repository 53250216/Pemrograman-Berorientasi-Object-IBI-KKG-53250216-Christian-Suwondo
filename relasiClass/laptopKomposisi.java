package relasiClass;

/**
 * Nama: ChristianSuwondo
 */
public class laptopKomposisi {
    // create attribut
    private String merk, tipe;
    private cpuKomposisi cpu;
    private vgaKomposisi vga;

    // Create Method Konstruktor
    public laptopKomposisi(String merk, String tipe) {
        this.merk = merk;
        this.tipe = tipe;
    }

    // create method addKomponen
    public void addKomponen(cpuKomposisi cpu, vgaKomposisi vga) {
        this.cpu = cpu;
        this.vga = vga;
    }

    // create method displayData
    public void displayData() {
        System.out.println("Laptop" + this.merk + " Dengan Spesifikasi " + this.tipe);
        System.out.println("Punya Spesifikasi");
        System.out.println("-" + cpu.getNama());
        System.out.println("-" + vga.getNama() + " Dengan Kapasitas " + vga.getKapasitas() + "GB");
    }
}