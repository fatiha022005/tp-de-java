import java.util.Scanner;

public class IMC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masse (kg) : ");
        double m = sc.nextDouble();
        System.out.print("Taille (m) : ");
        double t = sc.nextDouble();
        double imc = m / (t * t);
        System.out.printf("IMC = %.2f%n", imc);
        sc.close();
    }
}
