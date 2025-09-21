import java.util.Scanner;

public class KantinIA {
    static Scanner input = new Scanner (System.in);
    
    public static void main(String[] args) {
        System.out.println("List Makanan Kantin IA");
        System.out.println("1. Nasi Uduk - Rp 15.000");
        System.out.println("2.Mie Ayam - Rp 12.000");
        System.out.println("3. Es Campur - Rp 10.000");


System.out.println("Masukkan pilihan mkanan yang diinginkan");
        int pilihan = input.nextInt();
         System.out.println("Masukkan jumlah mkanan yang di inginkan");
        double jumlahMakanan = input.nextDouble();
        System.out.println("Masukkan jumlah uang yang dibawa");
        double uangDibawa = input.nextDouble();
        
        
        int totalbayar = 0;
        double NasiUduk = 15000.0;
        double MieAyam = 12000.0;
        double EsCampur = 10000.0;
        
    switch (pilihan){
        case 1:
        totalbayar = (int) (jumlahMakanan * NasiUduk);
        break;
        case 2:
        totalbayar = (int) (jumlahMakanan * MieAyam);
        break;
        case 3:
        totalbayar = (int) (jumlahMakanan * EsCampur);
        break;
        default:
        System.out.println("pilihan tidak valid");
        System.exit(0);
    }
    if (uangDibawa >= totalbayar) {
        double kembalian = uangDibawa - totalbayar;
        System.out.println("Total bayar: Rp " + totalbayar);
        System.out.println("Kembalian: Rp " + kembalian);
        System.out.println("Terima kasih telah berbelanja di Kantin IA!");
    } else {
        double kekurangan = totalbayar - uangDibawa;
        System.out.println("Uang yang dibawa tidak cukup. Anda kekurangan: Rp " + kekurangan);
        System.out.println("Silakan tambah uang atau kurangi jumlah makanan.");
    }
    
    
}
}
