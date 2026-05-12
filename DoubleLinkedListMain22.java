import java.util.Scanner;

public class DoubleLinkedListMain22 {

    // Helper method untuk input data mahasiswa
    public static Mahasiswa22 inputMahasiswa(Scanner scan) {
        System.out.print("Masukkan NIM    : ");
        String nim = scan.nextLine();
        System.out.print("Masukkan Nama   : ");
        String nama = scan.nextLine();
        System.out.print("Masukkan Kelas  : ");
        String kelas = scan.nextLine();
        System.out.print("Masukkan IPK    : ");
        double ipk = Double.parseDouble(scan.nextLine());
        return new Mahasiswa22(nim, nama, kelas, ipk);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        DoubleLinkedList22 list = new DoubleLinkedList22();
        int pilihan;

        do {
            System.out.println("\n===== MENU DOUBLE LINKED LIST =====");
            System.out.println("1. Tambah data di awal");
            System.out.println("2. Tambah data di akhir");
            System.out.println("3. Sisipkan data di tengah (setelah NIM)");
            System.out.println("4. Hapus data di awal");
            System.out.println("5. Hapus data di akhir");
            System.out.println("6. Tampilkan data");
            System.out.println("7. Tampilkan data terbalik");
            System.out.println("8. Cari data berdasarkan NIM");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = scan.nextInt();
            scan.nextLine();

            switch (pilihan) {
                case 1:
                    Mahasiswa22 mhsAwal = inputMahasiswa(scan);
                    list.addFirst(mhsAwal);
                    break;
                case 2:
                    Mahasiswa22 mhsAkhir = inputMahasiswa(scan);
                    list.addLast(mhsAkhir);
                    break;
                case 3:
                    System.out.print("Masukkan NIM yang dicari : ");
                    String keyNim = scan.nextLine();
                    System.out.println("Masukkan data baru:");
                    Mahasiswa22 dataBaru = inputMahasiswa(scan);
                    list.insertAfter(keyNim, dataBaru);
                    break;
                case 4:
                    list.removeFirst();
                    break;
                case 5:
                    list.removeLast();
                    break;
                case 6:
                    list.print();
                    break;
                case 7:
                    list.printReverse();
                    break;
                case 8:
                    System.out.print("Masukkan NIM yang dicari : ");
                    String nimCari = scan.nextLine();
                    Mahasiswa22 hasil = list.search(nimCari);
                    if (hasil != null) {
                        System.out.println("Data ditemukan:");
                        hasil.tampil();
                    } else {
                        System.out.println("Data dengan NIM " + nimCari + " tidak ditemukan.");
                    }
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak valid.");
            }
        } while (pilihan != 0);

        scan.close();
    }
}