import java.util.Scanner;

public class Atividade03 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        numerosPrimos(scan.nextInt());
    }

    public static void numerosPrimos(int num){

        for (int i = 1; i < num; i++){
            int qtdDivisores = 0;
            for (int j = 1; j <= i;j++){
                if (i % j == 0){
                    qtdDivisores++;
                }
            }
            if (qtdDivisores == 2){
                System.out.println(i);
            }
        }
    }
}
