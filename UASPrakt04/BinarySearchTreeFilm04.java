package UASPrakt04;

public class BinarySearchTreeFilm04 {
    // node utama atau akar yang menjadi gerbang masuk struktur tree
    NodeFilm04 root;

    // constructor untuk menginisialisasi tree awal yang masih kosong
    public BinarySearchTreeFilm04() {
        root = null;
    }

    // method untuk mengecek apakah isi tree kosong
    public boolean isEmpty() {
        return root == null;
    }

    // method untuk melakukan penambahan data baru ke dalam tree
    public void add(Film04 data) {
        // membuat node baru yang akan dimasukkan ke dalam tree
        NodeFilm04 newNode = new NodeFilm04(data);

        // proses pengecekan 
        if (isEmpty()) {
            // jika tree kosong, maka data yang baru ditambahkan langsung menjadi root
            root = newNode;
            return;
        }

        // jika tree tidak kosong, lalu melakukan traversal
        NodeFilm04 current = root; // pointer untuk menelursuri dari atas (dari root)
        NodeFilm04 parent = null; // pointer untuk mencatat parent dari current

        while (true) {
            // menyimpan node saat ini (current) sebagai parent sebelum current pindah ke bawah
            parent = current;

            // membandingka kodeFilm dari dara baru dengan kodeFilm saat ini (current)
            // jika nilai negatif, berarti data baru lebih kecil maka ditempatkan ke arah kiri
            if (data.kodeFilm.compareTo(current.data.kodeFilm) < 0) {
                // memindahkan pointer curret ke anak kiri karena lebih kecil
                current = current.left;

                // jika posisi pada anak kiri kosong (null), maka menempatkan data disin
                if (current == null) {
                    // menyambungkan node baru ke sebelah kiri parent
                    parent.left = newNode;
                    return;
                }
                // jika nilai posisitf atau sama berarti data baru lebih besar, maka ditempatkan ke kanan
            } else {
                // memindakan pointer current ke anak kanan
                current = current.right;

                // jika posisi pada anak kanan kosong(null), maka menempatkan data disini 
                if (current == null) {
                    // meyambungkan node baru ke sebelah kanan parent
                    parent.right = newNode;
                    return;
                }
            }
        }
    }

    // method untuk mencari kode film 
    public boolean find(String kodeFilm) {
        // melakukan pencarian dari root tree
        NodeFilm04 current = root;

        // melakukan perulangan selama current tidak bernilai null
        while (current != null) {
            // jika kode film cocok, langsung mengembalikan true
            if (kodeFilm.equals(current.data.kodeFilm)) {
                return true; 
            }
            
            // jika kode yang dicari lebih kecil, maka ke arah kiri
            if (kodeFilm.compareTo(current.data.kodeFilm) < 0) {
                current = current.left;
            } 
            // jika kode yang dicari lebih besar, maka ke arah kanan
            else {
                current = current.right;
            }
        }

        // jika perulangan selesai dan current menjadi null, berarti data tidak ditemukan
        return false;
    }

    // method traversal in order: menelursuri dari kiri -> root -> kanan
    public void traverseInOrder(NodeFilm04 node) {
        if (node != null) {
            // menelusuri anak kiri sampai habis
            traverseInOrder(node.left); 
            // mencetak data node saat ini
            node.data.tampilInformasi();
            // menelusuri anak kanan
            traverseInOrder(node.right);
        }
    }

    // methdo traversal pre order: menelusure dari root -> kiri -> kanan
    public void traversePreOrder(NodeFilm04 node) {
        if (node != null) {
            // mencetak data ndoe saat ini terlebih dahulu
            node.data.tampilInformasi();
            // menelusuri anak kiri
            traversePreOrder(node.left);
            // menelusuri anak kanan
            traversePreOrder(node.right);
        }
    }

    // method menghitung totoal node film didalam tree secara keseeluruhan
    public int hitungJumlahFilm(NodeFilm04 node) {
        if (node == null) {
            // jika node kosong, bernilai 0
            return 0;
        }
        // node saat ini + total node kiri + total node kanan
        return 1 + hitungJumlahFilm(node.left) + hitungJumlahFilm(node.right);
    }

    // method utuk mencari data film dengan nilai tertinggi
    public Film04 cariRatingTertinggi(NodeFilm04 node) {
        if (node == null) {
            // jika node kosong
            return null;
        }

        // menyimpan node saat ini adalah yang terbesar
        Film04 maxFilm = node.data;

        // menacri nilai tertinggi di sub-tree anak kiri dan kanan
        Film04 leftMax = cariRatingTertinggi(node.left);
        Film04 rightMax = cariRatingTertinggi(node.right);

        // membandinkan nilai rating rill antar root, sub-kiri dan sub-kanan
        if (leftMax != null && leftMax.rating > maxFilm.rating) {
            // ganti jika rating anak kiri lebih besar
            maxFilm = leftMax; 
        }
        if (rightMax != null && rightMax.rating > maxFilm.rating) {
             // ganti jika rating anak kanan lebih besar
            maxFilm = rightMax;
        }

        // lalu mengembalikan nilai objek film dengan rating paling
        return maxFilm;
    }
}
