import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class Atividade10 {
    static void main() {
        contarCaracteres("Os loucos sabem");
    }

    public static void contarCaracteres(String s){
        int contagemVogal = 0;
        int contagemEspaco = 0;
        int contagemConsoante = 0;

        s = s.toLowerCase();
        List<Character> vogais = Arrays.asList('a','e','i','o','u');
        List<Character> consoantes = Arrays.asList('b','c','d','f','g','h','j',
                'k','l','m','n','p','q','r','s','t','v','w','x','y','z');

        for (int i = 0; i < s.length(); i++){
            if (vogais.contains(s.charAt(i))){
                contagemVogal++;
            }
            if (consoantes.contains(s.charAt(i))){
                contagemConsoante++;
            }
            if (s.charAt(i) == ' '){
                contagemEspaco++;
            }
        }

        System.out.println(String.format("A frase possui %d vogais, %d consoantes e %d espaços",
                contagemVogal, contagemConsoante, contagemEspaco));

    }
}
