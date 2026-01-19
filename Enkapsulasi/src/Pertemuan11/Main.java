package Pertemuan11;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("angka pertama: ");
            int angka1 = input.nextInt();

            System.out.print("angka kedua: ");
            int angka2 = input.nextInt();

            int hasil = angka1 / angka2;
            System.out.println("Hasil pembagian: " + hasil);

        } catch (ArithmeticException e) {
            System.out.println("Error: gak boleh Nol");

        } catch (Exception e) {
            System.out.println("Error: gak boleh huruf!");
        }

        input.close();
    }
}
