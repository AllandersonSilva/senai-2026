package SomaRecursiva;

public class SomaVetor {
    public static int somarVetor(int[] vetor, int indice){
        if (indice == vetor.length) {
            return 0;
        }
        return vetor[indice] + somarVetor(vetor, indice + 1);
    }

    public static void main(String[] args) {
        int[] numeros = {4, 8, 15, 16, 23, 42};
        System.out.println("Soma do vetor: " + somarVetor(numeros, 4));
        System.out.println("Soma do vetor: " + somarVetor(numeros, 0));
    }
}
