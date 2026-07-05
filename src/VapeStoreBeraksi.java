import java.util.Scanner;
import java.util.InputMismatchException; 

public class VapeStoreBeraksi {
    
    public static void main(String[] args) {
        
        // Array
        ProdukVape[] inventaris = new ProdukVape[10]; 
        
        int jumlahBarang = 0;
        
        //IO Sederhana
        Scanner scanner = new Scanner(System.in);
        
        boolean jalan = true;

        // Perulangan
        while (jalan) {
            System.out.println("\n=== Sistem Manajemen Vape Store ===");
            System.out.println("1. Tambah Liquid");
            System.out.println("2. Tambah Device");
            System.out.println("3. Tampilkan Inventaris");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            // Error Handling
            try {
                int pilihan = scanner.nextInt();
                
                scanner.nextLine(); 
                
                //Seleksi
                switch (pilihan) {
                    case 1: 
                        if (jumlahBarang < inventaris.length) {
                            System.out.print("Masukkan Nama: ");
                            String nama = scanner.nextLine();
                            System.out.print("Masukkan Merek: ");
                            String merek = scanner.nextLine();
                            System.out.print("Masukkan Harga: ");
                            double harga = scanner.nextDouble();
                            scanner.nextLine(); 
                            System.out.print("Masukkan Rasa: ");
                            String rasa = scanner.nextLine();
                            System.out.print("Masukkan Kadar Nikotin (mg): ");
                            int nikotin = scanner.nextInt();

                            //Object
                            inventaris[jumlahBarang] = new Liquid(nama, merek, harga, rasa, nikotin);
                            jumlahBarang++;
                            System.out.println("Liquid berhasil ditambahkan!");
                        } else {
                            System.out.println("Inventaris penuh!");
                        }
                        break; 

                    case 2: 
                        if (jumlahBarang < inventaris.length) {
                            System.out.print("Masukkan Nama: ");
                            String nama = scanner.nextLine();
                            System.out.print("Masukkan Merek: ");
                            String merek = scanner.nextLine();
                            System.out.print("Masukkan Harga: ");
                            double harga = scanner.nextDouble();
                            scanner.nextLine();
                            System.out.print("Masukkan Tipe (Pod/Mod): ");
                            String tipe = scanner.nextLine();

                            // Object
                            inventaris[jumlahBarang] = new Device(nama, merek, harga, tipe);
                            jumlahBarang++;
                            System.out.println("Device berhasil ditambahkan!");
                        } else {
                            System.out.println("Inventaris penuh!");
                        }
                        break;

                    case 3: 
                        System.out.println("\n--- Daftar Inventaris ---");
                        if (jumlahBarang == 0) {
                            System.out.println("Inventaris kosong.");
                        } else {
                            for (int i = 0; i < jumlahBarang; i++) {
                                inventaris[i].tampilkanInfo(); 
                            }
                        }
                        break;

                    case 4: 
                        jalan = false; 
                        System.out.println("Terima kasih telah menggunakan sistem ini.");
                        break;

                    default: 
                        System.out.println("Pilihan tidak valid!");
                }
            
            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa angka!");
                
                scanner.nextLine(); 
            }
        } 
        
        scanner.close(); 
    }
}