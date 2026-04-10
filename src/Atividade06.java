public class Atividade06 {
    static void main() {
        produtoNumerosImpares();

    }

    public static void produtoNumerosImpares(){
        float resultado = 1.0f;

        for (int i = 15; i <= 30; i++){
            if (i % 2 == 1){
                resultado *= i;
            }
        }

        System.out.println("Produto dos números ímpares de 15 a 30: " + resultado);
    }
}
