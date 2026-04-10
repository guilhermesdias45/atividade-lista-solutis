public class Atividade02 {
    public static void main() {
        System.out.println(retornarValores(7,9));
    }

    public static int retornarValores(int a, int b){
        if(a > b){
            return a;
        } else {
            return b;
        }
    }
}
