import java.util.Scanner;

public class BelanjaBarang3 {
public static void main(String[] args) {
    Scanner input = new Scanner (System.in);
    System.out.println("Masukan Nama Barang 1");
    String nama = input.next();
    System.out.println("harga barang 1");
    double harga = 5.600;

    String Barang = input.next();
    System.out.println("harga barang 2");
    double Harga = 4.600;

    System.out.println("Masukan Nama Barang 3");
    String Nama = input.next();
    System.out.println("Harga barang 2");
    double hargaa = 3000;

    System.out.println("=========================");
    System.out.println("Barang 1 "+nama);
    System.out.println("Barang 2"+nama);
    System.out.println("Harga 1"+harga);
    System.out.println("Harga 2"+harga);
}

    
}
