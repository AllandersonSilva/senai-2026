package Pedagio;

public class Moto extends Veiculo {

    // Construtor
    public Moto(String placa) {
        super(placa);
    }

    // Métodos
    @Override
    public double calcularPedagio() {
        // TODO Auto-generated method stub
        return 8.00;
    }

    @Override
    public String toString() {
        return "Moto []";
    }
}