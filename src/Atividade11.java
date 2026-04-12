public class Atividade11 {
    static void main() {
        organizarPalavras("abc", "abd");
    }

    public static void organizarPalavras(String s1, String s2){
        String maiorPalavra;
        if (s1.length() > s2.length()){
            maiorPalavra = String.format("A palavra %s é maior.",s1);
        } else if (s1.length() < s2.length()){
            maiorPalavra = String.format("A palavra %s é maior.",s2);
        } else {
            maiorPalavra = "As palavras possuem o mesmo tamanho.";
        }

        if (s1.compareTo(s2) < 0){
            System.out.println(String.format("%s %s",s1, s2));
        } else {
            System.out.println(String.format("%s %s",s2, s1));
        }

        System.out.println(maiorPalavra);
    }
}
