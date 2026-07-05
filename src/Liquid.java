//Inheritance (Pewarisan)
public class Liquid extends ProdukVape {
    
    private String rasa;
    private int kadarNikotin;

    public Liquid(String nama, String merek, double harga, String rasa, int kadarNikotin) {
        super(nama, merek, harga); 
        
        this.rasa = rasa;
        this.kadarNikotin = kadarNikotin;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[Liquid] Nama: " + getNama() + " | Merek: " + getMerek() + 
                           " | Harga: Rp" + getHarga() + " | Rasa: " + rasa + 
                           " | Nikotin: " + kadarNikotin + "mg");
    }
}