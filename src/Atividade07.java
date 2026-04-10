public class Atividade07 {
    static void main() {
        divisaoMultiplosDe3();
    }

    public static void divisaoMultiplosDe3(){
        for (int i = 1; i <= 100; i++){
            if (i % 3 == 0){
                float numero = 1.0f * i;
                System.out.println(numero/2);
            }
        }
    }
}
