package Pedagio;

public class Caminhao extends Veiculo {
    
    // Atributos
    private int eixos;

    // Construtor
    public Caminhao(String placa, int eixos) {
        super(placa);
        this.eixos = eixos;
    }

    // Métodos
    @Override
    public double calcularPedagio() {
            // TODO Auto-generated method stub
            return 10.00;
    }

    @Override
    public String toString() {
        return "Caminhao [eixos=" + eixos + "]";
    }
}
