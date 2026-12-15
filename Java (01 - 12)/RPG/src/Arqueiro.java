public class Arqueiro extends Personagem {

    // Atributos 
    private int precisao;

    public Arqueiro(String nome, int nivel, int precisao, int defesa) {
        // Atributos no super e precisao 
        super(nome, nivel, 50 + nivel * 10, nivel * 3 + precisao * 3);
        this.precisao = precisao;
    }

    // Dano do ataque específico da classe
    @Override
    public int calcularDano() {
        System.out.println(getNome() + " dispara uma flecha!");
        return getNivel() * 3 + precisao * 3;
    }

    public void exibir() {
        System.out.println("\n--- ARQUEIRO ---");
    }
}
