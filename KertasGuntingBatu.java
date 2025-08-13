package TUGAS.tugas3;

import java.util.*;

class KertasGuntingBatu {
    int nomorPeserta;
    String namaPeserta;
    String tangan;

    KertasGuntingBatu(int nomor, String nama) {
        nomorPeserta = nomor;
        namaPeserta = nama;
        tangan = "Kosong";
    }

    void tampilData() {
        System.out.println("[" + nomorPeserta + ". " + namaPeserta + ", " + tangan + "]");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        KertasGuntingBatu peserta1 = new KertasGuntingBatu(1, "Rahma");
        KertasGuntingBatu peserta2 = new KertasGuntingBatu(2, "Putri");

        System.out.println("----- PROGRAM LOMBA KERTAS GUNTING BATU -----");
        while (true) {
            peserta1.tampilData();
            peserta2.tampilData();

            System.out.println("1. Ganti Tangan");
            System.out.println("2. Tanding");
            System.out.print("Masukkan Pilihan : ");
            int tampInp = input.nextInt();

            switch (tampInp) {
                case 1:
                    System.out.print("Pilih Orang Berdasarkan Nomor : ");
                    int pilNo = input.nextInt();
                    KertasGuntingBatu peserta;
                    if (pilNo == 1) {
                        peserta = peserta1;
                    } else if (pilNo == 2) {
                        peserta = peserta2;
                    } else {
                        System.out.println("Nomor peserta Tidak Valid!");
                        break;
                    }

                    System.out.println("Tangan Sebelumnya : " + peserta.tangan);
                    System.out.println("1. Kertas");
                    System.out.println("2. Gunting");
                    System.out.println("3. Batu");
                    System.out.print("Masukkan Pilihan Tangan : ");
                    int pilTangan = input.nextInt();
                    switch (pilTangan) {
                        case 1:
                            peserta.tangan = "Kertas";
                            break;
                        case 2:
                            peserta.tangan = "Gunting";
                            break;
                        case 3:
                            peserta.tangan = "Batu";
                            break;
                        default:
                            System.out.println("Invalid!");
                            break;
                    }
                    System.out.println("Tangan Diganti Menjadi: " + peserta.tangan);
                    break;
                case 2:
                    if (peserta1.tangan.equals("Kosong") || peserta2.tangan.equals("Kosong")) {
                        System.out.println("Tidak Dapat Tanding!");
                        break;

                    } else {
                        String menang;
                        if (peserta1.tangan.equals(peserta2.tangan)) {
                            menang = "Seri";
                        } else if (peserta1.tangan.equals("Gunting") && peserta2.tangan.equals("Kertas")
                                || peserta1.tangan.equals("Kertas") && peserta2.tangan.equals("Batu")
                                || peserta1.tangan.equals("Batu") && peserta2.tangan.equals("Gunting")) {
                            menang = peserta1.namaPeserta;
                        } else {
                            menang = peserta2.namaPeserta;
                        }
                        System.out.println("Pemenangnya ialah " + menang);
                        input.close();
                        return;
                    }
                default:
                    System.out.println("Invalid!");
                    break;
            }

        }
    }

}
