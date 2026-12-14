package Pedagio;

public class Veiculo {
    
    // Atributos
    private String placa;
    
    // Construtor
    public Veiculo(String placa){
        this.placa = placa;
    }

    // Métodos
    public double calcularPedagio() {
        // não sabe o tipo do veículo
        return 0.0;
    }

    public String getPlaca() {
        return placa;
    }

    @Override
    public String toString() {
        return "Placa " + placa + "" + calcularPedagio();
    }
}
