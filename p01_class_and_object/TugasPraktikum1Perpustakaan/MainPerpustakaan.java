package p01_class_and_object.TugasPraktikum1Perpustakaan;

public class MainPerpustakaan {
    public static void main(String[] args) {

        Perpustakaan[] daftarBuku = {

                // Teknologi
                new Perpustakaan("Pemrograman Java", "Teknologi", new String[] { "Budi Santoso" }),
                new Perpustakaan("Dasar Flutter", "Teknologi", new String[] { "Andi Wijaya" }),
                new Perpustakaan("Belajar AI", "Teknologi", new String[] { "Rudi Hartono" }),
                new Perpustakaan("Jaringan Komputer", "Teknologi", new String[] { "Agus Saputra" }),
                new Perpustakaan("Basis Data", "Teknologi", new String[] { "Siti Rahma" }),

                // Filsafat
                new Perpustakaan("Pengantar Filsafat", "Filsafat", new String[] { "Socrates" }),
                new Perpustakaan("Filsafat Ilmu", "Filsafat", new String[] { "Plato" }),
                new Perpustakaan("Logika Berpikir", "Filsafat", new String[] { "Aristoteles" }),
                new Perpustakaan("Filsafat Modern", "Filsafat", new String[] { "Descartes" }),
                new Perpustakaan("Filsafat Timur", "Filsafat", new String[] { "Confucius" }),

                // Sejarah
                new Perpustakaan("Sejarah Dunia", "Sejarah", new String[] { "Ahmad Yani" }),
                new Perpustakaan("Sejarah Indonesia", "Sejarah", new String[] { "Mohammad Hatta" }),
                new Perpustakaan("Perang Dunia", "Sejarah", new String[] { "John Smith" }),
                new Perpustakaan("Kerajaan Nusantara", "Sejarah", new String[] { "Rizky Aditya" }),
                new Perpustakaan("Sejarah Peradaban", "Sejarah", new String[] { "Maria Dewi" }),

                // Agama
                new Perpustakaan("Pengantar Agama", "Agama", new String[] { "Umar Hasan" }),
                new Perpustakaan("Nilai Moral", "Agama", new String[] { "Ali Akbar" }),
                new Perpustakaan("Kajian Islam", "Agama", new String[] { "Abdul Karim" }),
                new Perpustakaan("Etika Agama", "Agama", new String[] { "Zainal Arifin" }),
                new Perpustakaan("Religi dan Kehidupan", "Agama", new String[] { "Rahmat Hidayat" }),

                // Psikologi
                new Perpustakaan("Psikologi Umum", "Psikologi", new String[] { "Sigmund Freud" }),
                new Perpustakaan("Psikologi Anak", "Psikologi", new String[] { "Jean Piaget" }),
                new Perpustakaan("Psikologi Sosial", "Psikologi", new String[] { "David Myers" }),
                new Perpustakaan("Motivasi Hidup", "Psikologi", new String[] { "Daniel Goleman" }),
                new Perpustakaan("Perilaku Manusia", "Psikologi", new String[] { "Carl Jung" }),

                // Politik
                new Perpustakaan("Ilmu Politik", "Politik", new String[] { "Miriam Budiardjo" }),
                new Perpustakaan("Sistem Pemerintahan", "Politik", new String[] { "Jimly Asshiddiqie" }),
                new Perpustakaan("Demokrasi Modern", "Politik", new String[] { "Robert Dahl" }),
                new Perpustakaan("Politik Indonesia", "Politik", new String[] { "Yudi Latif" }),
                new Perpustakaan("Strategi Politik", "Politik", new String[] { "Niccolo Machiavelli" }),

                // Fiksi
                new Perpustakaan("Laskar Pelangi", "Fiksi", new String[] { "Andrea Hirata" }),
                new Perpustakaan("Bumi", "Fiksi", new String[] { "Tere Liye" }),
                new Perpustakaan("Dilan", "Fiksi", new String[] { "Pidi Baiq" }),
                new Perpustakaan("Negeri 5 Menara", "Fiksi", new String[] { "Ahmad Fuadi" }),
                new Perpustakaan("Ayat Ayat Cinta", "Fiksi", new String[] { "Habiburrahman El Shirazy" })
        };

        System.out.println("\n-------------------------------------");
        System.out.println("Nama  : Radya Hukma Shabiyyaa Harbani");
        System.out.println("NIM   : 255150707111004");
        System.out.println("Kelas : Teknologi Informasi - A");
        System.out.println("-------------------------------------\n");

        for (Perpustakaan buku : daftarBuku) {
            buku.display();
        }
    }
}
