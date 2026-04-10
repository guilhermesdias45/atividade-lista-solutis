public class Atividade08 {
    static void main() {
        verificarPalavra("rEvIveR");
    }

    public static void verificarPalavra(String s){
        boolean palavraMagica = true;

        s = s.toLowerCase();

        int trasParaFrente = s.length();
        for (int i = 0; i < s.length();i++){
            if(s.charAt(i) != s.charAt(--trasParaFrente)) {
                palavraMagica = false;
            }
        }

        if (palavraMagica){
            System.out.println("Essa é uma palavra mágica!");
        }
    }
}
