package kasus1;

/**
 * Nama: [Nama Mahasiswa]
 */
public class Komputer {
    private String merk;
    private String tipe;
    private CPU cpu;
    private Keyboard keyboard;
    private Mouse mouse;

    public Komputer(String merk, String tipe) {
        this.merk = merk;
        this.tipe = tipe;
    }

    public void addKomponen(CPU cpu, Keyboard keyboard, Mouse mouse) {
        this.cpu = cpu;
        this.keyboard = keyboard;
        this.mouse = mouse;
    }

    public void displayData() {
        System.out.println("Komputer " + this.merk + " dengan tipe " + this.tipe);
        System.out.println("Mempunyai Spesifikasi Hardware Sebagai Berikut:");
        System.out.println("1. " + this.cpu.getNama());
        System.out.println("2. " + this.keyboard.getMerk());
        System.out.println("3. " + this.mouse.getMerk());
    }
}