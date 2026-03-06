package p01_class_and_object.TugasPraktikum1Perpustakaan;

public class Perpustakaan {
    String judul;
    String kategori;
    String[] penulis;

    public Perpustakaan(String judul, String kategori, String[] penulis) {
        this.judul = judul;
        this.kategori = kategori;
        this.penulis = penulis;
    }

    public void display() {
        System.out.println("Judul Buku : " + judul);
        System.out.println("Kategori   : " + kategori);

        System.out.print("Penulis    : ");
        for (int i = 0; i < penulis.length; i++) {
            System.out.print(penulis[i]);
            if (i < penulis.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("\n");
    }
}
