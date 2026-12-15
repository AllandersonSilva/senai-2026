public class Main {
    public static void main(String[] args) {
        Arena arena = new Arena();

        // Cadastro
        Personagem g1 = new Guerreiro("Ale, O grande", 1, 1);
        Personagem a1 = new Arqueiro("Arch", 1, 1);
        Personagem b1 = new Barbaro("Valéria", 1, 1);

        arena.cadastrar(g1);
        arena.cadastrar(a1);
        arena.cadastrar(b1);

        arena.listar();

        arena.atacar("Ale, o grande", "Arch");

        arena.relatorio();
    }
}
