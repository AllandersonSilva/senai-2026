public class Arqueiro extends Personagem {

    // Atributos (carlos)
    private int precisao;

    public Arqueiro(String nome, int nivel, int vidaInicial, int defesa, int precisao) {
        // Atributos no super e precisao (carlos)
        super(nome, nivel, 50 + nivel * 10, 5);
        this.precisao = precisao;
    }

    @Override
    public int calcularDano() {
        System.out.println(getNome() + " dispara uma flecha!");
        return super.calcularDano();
    }

    public void exibir() {
        System.out.println("\n--- ARQUEIRO ---");
    }
}