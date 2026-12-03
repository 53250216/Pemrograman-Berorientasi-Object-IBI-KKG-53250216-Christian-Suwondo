package kasus2;

/**
 * Nama: ChristianSuwondo
 */
public class handphone {
    private Battery battery;
    private Camera camera;
    private Cpu cpu;
    private Memory memory;
    private String merk;
    private String pabrikan;

    // Konstruktor sesuai class diagram (+ handphone())
    public handphone() {
        this.pabrikan = "Samsung";
        this.merk = "Galaxy S24 Ultra";
        this.cpu = new Cpu("Snapdragon 8 Gen 3", "3.39 GHz", "Octa-Core");
        this.camera = new Camera("200 MP + 50 MP + 12 MP + 10 MP", "12 MP");
        this.memory = new Memory("Tidak Tersedia (Slot SIM Only)", "512 GB / 12 GB RAM");
        this.battery = new Battery("5000 mAh");
    }

    // Konstruktor tambahan jika ingin mengisi spesifikasi secara dinamis
    public handphone(String pabrikan, String merk, Cpu cpu, Camera camera, Memory memory, Battery battery) {
        this.pabrikan = pabrikan;
        this.merk = merk;
        this.cpu = cpu;
        this.camera = camera;
        this.memory = memory;
        this.battery = battery;
    }

    public String spesifikasi() {
        return "Spesifikasi Hardware:\n"
             + "- CPU      : " + cpu.getCpu_Name() + " (" + cpu.getCpu_Type() + ", " + cpu.getCpu_Speed() + ")\n"
             + "- Kamera   : Belakang " + camera.getBack() + " | Depan " + camera.getFront() + "\n"
             + "- Memori   : Internal " + memory.getInternal() + " | Eksternal " + memory.getExternal() + "\n"
             + "- Baterai  : " + battery.getCapacity();
    }

    public String tampilkan() {
        String output = "Pabrikan   : " + this.pabrikan + "\n"
                      + "Tipe/Merk  : " + this.merk + "\n"
                      + spesifikasi();
        System.out.println(output);
        return output;
    }
}