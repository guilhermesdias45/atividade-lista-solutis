import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Atividade05 {
    static void main() {
        Scanner scan = new Scanner(System.in);

        verificarDiaSemana(scan.nextInt());
    }

    public static void verificarDiaSemana(int numero){
        List<Integer> numeros = Arrays.asList(1,2,3,4,5,6,7);
        List<String> diasSemana = Arrays.asList(
                "Domingo", "Segunda", "Terça", "Quarta",
                "Quinta", "Sexta", "Sábado");

        for (int i = 0; i < numeros.size();i++){
            if (numero == numeros.get(i)){
                System.out.println(diasSemana.get(i));
                return;
            }
        }
        System.out.println("O número precisa ser válido.");
    }

}
