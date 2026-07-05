// Class
public class ProdukVape {
    // Atribut & Encapsulation
    private String nama;
    private String merek;
    private double harga;

    // Constructor
    public ProdukVape(String nama, String merek, double harga) {
        this.nama = nama;
        this.merek = merek;
        this.harga = harga;
    }

    // Accessor (getter)
    public String getNama() { 
        return nama; 
    }
    public String getMerek() { 
        return merek; 
    }
    public double getHarga() { 
        return harga; 
    }

    // Mutator (setter)
    public void setNama(String nama) { 
        this.nama = nama; 
    }
    public void setMerek(String merek) { 
        this.merek = merek; 
    }
    public void setHarga(double harga) { 
        this.harga = harga; 
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama + " | Merek: " + merek + " | Harga: Rp" + harga);
    }
}