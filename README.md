# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah contoh sederhana aplikasi pengolahan data inventaris toko vape menggunakan Java sebagai tugas akhir dari mata kuliah Pemrograman Berbasis Objek 1.

## Deskripsi

Aplikasi ini menerima input berupa data produk vape (Liquid dan Device), lalu menyimpannya ke dalam sistem, dan memberikan output berupa daftar inventaris lengkap beserta detail spesifik dari setiap produk (seperti rasa dan kadar nikotin untuk Liquid, atau tipe untuk Device).

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Polymorphism (Overriding), Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `ProdukVape`, `Liquid`, `Device` dan `VapeStoreBeraksi` adalah contoh dari class.

```bash
public class ProdukVape {
    ...
}

public class Liquid extends ProdukVape {
    ...
}

public class Device extends ProdukVape {
    ...
}

public class VapeStoreBeraksi {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `inventaris[jumlahBarang] = new Liquid(...);` dan `inventaris[jumlahBarang] = new Device(...);` adalah contoh pembuatan object.

```bash
inventaris[jumlahBarang] = new Liquid(nama, merek, harga, rasa, nikotin);
inventaris[jumlahBarang] = new Device(nama, merek, harga, tipe);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `nama`, `merek` dan `harga` adalah contoh atribut.

```bash
String nama;
String merek;
double harga;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `ProdukVape`, `Liquid` dan `Device`.

```bash
public ProdukVape(String nama, String merek, double harga) {
    this.nama = nama;
    this.merek = merek;
    this.harga = harga;
}

public Liquid(String nama, String merek, double harga, String rasa, int kadarNikotin) {
    super(nama, merek, harga);
    this.rasa = rasa;
    this.kadarNikotin = kadarNikotin;
}

public Device(String nama, String merek, double harga, String tipe) {
    super(nama, merek, harga);
    this.tipe = tipe;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setNama`, `setMerek` dan `setHarga` adalah contoh method mutator.

```bash
public void setNama(String nama) {
    this.nama = nama;
}

public void setMerek(String merek) {
    this.merek = merek;
}

public void setHarga(double harga) {
    this.harga = harga;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getNama`, `getMerek` dan `getHarga` adalah contoh method accessor.

```bash
public String getNama() {
    return nama;
}

public String getMerek() {
    return merek;
}

public double getHarga() {
    return harga;
}
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, atribut `nama`, `merek` dan `harga` dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```bash
private String nama;
private String merek;
private double harga;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `Liquid` dan `Device` mewarisi `Mahasiswa` dengan sintaks `extends`.

```bash
public class Liquid extends ProdukVape {
    ...
}

public class Device extends ProdukVape {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Pada kode ini, method `tampilkanInfo()` di class `Liquid` dan `Device` merupakan override dari method `tampilkanInfo()` yang ada di class induk `ProdukVape`.

```bash
public void tampilkanInfo() {
    System.out.println("[Liquid] Nama: " + getNama() + " | Merek: " + getMerek() + 
                       " | Harga: Rp" + getHarga() + " | Rasa: " + rasa + 
                       " | Nikotin: " + kadarNikotin + "mg");
}

public void tampilkanInfo() {
    System.out.println("[Device] Nama: " + getNama() + " | Merek: " + getMerek() + 
                       " | Harga: Rp" + getHarga() + " | Tipe: " + tipe);
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `switch` untuk navigasi `menu` dan `if else` untuk mengecek ketersediaan kapasitas inventaris.
```bash
switch (pilihan) {
    case 1:
        if (jumlahBarang < inventaris.length) {
            ... // Proses menambah barang
        } else {
            System.out.println("Inventaris penuh!");
        }
        break;
    ...
}
}

public String getProdi() {
    switch(getNpm().substring(4, 6)) {
        case "01":
            return "Teknik Informatika";
        case "02":
            return "Sistem Informasi";
        default:
            return "Prodi lain";
    }
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `while` untuk mengulang menu utama dan `for` untuk menelusuri isi array.

```bash
while (jalan) {
    ... // Menu terus berulang
}

for (int i = 0; i < jumlahBarang; i++) {
    inventaris[i].tampilkanInfo(); 
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.println` untuk menampilkan output.

```bash
Scanner scanner = new Scanner(System.in);
System.out.print("Masukkan Nama: ");
String nama = scanner.nextLine();
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `ProdukVape[] inventaris = new ProdukVape[10];` adalah contoh penggunaan array untuk menyimpan objek.

```bash
ProdukVape[] inventaris = new ProdukVape[10];
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani error ketika pengguna memasukkan huruf pada input yang seharusnya angka.

```bash
try {
    int pilihan = scanner.nextInt();
    ...
} catch (InputMismatchException e) {
    System.out.println("Error: Input harus berupa angka!");
    scanner.nextLine(); 
}
```

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Muhammad Rahman
NPM: 2410010224
