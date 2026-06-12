package UASPrakt04;

public class Film04 {
    // deklarasi attiribute untuk menyimpan data dilm
    String kodeFilm;
    String judul;
    String genre;
    double rating;

    // constructor berparameter untuk menginisialisasi objek film baru
    public Film04(String kodeFilm, String judul, String genre, double rating) {
        this.kodeFilm = kodeFilm;
        this.judul = judul;
        this.genre = genre;
        this.rating = rating;
    }

    // method untuk menampilkan seluruh infromasi film
    void tampilInformasi() {
        System.out.println("Kode Film: " + kodeFilm);
        System.out.println("Judul Film: " + judul);
        System.out.println("Genre Film: " + genre);
        System.out.println("Rating Film: " + rating);
        System.out.println("---------------------------");
    }
}
