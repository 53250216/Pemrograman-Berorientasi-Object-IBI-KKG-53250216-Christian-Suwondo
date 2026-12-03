package dependency;

/**
 * Nama: ChristianSuwondo
 */
public class Jalan {
    public static void main(String[] args) {
        Aplikasi app = new Aplikasi("Yahoo Mail");
        app.buatPesan(2, "Greeting", "Hai Dian apakabar?");
        app.kirimPesan(app.getE2(), "Andi");
        System.out.println("");
        Aplikasi app2 = new Aplikasi("Gmail");
        app2.buatPesan(1, "HGD", "Selamat kak semoga cepat dapat kerja");
        app2.kirimPesan(app2.getE1(), "Andi");
    }
}