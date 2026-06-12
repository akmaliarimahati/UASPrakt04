package UASPrakt04;

public class NodeFilm04 {
    Film04 data; // ini digunakan untuk menyimpan data objek film ke dalam node
    // pointer untuk menuju ke anak sub-tree sebelah kanan dan kiri
    NodeFilm04 left;
    NodeFilm04 right;

    // constructor untuk membuat node baru dengan pointer anak awal bernilai null
    public NodeFilm04(Film04 data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

}
