package dependency;

/**
 * Nama: ChristianSuwondo
 */
public class Aplikasi {
    private String namaplikasi;
    private email e1, e2;

    public email getE1() {
        return e1;
    }

    public email getE2() {
        return e2;
    }

    public Aplikasi(String namaplikasi) {
        this.namaplikasi = namaplikasi;
    }

    public String getNamaplikasi() {
        return namaplikasi;
    }

    public void buatPesan(int nopesan, String judul, String pesan) {
        if (nopesan == 1) {
            e1 = new email(judul, pesan);
        } else {
            e2 = new email(judul, pesan);
        }
    }

    public void kirimPesan(email e, String penerima) {
        e.setKepada(penerima);
        System.out.println(getNamaplikasi());
        System.out.println("Pesan anda terkirim");
        System.out.println("Judul = " + e.getSubjek());
        System.out.println("Isi Pesan = " + e.getPesan());
    }
}