import java.util.ArrayList;
import java.util.List;

public class Atividade1 {

    public static List<List<Integer>> gerarSubconjuntos(int[] S, int n) {
        List<List<Integer>> resultado = new ArrayList<>();
        backtrack(S, n, 0, new ArrayList<>(), resultado);
        return resultado;
    }

    private static void backtrack(int[] S, int n, int inicio,
                                  List<Integer> atual,
                                  List<List<Integer>> resultado) {

        // Caso base: atingiu o tamanho desejado
        if (atual.size() == n) {
            resultado.add(new ArrayList<>(atual));
            return;
        }

        // Percorre os elementos restantes
        for (int i = inicio; i < S.length; i++) {

            // Escolhe
            atual.add(S[i]);

            // Explora
            backtrack(S, n, i + 1, atual, resultado);

            // Desfaz (backtracking)
            atual.remove(atual.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] S = {1, 2, 3};
        int n = 2;

        List<List<Integer>> resultado = gerarSubconjuntos(S, n);

        for (List<Integer> subset : resultado) {
            System.out.println(subset);
        }
    }
}
