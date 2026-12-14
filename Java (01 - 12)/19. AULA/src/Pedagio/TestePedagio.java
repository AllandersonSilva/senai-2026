package Pedagio;

public class TestePedagio {
    public static void main(String[] args) {

        Veiculo[] v = new Veiculo[5];
        v[0] = new Carro("123");
        v[1] = new Caminhao("654", 7);
        v[2] = new Caminhao("321", 7);
        v[3] = new Moto("987");
        v[4] = new Moto("765");

        double total = 0;
        for (int i = 0; i < v.length; i++) {
            System.out.println(v[i]);
            total += v[i].calcularPedagio();
        }
        System.out.println("Total arrecadado " + calcularPedagio() );
    }
}
