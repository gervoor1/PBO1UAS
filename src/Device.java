//Inheritance (Pewarisan)
public class Device extends ProdukVape {
    
    private String tipe;

    public Device(String nama, String merek, double harga, String tipe) {
        super(nama, merek, harga);
        
        this.tipe = tipe;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[Device] Nama: " + getNama() + " | Merek: " + getMerek() + 
                           " | Harga: Rp" + getHarga() + " | Tipe: " + tipe);
    }
}