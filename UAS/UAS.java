import java.util.Scanner;

public class UAS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String namaPenyewa [] = new String[2];
        String cf;
        int menu, pilih, total;
        int jenisKendaraan [] = new int[2];
        int jmlHarisewa [] = new int[2];
        int nomerUrut [] = new int[2];
        double biayaSewa [] = new double[2];
        double kategoriPenyewaan;
    


        do {
            System.out.println("1. Masukkan data penyewa");
            System.out.println("2. Tampilkan seluruh data penyewaan");
            System.out.println("3. Tampilkan ringkasan mental");
            System.out.println("4. Keluar");

            System.out.println("Pilih menu :");
            menu = input.nextInt();

        switch (menu) {
            case 1:
                System.out.println("Memasukkan data penyewa");

                    int motor = 75000;
                    int mobil = 250000;
                    int minibus = 400000;
        
                for (int i = 0; i < 3; i++) {
                    System.out.print("Nama penyewa ke-" + (i+1) + " :");
                    namaPenyewa [i] = input.nextLine();


                    System.out.println("1. motor");
                    System.out.println("2. Mobil");
                    System.out.println("3. Minibus");
                    System.out.println("pilih jenis kendaraan: ");
                    jenisKendaraan[i] = input.nextInt();
                    switch (jenisKendaraan[i]) {
                        case 1:
                            System.out.println("Jenis kendaraan : motor");
                            break;
                        case 2:
                            System.out.println("Jenis kendaraan : mobil");
                            break;
                        case 3:
                            System.out.println("Jenis kendaraan : minibus");
                            break;
                    }

                    System.out.println("Jumlah hari sewa : ");
                    jmlHarisewa [i] = input.nextInt();

                    System.out.println("Total biaya sewa : ");
                    biayaSewa [i] = input.nextDouble();
                    

                    System.out.println("Kategori : " );
                    if (biayaSewa [i] < 300000) {
                        System.out.println("Kategori ekonomis");
                    } else if (biayaSewa [i] <= 300000 && biayaSewa [i] <= 750000) {
                        System.out.println("Kategori standar");
                    } else {
                        System.out.println("Kategori premium");
                    }
                         
                }
                break;
            
            case 2:
                System.out.println("Menampilkan data penyewaan");
                for (int i = 0; i<3; i++)
                System.out.println("Nama penyewa ke - " + (i + 1) + ":" + namaPenyewa [i]);
                System.out.println("jenis kendaraan" + ":" + jenisKendaraan);
                System.out.println("jumlah hari sewa" + ":" + jmlHarisewa);
                System.out.println("Total biaya sewa" + ":" + biayaSewa);
                System.out.println("Kategori penyewaan" + ":" + biayaSewa);
                break;
            case 3:
                System.out.println("Menampilkan ringkasan rental");
                break;
            case 4:
                System.out.println("Keluar program");
        }

        System.out.println("Apakah anda ingin mengulang Ya/No?");
        cf = input.nextLine();
            
        } while (cf.equalsIgnoreCase("Ya"));
    }
}
