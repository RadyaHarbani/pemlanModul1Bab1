public class Mobil {
    private String noPlat;
    private String warna;
    private String manufaktur;
    private double kecepatan;
    private double waktu; 

    public void setNoPlat(String s) {
        noPlat = s;
    }

    public void setWarna(String s) {
        warna = s;
    }

    public void setManufaktur(String s) {
        manufaktur = s;
    }

    public void setKecepatan(double i) {
        kecepatan = rubahKecepatan(i);
    }

    public void setWaktu(double jam) {
        waktu = rubahSekon(jam);
    }


    private double rubahSekon(double jam) {
        return jam * 3600;
    }

    private double rubahKecepatan(double kmPerJam) {
        return kmPerJam * 1000 / 3600;
    }

    public double hitungJarak() {
        return kecepatan * waktu;
    }

    public void displayMessage() {
        double jarakKm = hitungJarak() / 1000;

        System.out.println("Mobil anda adalah bermerek " + manufaktur);
        System.out.println("mempunyai nomor plat " + noPlat);
        System.out.println("serta memiliki warna " + warna);
        System.out.println("dan mampu menempuh kecepatan " + kecepatan + " m/s");
        System.out.println("waktu tempuh " + waktu + " sekon");
        System.out.println("jarak yang dapat ditempuh " + jarakKm + " km atau " + hitungJarak() + " m\n");
    }
}