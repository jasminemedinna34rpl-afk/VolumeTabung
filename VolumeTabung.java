 import java.util.Scanner;

public class VolumeBalok {
    public static double hitungVolume(double p, double l, double t) {
        return p * l * t;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        double p = input.nextDouble();
        System.out.print("Masukkan lebar: ");
        double l = input.nextDouble();
        System.out.print("Masukkan tinggi: ");
        double t = input.nextDouble();

        double volume = hitungVolume(p, l, t);
        System.out.println("Volume balok adalah: " + volume + " cm³");
    }
}


