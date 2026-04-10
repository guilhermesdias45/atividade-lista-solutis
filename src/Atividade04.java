import java.util.Scanner;

public class Atividade04 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        calcularKm(scan.nextDouble());
    }

    public static void calcularKm(double milha){
        int km = 1609;

        System.out.println("Km percorrido:" + km*milha);
    }
}
