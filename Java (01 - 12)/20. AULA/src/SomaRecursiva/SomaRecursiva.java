package SomaRecursiva;

public class SomaRecursiva {

    // Construtor
    public static int soma(int n) {
        if (n == 0) {
            return 0;
        }
        return n + soma(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("soma(5) = " + soma(5));
        System.out.println("soma(10) = " + soma(10));
    }
}
