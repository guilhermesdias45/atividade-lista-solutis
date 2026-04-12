import java.util.Scanner;

public class Atividade12 {
    static void main() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Quantos tanques foram analisados?");
        contarQuilometragem(scan.nextInt());
    }

    public static void contarQuilometragem(int qtdTanques){
        Scanner scan = new Scanner(System.in);
        float somaKm = 0.0f;
        float somaLitro = 0.0f;

        for (int i = 0; i < qtdTanques; i++){
            System.out.println("Informe a quilometragem percorrida:");
            int kmPercorrido = scan.nextInt();
            somaKm += kmPercorrido;

            System.out.println("Informe os litros de gasolina consumidos:");
            int litroGasolina = scan.nextInt();
            somaLitro += litroGasolina;
            float mediaKm = (float) kmPercorrido/litroGasolina;

            System.out.println(String.format("O consumo foi de %.2f para cada litro;", mediaKm));
        }

        System.out.println(String.format("A quantidade total de quilometros percorridos foram %.2f e a quantidade de total de litros de gasolina consumidos foram %.2f", somaKm,somaLitro));
    }
}
