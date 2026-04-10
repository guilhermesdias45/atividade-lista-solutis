import java.util.Scanner;

public class Atividade09 {
    static void main() {
        Scanner scan = new Scanner(System.in);
        calcularArea(scan.nextDouble());
    }

    public static void calcularArea(double r){
        System.out.println(String.format("A área do círculo de raio %.2f é: %.2f", r, 3.14 * r*r));
    }
}
