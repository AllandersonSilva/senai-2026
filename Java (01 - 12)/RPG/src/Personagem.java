public class Personagem {

    // Atributos
    private String nome;
    private int nivel, vida, vidaInicial, defesa;

    // Construtor
    public Personagem(String nome, int nivel, int vidaInicial, int defesa) {
        this.nome = nome;
        this.nivel = nivel;
        this.vida = vidaInicial;
        this.vidaInicial = vidaInicial;
        this.defesa = defesa;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public int getNivel() {
        return nivel;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaInicial() {
        return vidaInicial;
    }

    public int getDefesa() {
        return defesa;
    }

    public int calcularDano() {
      return 0; 
    }

    // Métodos
    public void receberDano(int dano) {

    int danoReal = dano - defesa;
        if (danoReal < 0) {
        danoReal = 0;
        }
        
        vida -= danoReal;

        if (vida < 0) { 
            vida = 0;
        }
    }

    @Override
    public String toString() {

         return "Nome: " + nome +
               " | Nível: " + nivel +
               " | Vida: " + vida +
               "/" + vidaInicial +
               " | Defesa: " + defesa;
    }

}
