import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class LemparDadu {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random r = new Random();

        ArrayList<Integer> riwayatKomputer = new ArrayList<>();
        ArrayList<Integer> riwayatPemain = new ArrayList<>();

        int skorKomputer = 0;
        int skorPemain = 0;

        System.out.println("=== PERMAINAN LEMPAR DADU ===");
        System.out.println("Permainan terdiri dari 3 kali lemparan.\n");

        // Hanya 3 kali lemparan
        for (int ronde = 1; ronde <= 3; ronde++) {
            System.out.println("=== Ronde " + ronde + " ===");

            int daduK = r.nextInt(6) + 1;

            System.out.print("Tekan ENTER untuk melempar dadu...");
            input.nextLine();
            int daduP = r.nextInt(6) + 1;

            riwayatKomputer.add(daduK);
            riwayatPemain.add(daduP);

            System.out.println("Dadu Komputer : " + daduK);
            System.out.println("Dadu Pemain   : " + daduP);

            // Tentukan pemenang ronde
            if (daduP > daduK) {
                skorPemain++;
                System.out.println(">> Pemain menang ronde ini!\n");
            } else if (daduK > daduP) {
                skorKomputer++;
                System.out.println(">> Komputer menang ronde ini!\n");
            } else {
                System.out.println(">> Seri!\n");
            }
        }

        System.out.println("=== PERMAINAN BERAKHIR ===");

        if (skorPemain > skorKomputer) {
            System.out.println("Pemenang: PEMAIN!\n");
        } else if (skorKomputer > skorPemain) {
            System.out.println("Pemenang: KOMPUTER!\n");
        } else {
            System.out.println("Hasil akhir SERI!\n");
        }

        System.out.println("Riwayat lemparan komputer: " + riwayatKomputer);
        System.out.println("Riwayat lemparan pemain  : " + riwayatPemain);

        System.out.println("\nTotal kemenangan:");
        System.out.println("Komputer : " + skorKomputer);
        System.out.println("Pemain   : " + skorPemain);
    }
}
