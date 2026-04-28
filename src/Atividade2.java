import java.util.Arrays;

public class Atividade2 {

    public static int calcularTrocoMinimo(int valor, int[] moedas) {
        // Ordena em ordem decrescente
        Arrays.sort(moedas);

        int quantidadeMoedas = 0;

        // Percorre do maior para o menor
        for (int i = moedas.length - 1; i >= 0; i--) {
            int moeda = moedas[i];

            if (moeda <= valor) {
                int qtd = valor / moeda; // quantas vezes cabe
                quantidadeMoedas += qtd;
                valor -= qtd * moeda;
            }
        }

        // Se sobrar valor, não foi possível formar o troco
        if (valor != 0) {
            throw new IllegalArgumentException("Não é possível formar o valor com as moedas fornecidas.");
        }

        return quantidadeMoedas;
    }

    public static void main(String[] args) {
        int valor = 18;
        int[] moedas = {5, 2, 1};

        int resultado = calcularTrocoMinimo(valor, moedas);
        System.out.println("Quantidade mínima de moedas: " + resultado);
    }
}
