package relasiClass;

/**
 * Nama: ChristianSuwondo
 */
public class vgaKomposisi {
    // Create Attribut
    private String nama;
    private int kapasitas;

    // create method Konstruktor
    public vgaKomposisi(String nama, int kapasitas) {
        this.nama = nama;
        this.kapasitas = kapasitas;
    }

    // create method get
    public String getNama() {
        return this.nama;
    }

    public int getKapasitas() {
        return this.kapasitas;
    }
}