// Nome: Joao daniel moreira de miranda ribeiro
// Matrícula: 12619314477

public class Exercicio02 {
    public static int somarArray(int[] numeros) {
        int soma = 0;
        for (int n : numeros) {
            soma += n;
        }
        return soma;
    }

    public static void main(String[] args) {
        int[] valores = {1, 2, 3, 4, 5};
        System.out.println("Soma: " + somarArray(valores));
    }
}
