package Pedagio;

public class Carro extends Veiculo {
       
    // Construtor
    public Carro (String placa){
        super(placa);
    }
    
    // Metodos
    @Override
    public double calcularPedagio() {
        return 10.00;
    }

    @Override
    public String toString() {
        return "Carro []";
    }
    
}
